package com.github.spawndelay.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.minecraft.world.level.GameType;

public class SpawnDelayConfig {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue RESPAWN_DELAY_SECONDS;

    public static final ModConfigSpec.EnumValue<GameType> POST_RESPAWN_GAMEMODE;

    static {
        BUILDER.push("General");
        RESPAWN_DELAY_SECONDS = BUILDER.comment("The duration of the respawn delay in seconds.")
                .defineInRange("respawnDelaySeconds", 30, 0, 3600);
        POST_RESPAWN_GAMEMODE = BUILDER.comment("The game mode the player will be set to after the respawn delay.")
                .defineEnum("postRespawnGameMode", GameType.SURVIVAL);
        BUILDER.pop();

        SPEC = BUILDER.build();
    }
}
