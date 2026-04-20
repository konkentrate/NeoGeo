package com.konkentrate.neogeo.worldgen.feature;

import com.konkentrate.neogeo.worldgen.feature.config.OreVeinConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.BulkSectionAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.phys.Vec3;

import java.util.BitSet;

public class OreVeinFeature extends Feature<OreVeinConfig> {

    public OreVeinFeature() {
        super(OreVeinConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreVeinConfig> context) {
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        WorldGenLevel level = context.level();
        OreVeinConfig config = context.config();

        // Generate a random direction for the vein
        Vec3 direction = randomDirection(random);

        // Generate random perpendicular axes for the vein's orientation
        Vec3 tangent1 = randomPerpendicular(direction, random);
        Vec3 tangent2 = direction.cross(tangent1).normalize();

        return doPlace(level, random, config, origin, direction, tangent1, tangent2);
    }

    protected boolean doPlace(
            WorldGenLevel level,
            RandomSource random,
            OreVeinConfig config,
            BlockPos origin,
            Vec3 direction,
            Vec3 tangent1,
            Vec3 tangent2
    ) {
        int blocksPlaced = 0;
        int length = config.length().sample(random);
        float baseThickness = config.thickness().sample(random);
        float curvature = config.curvature().sample(random);
        float irregularity = config.irregularity().sample(random);

        // Store vein segment data: [x, y, z, radius]
        VeinSegment[] segments = new VeinSegment[length];

        // Generate the vein path
        Vec3 currentPos = new Vec3(origin.getX(), origin.getY(), origin.getZ());
        Vec3 currentDir = direction;

        for (int i = 0; i < length; i++) {
            float t = (float) i / (float) length;

            // Vary thickness along the vein (thinner at ends, thicker in middle)
            float thicknessVariation = (float) Math.sin(t * Math.PI);
            float randomVariation = 1.0F + (random.nextFloat() * 2.0F - 1.0F) * irregularity;
            float radius = baseThickness * thicknessVariation * randomVariation;

            segments[i] = new VeinSegment(currentPos, Math.max(0.1F, radius));

            // Apply curvature to change direction
            if (curvature > 0) {
                // Random walk in the tangent plane
                float curveAmount = curvature * (random.nextFloat() * 2.0F - 1.0F);
                Vec3 curve = tangent1.scale(random.nextFloat() * 2.0F - 1.0F)
                        .add(tangent2.scale(random.nextFloat() * 2.0F - 1.0F))
                        .scale(curveAmount);

                currentDir = currentDir.add(curve).normalize();
            }

            // Move to next position
            currentPos = currentPos.add(currentDir);
        }

        // Calculate bounding box
        Vec3i min = calculateMin(segments);
        Vec3i max = calculateMax(segments);

        int sizeX = max.getX() - min.getX() + 1;
        int sizeY = max.getY() - min.getY() + 1;
        int sizeZ = max.getZ() - min.getZ() + 1;

        BitSet placed = new BitSet(sizeX * sizeY * sizeZ);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        try (BulkSectionAccess bulkSectionAccess = new BulkSectionAccess(level)) {
            // Place blocks along the vein
            for (VeinSegment segment : segments) {
                int centerX = Mth.floor(segment.pos.x);
                int centerY = Mth.floor(segment.pos.y);
                int centerZ = Mth.floor(segment.pos.z);
                int radius = Mth.ceil(segment.radius);

                // Check all blocks within the segment's radius
                for (int dx = -radius; dx <= radius; dx++) {
                    for (int dy = -radius; dy <= radius; dy++) {
                        for (int dz = -radius; dz <= radius; dz++) {
                            int x = centerX + dx;
                            int y = centerY + dy;
                            int z = centerZ + dz;

                            // Check if within spherical radius
                            double distSq = dx * dx + dy * dy + dz * dz;
                            double radiusSq = segment.radius * segment.radius;

                            if (distSq <= radiusSq && !level.isOutsideBuildHeight(y)) {
                                // Calculate index in BitSet
                                int idx = (x - min.getX()) +
                                        (y - min.getY()) * sizeX +
                                        (z - min.getZ()) * sizeX * sizeY;

                                if (idx >= 0 && idx < placed.size() && !placed.get(idx)) {
                                    placed.set(idx);
                                    pos.set(x, y, z);

                                    if (level.ensureCanWrite(pos)) {
                                        LevelChunkSection section = bulkSectionAccess.getSection(pos);
                                        if (section != null) {
                                            int sectionX = SectionPos.sectionRelative(x);
                                            int sectionY = SectionPos.sectionRelative(y);
                                            int sectionZ = SectionPos.sectionRelative(z);

                                            for (OreVeinConfig.Target target : config.targets()) {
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
            }
        }

        return blocksPlaced > 0;
    }

    /**
     * Generate a random direction vector
     */
    private Vec3 randomDirection(RandomSource random) {
        // Use spherical coordinates for uniform distribution
        double theta = random.nextDouble() * 2.0 * Math.PI;
        double phi = Math.acos(2.0 * random.nextDouble() - 1.0);

        double x = Math.sin(phi) * Math.cos(theta);
        double y = Math.sin(phi) * Math.sin(theta);
        double z = Math.cos(phi);

        return new Vec3(x, y, z);
    }

    /**
     * Generate a random vector perpendicular to the given vector
     */
    private Vec3 randomPerpendicular(Vec3 v, RandomSource random) {
        // Find a vector not parallel to v
        Vec3 notParallel = Math.abs(v.x) < 0.9 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0);

        // Cross product gives perpendicular vector
        Vec3 perpendicular = v.cross(notParallel).normalize();

        // Rotate around v by random angle
        double angle = random.nextDouble() * 2.0 * Math.PI;
        Vec3 tangent2 = v.cross(perpendicular).normalize();

        return perpendicular.scale(Math.cos(angle))
                .add(tangent2.scale(Math.sin(angle)));
    }

    /**
     * Calculate minimum bounds of all segments
     */
    private Vec3i calculateMin(VeinSegment[] segments) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;

        for (VeinSegment segment : segments) {
            int radius = Mth.ceil(segment.radius);
            minX = Math.min(minX, Mth.floor(segment.pos.x) - radius);
            minY = Math.min(minY, Mth.floor(segment.pos.y) - radius);
            minZ = Math.min(minZ, Mth.floor(segment.pos.z) - radius);
        }

        return new Vec3i(minX, minY, minZ);
    }

    /**
     * Calculate maximum bounds of all segments
     */
    private Vec3i calculateMax(VeinSegment[] segments) {
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxZ = Integer.MIN_VALUE;

        for (VeinSegment segment : segments) {
            int radius = Mth.ceil(segment.radius);
            maxX = Math.max(maxX, Mth.floor(segment.pos.x) + radius);
            maxY = Math.max(maxY, Mth.floor(segment.pos.y) + radius);
            maxZ = Math.max(maxZ, Mth.floor(segment.pos.z) + radius);
        }

        return new Vec3i(maxX, maxY, maxZ);
    }

    /**
     * Helper class to store vein segment data
     */
    private static class VeinSegment {
        final Vec3 pos;
        final float radius;

        VeinSegment(Vec3 pos, float radius) {
            this.pos = pos;
            this.radius = radius;
        }
    }
}