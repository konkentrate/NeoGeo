package com.konkentrate.neogeo.registry;

import com.konkentrate.neogeo.NeoGeo;
import com.konkentrate.neogeo.worldgen.feature.OreClusterFeature;
import com.konkentrate.neogeo.worldgen.feature.OreVeinFeature;
import com.konkentrate.neogeo.worldgen.feature.OutcropFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, NeoGeo.MODID);

    public static final DeferredHolder<Feature<?>, OreVeinFeature> ORE_VEIN =
            FEATURES.register("ore_vein", () -> new OreVeinFeature());

    public static final DeferredHolder<Feature<?>, OreClusterFeature> ORE_CLUSTER =
            FEATURES.register("ore_cluster", () -> new OreClusterFeature());

    public static final DeferredHolder<Feature<?>, OutcropFeature> OUTCROP =
            FEATURES.register("outcrop", () -> new OutcropFeature());
}

/**
 * NOTE:
 * For the porting to Balm/Architectury later, we must use the specific registry methods
 * of the chosen library.
 */


