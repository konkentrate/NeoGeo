package com.konkentrate.neogeo.worldgen.feature.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import java.util.List;

public record OreVeinConfig(
        IntProvider length,           // How long the vein is (number of segments)
        FloatProvider thickness,      // How thick the vein is (radius in blocks)
        FloatProvider curvature,      // How much the vein curves (0 = straight, higher = more curved)
        FloatProvider irregularity,   // Random thickness variation along the vein
        List<Target> targets
) implements FeatureConfiguration {

    public static final Codec<OreVeinConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            IntProvider.codec(1, 128).fieldOf("length").forGetter(OreVeinConfig::length),
            FloatProvider.codec(0.1F, 8.0F).fieldOf("thickness").forGetter(OreVeinConfig::thickness),
            FloatProvider.codec(0.0F, 1.0F).fieldOf("curvature").forGetter(OreVeinConfig::curvature),
            FloatProvider.codec(0.0F, 1.0F).fieldOf("irregularity").forGetter(OreVeinConfig::irregularity),
            Target.CODEC.listOf().fieldOf("targets").forGetter(OreVeinConfig::targets)
    ).apply(instance, OreVeinConfig::new));

    public record Target(BlockPredicate predicate, BlockStateProvider stateProvider) {
        public static final Codec<Target> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockPredicate.CODEC.fieldOf("predicate").forGetter(Target::predicate),
                BlockStateProvider.CODEC.fieldOf("state_provider").forGetter(Target::stateProvider)
        ).apply(instance, Target::new));
    }
}