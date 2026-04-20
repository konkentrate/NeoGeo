package com.konkentrate.neogeo.worldgen.feature.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import java.util.List;

public record OreClusterConfig(
        IntProvider clusterCount,       // How many separate pockets/clusters to generate
        IntProvider pocketSize,         // Size (radius) of each individual pocket in blocks
        FloatProvider spreadRadius,     // How far apart clusters can spread (in blocks from origin)
        FloatProvider density,          // Fill density within each pocket (0.0-1.0, lower = patchier)
        List<Mineral> minerals         // Different mineral types with probabilities
) implements FeatureConfiguration {

    public static final Codec<OreClusterConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            IntProvider.codec(1, 32).fieldOf("cluster_count").forGetter(OreClusterConfig::clusterCount),
            IntProvider.codec(1, 16).fieldOf("pocket_size").forGetter(OreClusterConfig::pocketSize),
            FloatProvider.codec(0.1F, 64.0F).fieldOf("spread_radius").forGetter(OreClusterConfig::spreadRadius),
            FloatProvider.codec(0.0F, 1.0F).fieldOf("density").forGetter(OreClusterConfig::density),
            Mineral.CODEC.listOf().fieldOf("minerals").forGetter(OreClusterConfig::minerals)
    ).apply(instance, OreClusterConfig::new));

    public record Mineral(float weight, List<Target> targets) {
        public static final Codec<Mineral> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.FLOAT.fieldOf("weight").forGetter(Mineral::weight),
                Target.CODEC.listOf().fieldOf("targets").forGetter(Mineral::targets)
        ).apply(instance, Mineral::new));
    }

    public record Target(BlockPredicate predicate, BlockStateProvider stateProvider) {
        public static final Codec<Target> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockPredicate.CODEC.fieldOf("predicate").forGetter(Target::predicate),
                BlockStateProvider.CODEC.fieldOf("state_provider").forGetter(Target::stateProvider)
        ).apply(instance, Target::new));
    }
}
