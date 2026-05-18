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

        // Independent radii on all three axes for varied shapes.
        int radiusA = radius;
        int radiusB = Math.max(1, radius + random.nextInt(radius / 2 + 1));
        int halfHeightAbove = Math.max(1, halfHeight / 2 + random.nextInt(halfHeight + 1));
        int halfHeightBelow = Math.max(1, halfHeight / 2 + random.nextInt(halfHeight + 1));
        double angle = random.nextDouble() * Math.PI;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        int searchRadius = Math.max(radiusA, radiusB);

        // Heightmap places origin one above the surface; scan down to find the top solid block.
        int surfaceY = findSurface(level, origin.getX(), origin.getZ(), origin.getY());
        // Sink the ellipsoid so only the top portion emerges above ground.
        int peak = Math.max(1, halfHeightAbove / 4);
        int centerY = surfaceY - halfHeightAbove + peak;

        int blocksPlaced = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int dx = -searchRadius; dx <= searchRadius; dx++) {
            for (int dz = -searchRadius; dz <= searchRadius; dz++) {
                double lx = dx * cos + dz * sin;
                double lz = -dx * sin + dz * cos;
                for (int dy = -halfHeightBelow; dy <= halfHeightAbove; dy++) {
                    double nx = lx / radiusA;
                    double ny = dy >= 0 ? (double) dy / halfHeightAbove : (double) dy / halfHeightBelow;
                    double nz = lz / radiusB;
                    if (nx * nx + ny * ny + nz * nz > 1.0) continue;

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

    private int findSurface(WorldGenLevel level, int x, int z, int startY) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int clampedStart = Math.min(startY, level.getMaxBuildHeight() - 1);
        for (int y = clampedStart; y > level.getMinBuildHeight(); y--) {
            pos.set(x, y, z);
            if (!level.getBlockState(pos).isAir()) {
                return y;
            }
        }
        return startY;
    }
}
