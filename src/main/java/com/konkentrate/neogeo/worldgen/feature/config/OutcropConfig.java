package com.konkentrate.neogeo.worldgen.feature.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import java.util.List;
import java.util.Optional;

public record OutcropConfig(
        IntProvider radius,
        IntProvider height,
        List<Target> targets
) implements FeatureConfiguration {

    public static final Codec<OutcropConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            IntProvider.codec(1, 16).fieldOf("radius").forGetter(OutcropConfig::radius),
            IntProvider.codec(2, 32).fieldOf("height").forGetter(OutcropConfig::height),
            Target.CODEC.listOf().fieldOf("targets").forGetter(OutcropConfig::targets)
    ).apply(instance, OutcropConfig::new));

    public record Target(BlockPredicate predicate, BlockStateProvider stateProvider, Optional<Integer> maxHeightAboveSurface) {
        public static final Codec<Target> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockPredicate.CODEC.fieldOf("predicate").forGetter(Target::predicate),
                BlockStateProvider.CODEC.fieldOf("state_provider").forGetter(Target::stateProvider),
                Codec.INT.optionalFieldOf("max_height_above_surface").forGetter(Target::maxHeightAboveSurface)
        ).apply(instance, Target::new));

        public boolean allowedAt(int y, int surfaceY) {
            return maxHeightAboveSurface.isEmpty() || y <= surfaceY + maxHeightAboveSurface.get();
        }
    }
}
