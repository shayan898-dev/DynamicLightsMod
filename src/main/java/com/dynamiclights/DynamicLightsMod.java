package com.dynamiclights;

import com.dynamiclights.config.DynamicLightsConfig;
import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

import java.util.HashSet;
import java.util.Set;

@Mod(DynamicLightsMod.MOD_ID)
public class DynamicLightsMod {
    public static final String MOD_ID = "dynamiclights";
    private static final Logger LOGGER = LogUtils.getLogger();

    // Set of items that emit dynamic light
    private static final Set<ItemStack> LIGHT_EMITTING_ITEMS = new HashSet<>();

    static {
        // Torches
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.TORCH));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.SOUL_TORCH));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.REDSTONE_TORCH));

        // Lanterns
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.LANTERN));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.SOUL_LANTERN));

        // Glowstone
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.GLOWSTONE));

        // Sea lantern
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.SEA_LANTERN));

        // Shroomlight
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.SHROOMLIGHT));

        // Jack o'lantern
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.JACK_O_LANTERN));

        // Glow lichen
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.GLOW_LICHEN));

        // Candles
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.WHITE_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.ORANGE_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.MAGENTA_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.LIGHT_BLUE_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.YELLOW_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.LIME_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.PINK_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.GRAY_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.LIGHT_GRAY_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.CYAN_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.PURPLE_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.BLUE_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.BROWN_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.GREEN_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.RED_CANDLE));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.BLACK_CANDLE));

        // Amethyst clusters
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.AMETHYST_CLUSTER));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.LARGE_AMETHYST_BUD));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.MEDIUM_AMETHYST_BUD));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.SMALL_AMETHYST_BUD));

        // Froglights
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.OCHRE_FROGLIGHT));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.VERDANT_FROGLIGHT));
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.PEARLESCENT_FROGLIGHT));

        // End rod
        LIGHT_EMITTING_ITEMS.add(new ItemStack(Items.END_ROD));

        // Beacon (when held as item - though it's a block)
        // Note: Beacon is a block item, handled by BlockItem check below
    }

    public DynamicLightsMod() {
        LOGGER.info("Dynamic Lights Mod initializing...");

        IEventBus modEventBus = net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus();
        
        // Register config
        modEventBus.addListener(this::commonSetup);
        
        // Register the config spec
        DynamicLightsConfig.COMMON_CONFIG.register();
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Dynamic Lights Mod common setup complete");
    }

    public static boolean isLightEmitting(ItemStack stack) {
        if (stack.isEmpty()) return false;

        // Check if it's a light-emitting block item
        if (stack.getItem() instanceof net.minecraft.world.item.BlockItem blockItem) {
            BlockState state = blockItem.getBlock().defaultBlockState();
            return state.getLightEmission() > 0;
        }

        // Check our predefined list
        return LIGHT_EMITTING_ITEMS.stream().anyMatch(lightItem -> ItemStack.isSameItemSameTags(lightItem, stack));
    }

    public static int getLightLevel(ItemStack stack) {
        if (stack.isEmpty()) return 0;

        // Check if it's a light-emitting block item
        if (stack.getItem() instanceof net.minecraft.world.item.BlockItem blockItem) {
            BlockState state = blockItem.getBlock().defaultBlockState();
            int emission = state.getLightEmission();
            // Cap at 15 (max light level)
            return Math.min(emission, 15);
        }

        // Return light levels for specific items (non-block items)
        if (stack.is(Items.TORCH) || stack.is(Items.REDSTONE_TORCH)) return 14;
        if (stack.is(Items.SOUL_TORCH)) return 10;
        if (stack.is(Items.LANTERN)) return 15;
        if (stack.is(Items.SOUL_LANTERN)) return 10;
        if (stack.is(Items.GLOWSTONE)) return 15;
        if (stack.is(Items.SEA_LANTERN)) return 15;
        if (stack.is(Items.SHROOMLIGHT)) return 15;
        if (stack.is(Items.JACK_O_LANTERN)) return 15;
        if (stack.is(Items.GLOW_LICHEN)) return 7;
        if (stack.is(Items.CANDLE) || stack.is(Items.WHITE_CANDLE) || stack.is(Items.ORANGE_CANDLE) ||
            stack.is(Items.MAGENTA_CANDLE) || stack.is(Items.LIGHT_BLUE_CANDLE) || stack.is(Items.YELLOW_CANDLE) ||
            stack.is(Items.LIME_CANDLE) || stack.is(Items.PINK_CANDLE) || stack.is(Items.GRAY_CANDLE) ||
            stack.is(Items.LIGHT_GRAY_CANDLE) || stack.is(Items.CYAN_CANDLE) || stack.is(Items.PURPLE_CANDLE) ||
            stack.is(Items.BLUE_CANDLE) || stack.is(Items.BROWN_CANDLE) || stack.is(Items.GREEN_CANDLE) ||
            stack.is(Items.RED_CANDLE) || stack.is(Items.BLACK_CANDLE)) return 3;
        if (stack.is(Items.AMETHYST_CLUSTER)) return 5;
        if (stack.is(Items.LARGE_AMETHYST_BUD)) return 4;
        if (stack.is(Items.MEDIUM_AMETHYST_BUD)) return 2;
        if (stack.is(Items.SMALL_AMETHYST_BUD)) return 1;
        if (stack.is(Items.OCHRE_FROGLIGHT) || stack.is(Items.VERDANT_FROGLIGHT) || stack.is(Items.PEARLESCENT_FROGLIGHT)) return 15;
        if (stack.is(Items.END_ROD)) return 14;

        return 0;
    }
}