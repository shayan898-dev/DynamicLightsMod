package com.dynamiclights.config;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.ForgeConfigSpec;
import org.slf4j.Logger;

public class DynamicLightsConfig {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final ForgeConfigSpec COMMON_CONFIG;
    public static final CommonConfig COMMON;

    static {
        final ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("dynamiclights");

        COMMON = new CommonConfig(builder);

        builder.pop();
        COMMON_CONFIG = builder.build();
    }

    public static class CommonConfig {
        public final ForgeConfigSpec.BooleanValue enableDynamicLights;
        public final ForgeConfigSpec.BooleanValue enableOffHandLights;
        public final ForgeConfigSpec.BooleanValue enableOtherPlayersLights;
        public final ForgeConfigSpec.IntValue maxLightDistance;
        public final ForgeConfigSpec.BooleanValue enableBlockItems;
        public final ForgeConfigSpec.IntValue updateInterval;

        CommonConfig(ForgeConfigSpec.Builder builder) {
            builder.comment("General Settings").push("general");

            enableDynamicLights = builder
                .comment("Enable dynamic lights mod")
                .define("enableDynamicLights", true);

            enableOffHandLights = builder
                .comment("Enable dynamic lights from off-hand slot")
                .define("enableOffHandLights", true);

            enableOtherPlayersLights = builder
                .comment("Show dynamic lights from other players in multiplayer")
                .define("enableOtherPlayersLights", true);

            maxLightDistance = builder
                .comment("Maximum distance (in blocks) for dynamic light to render")
                .defineInRange("maxLightDistance", 32, 1, 256);

            enableBlockItems = builder
                .comment("Enable dynamic lights for all light-emitting block items (not just predefined list)")
                .define("enableBlockItems", true);

            updateInterval = builder
                .comment("How often to update dynamic lights (in ticks, lower = more responsive but more performance cost)")
                .defineInRange("updateInterval", 2, 1, 20);

            builder.pop();
        }
    }
}