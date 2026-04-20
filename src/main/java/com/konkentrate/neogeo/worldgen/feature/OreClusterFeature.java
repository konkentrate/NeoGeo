package com.konkentrate.neogeo.worldgen.feature;

import com.konkentrate.neogeo.worldgen.feature.config.OreClusterConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.BulkSectionAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class OreClusterFeature extends Feature<OreClusterConfig> {

    public OreClusterFeature() {
        super(OreClusterConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreClusterConfig> context) {
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        WorldGenLevel level = context.level();
        OreClusterConfig config = context.config();

        int clusterCount = config.clusterCount().sample(random);
        float spreadRadius = config.spreadRadius().sample(random);
        float density = config.density().sample(random);

        int blocksPlaced = 0;

        // Generate multiple separate clusters/pockets
        for (int i = 0; i < clusterCount; i++) {
            // Random position within spread radius
            double offsetX = (random.nextDouble() * 2.0 - 1.0) * spreadRadius;
            double offsetY = (random.nextDouble() * 2.0 - 1.0) * spreadRadius * 0.5; // More constrained vertically
            double offsetZ = (random.nextDouble() * 2.0 - 1.0) * spreadRadius;

            int clusterX = origin.getX() + Mth.floor(offsetX);
            int clusterY = origin.getY() + Mth.floor(offsetY);
            int clusterZ = origin.getZ() + Mth.floor(offsetZ);

            int pocketSize = config.pocketSize().sample(random);

            // Select a mineral based on weights
            OreClusterConfig.Mineral selectedMineral = selectMineralByWeight(config.minerals(), random);

            // Place blocks in this pocket
            blocksPlaced += placePocket(level, random, selectedMineral, clusterX, clusterY, clusterZ, pocketSize, density);
        }

        return blocksPlaced > 0;
    }

    /**
     * Select a mineral based on weighted probabilities
     */
    private OreClusterConfig.Mineral selectMineralByWeight(
            java.util.List<OreClusterConfig.Mineral> minerals,
            RandomSource random
    ) {
        if (minerals.isEmpty()) {
            throw new IllegalArgumentException("No minerals defined in OreClusterConfig");
        }

        // Calculate total weight
        float totalWeight = 0.0F;
        for (OreClusterConfig.Mineral mineral : minerals) {
            totalWeight += mineral.weight();
        }

        // Select a mineral based on weighted random
        float randomValue = random.nextFloat() * totalWeight;
        float cumulative = 0.0F;

        for (OreClusterConfig.Mineral mineral : minerals) {
            cumulative += mineral.weight();
            if (randomValue <= cumulative) {
                return mineral;
            }
        }

        // Fallback (should never reach here)
        return minerals.get(minerals.size() - 1);
    }

    /**
     * Place ore blocks in a single pocket/blob with chaotic, irregular distribution
     */
    private int placePocket(
            WorldGenLevel level,
            RandomSource random,
            OreClusterConfig.Mineral mineral,
            int centerX,
            int centerY,
            int centerZ,
            int radius,
            float density
    ) {
        int blocksPlaced = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        try (BulkSectionAccess bulkSectionAccess = new BulkSectionAccess(level)) {
            // Iterate through a cube around the pocket center
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        int x = centerX + dx;
                        int y = centerY + dy;
                        int z = centerZ + dz;

                        // Create a messy, irregular blob with controlled randomization
                        double distSq = dx * dx + dy * dy + dz * dz;

                        // Base probability decreases with distance, but with some randomized variation
                        double normalizedDist = Math.sqrt(distSq) / radius;

                        // Add subtle chaos to the falloff for irregular shape (less extreme)
                        double chaosFactor = 0.6 + random.nextDouble() * 0.3; // 0.6-0.9 variation (more cohesive)
                        double threshold = Math.pow(1.0 - normalizedDist, 2.0) * chaosFactor;

                        // Apply density with single random check for cleaner distribution
                        if (random.nextFloat() < threshold * density && !level.isOutsideBuildHeight(y)) {
                            pos.set(x, y, z);

                                if (level.ensureCanWrite(pos)) {
                                    LevelChunkSection section = bulkSectionAccess.getSection(pos);
                                    if (section != null) {
                                        int sectionX = SectionPos.sectionRelative(x);
                                        int sectionY = SectionPos.sectionRelative(y);
                                        int sectionZ = SectionPos.sectionRelative(z);

                                        // Try to match and replace target blocks
                                        for (OreClusterConfig.Target target : mineral.targets()) {
                                            if (target.predicate().test(level, pos)) {
                                                section.setBlockState(
                                                        sectionX, sectionY, sectionZ,
                                                        target.stateProvider().getState(random, pos),
                                                        false
                                                );
                                                blocksPlaced++;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                }
            }
        }

        return blocksPlaced;
    }
}

