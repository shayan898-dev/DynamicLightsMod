package com.dynamiclights;

import com.dynamiclights.config.DynamicLightsConfig;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = DynamicLightsMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class DynamicLightHandler {
    private static final Logger LOGGER = LogUtils.getLogger();

    // Track dynamic light sources by entity UUID
    private static final Map<UUID, DynamicLightSource> dynamicLights = new HashMap<>();

    // Tick counter for update interval
    private static int tickCounter = 0;

    public static class DynamicLightSource {
        public final BlockPos position;
        public final int lightLevel;
        public final Vec3 entityPos;
        public final float eyeHeight;

        public DynamicLightSource(BlockPos position, int lightLevel, Vec3 entityPos, float eyeHeight) {
            this.position = position;
            this.lightLevel = lightLevel;
            this.entityPos = entityPos;
            this.eyeHeight = eyeHeight;
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        // Check if mod is enabled
        if (!DynamicLightsConfig.COMMON.enableDynamicLights.get()) {
            dynamicLights.clear();
            return;
        }

        // Update at configured interval
        tickCounter++;
        if (tickCounter < DynamicLightsConfig.COMMON.updateInterval.get()) return;
        tickCounter = 0;

        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        Player localPlayer = minecraft.player;

        if (level == null) return;

        // Update dynamic lights for all living entities
        for (Entity entity : level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity living)) continue;

            // Skip other players if disabled
            if (entity instanceof Player && entity != localPlayer) {
                if (!DynamicLightsConfig.COMMON.enableOtherPlayersLights.get()) continue;
            }

            // Check main hand
            ItemStack mainHand = living.getMainHandItem();
            int mainHandLight = DynamicLightsMod.getLightLevel(mainHand);

            // Check off-hand if enabled
            int offHandLight = 0;
            if (DynamicLightsConfig.COMMON.enableOffHandLights.get()) {
                ItemStack offHand = living.getOffhandItem();
                offHandLight = DynamicLightsMod.getLightLevel(offHand);
            }

            int maxLight = Math.max(mainHandLight, offHandLight);

            UUID entityId = entity.getUUID();

            if (maxLight > 0) {
                // Position light at entity's eye level
                Vec3 eyePos = entity.getEyePosition(1.0f);
                BlockPos lightPos = BlockPos.containing(eyePos);

                // Check distance from local player for culling
                if (localPlayer != null) {
                    double distanceSq = localPlayer.distanceToSqr(eyePos);
                    int maxDist = DynamicLightsConfig.COMMON.maxLightDistance.get();
                    if (distanceSq > maxDist * maxDist) {
                        dynamicLights.remove(entityId);
                        continue;
                    }
                }

                dynamicLights.put(entityId, new DynamicLightSource(
                    lightPos,
                    maxLight,
                    eyePos,
                    entity.getEyeHeight()
                ));
            } else {
                dynamicLights.remove(entityId);
            }
        }

        // Clean up lights for entities that no longer exist
        dynamicLights.entrySet().removeIf(entry -> {
            Entity entity = level.getEntity(entry.getKey());
            return entity == null || !entity.isAlive();
        });
    }

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRIPWIRE_BLOCKS) return;

        if (dynamicLights.isEmpty()) return;

        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;

        if (level == null) return;

        // Apply dynamic lights to the client level's light engine
        for (DynamicLightSource source : dynamicLights.values()) {
            level.setDynamicLightSource(source.position, source.lightLevel);
        }
    }

    public static void clearAllLights() {
        dynamicLights.clear();
    }

    public static Map<UUID, DynamicLightSource> getDynamicLights() {
        return dynamicLights;
    }
}