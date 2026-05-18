package com.konkentrate.neogeo.worldgen.feature;

import com.konkentrate.neogeo.worldgen.feature.config.OutcropConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class OutcropFeature extends Feature<OutcropConfig> {

    public OutcropFeature() {
        super(OutcropConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<OutcropConfig> context) {
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        WorldGenLevel level = context.level();
        OutcropConfig config = context.config();

        int radius = config.radius().sample(random);
        int halfHeight = Math.max(1, config.height().sample(random) / 2);

        // All three axes are independent so shapes range from round blobs to flat discs to elongated ovals.
        int radiusA = radius;
        int radiusB = Math.max(1, radius + random.nextInt(radius / 2 + 1));
        int halfHeightAbove = Math.max(1, halfHeight / 2 + random.nextInt(halfHeight + 1));
        int halfHeightBelow = Math.max(1, halfHeight / 2 + random.nextInt(halfHeight + 1));
        double angle = random.nextDouble() * Math.PI;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);

        int surfaceY = findSurface(level, origin.getX(), origin.getZ(), origin.getY());
        int peak = 1 + random.nextInt(halfHeightAbove);
        int centerY = surfaceY - halfHeightAbove + peak;

        int blocksPlaced = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int dx = -Math.max(radiusA, radiusB); dx <= Math.max(radiusA, radiusB); dx++) {
            for (int dz = -Math.max(radiusA, radiusB); dz <= Math.max(radiusA, radiusB); dz++) {
                double lx = dx * cos + dz * sin;
                double lz = -dx * sin + dz * cos;
                double hNormSq = (lx / radiusA) * (lx / radiusA) + (lz / radiusB) * (lz / radiusB);
                if (hNormSq >= 1.0) continue;

                double colRadius = Math.sqrt(1.0 - hNormSq);
                // Rare ±1 jitter per column breaks the smooth ellipsoid tip without harsh steps.
                int jitter = random.nextFloat() < 0.3f ? (random.nextBoolean() ? 1 : -1) : 0;
                int colTop = (int) (halfHeightAbove * colRadius) + jitter;
                int colBot = -(int) (halfHeightBelow * colRadius);

                for (int dy = colBot; dy <= colTop; dy++) {
                    pos.set(origin.getX() + dx, centerY + dy, origin.getZ() + dz);
                    if (level.isOutsideBuildHeight(pos.getY())) continue;

                    for (OutcropConfig.Target target : config.targets()) {
                        if (!target.allowedAt(pos.getY(), surfaceY)) continue;
                        if (target.predicate().test(level, pos)) {
                            level.setBlock(pos, target.stateProvider().getState(random, pos), 2);
                            blocksPlaced++;
                            break;
                        }
                    }
                }
            }
        }

        return blocksPlaced > 0;
    }

    // Scans down from startY to find the topmost non-air block.
    private int findSurface(WorldGenLevel level, int x, int z, int startY) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int y = Math.min(startY, level.getMaxBuildHeight() - 1); y > level.getMinBuildHeight(); y--) {
            pos.set(x, y, z);
            if (!level.getBlockState(pos).isAir()) return y;
        }
        return startY;
    }
}
