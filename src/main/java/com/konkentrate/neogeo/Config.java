package com.konkentrate.neogeo;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public enum WorldgenPreset {
        VANILLA,
        LAYERED
    }


    public static final ModConfigSpec.EnumValue<WorldgenPreset> WORLDGEN_PRESET = BUILDER
            .comment("Preferred worldgen preset")
            .worldRestart()
            .defineEnum("worldgenPreset", WorldgenPreset.LAYERED);

    public static final ModConfigSpec SPEC = BUILDER.build();
}