package com.konkentrate.neogeo.datagen;

import com.konkentrate.neogeo.NeoGeo;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModBiomeModifierProvider extends DatapackBuiltinEntriesProvider {

    public static final ResourceKey<BiomeModifier> REMOVE_FEATURES_EXAMPLE = ResourceKey.create(
            NeoForgeRegistries.Keys.BIOME_MODIFIERS,
            ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, "remove_features_example")
    );

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, bootstrap -> {
                HolderGetter<Biome> biomes = bootstrap.lookup(Registries.BIOME);
                HolderGetter<PlacedFeature> placedFeatures = bootstrap.lookup(Registries.PLACED_FEATURE);

                // ORE REMOVE EXAMPLE
//                bootstrap.register(REMOVE_FEATURES_EXAMPLE,
//                        new BiomeModifiers.RemoveFeaturesBiomeModifier(
//                                biomes.getOrThrow(Tags.Biomes.IS_OVERWORLD),
//                                HolderSet.direct(placedFeatures.getOrThrow(OrePlacements.ORE_DIAMOND)),
//                                Set.of(
//                                        GenerationStep.Decoration.LOCAL_MODIFICATIONS,
//                                        GenerationStep.Decoration.UNDERGROUND_ORES
//                                )
//                        )
//                );


            });

    public ModBiomeModifierProvider(PackOutput output, CompletableFuture<net.minecraft.core.HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(NeoGeo.MODID));
    }
}
