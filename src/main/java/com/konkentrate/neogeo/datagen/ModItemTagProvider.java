package com.konkentrate.neogeo.datagen;

import com.konkentrate.neogeo.NeoGeo;
import com.konkentrate.neogeo.registry.ModBlocks;
import com.konkentrate.neogeo.registry.ModItems;
import com.konkentrate.neogeo.registry.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, NeoGeo.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // ── Zinc Standardized Tags (Forge Common) ────────────────────────────
        tag(ModTags.Items.INGOTS_ZINC).add(ModItems.ZINC_INGOT.get());
        tag(ModTags.Items.NUGGETS_ZINC).add(ModItems.ZINC_NUGGET.get());
        tag(ModTags.Items.ORES_ZINC).add(ModBlocks.ZINC_ORE.get().asItem(), ModBlocks.DEEPSLATE_ZINC_ORE.get().asItem());
        tag(ModTags.Items.RAW_ORES_ZINC).add(ModItems.RAW_ZINC.get());
        tag(ModTags.Items.STORAGE_BLOCKS_ZINC).add(ModBlocks.ZINC_BLOCK.get().asItem());
        tag(ModTags.Items.STORAGE_BLOCKS_RAW_ZINC).add(ModBlocks.RAW_ZINC_BLOCK.get().asItem());
        tag(ModTags.Items.PLATES_ZINC).add(ModItems.ZINC_PLATE.get());
        tag(ModTags.Items.WIRES_ZINC).add(ModItems.ZINC_WIRE.get());
        tag(ModTags.Items.DUSTS_ZINC).add(ModItems.ZINC_DUST.get());
        tag(ModTags.Items.CRUSHED_ORES_ZINC).add(ModItems.CRUSHED_RAW_ZINC.get());
        tag(ModTags.Items.RODS_ZINC).add(ModItems.ZINC_ROD.get());

        // ── Tin Standardized Tags (Forge Common) ─────────────────────────────
        tag(ModTags.Items.INGOTS_TIN).add(ModItems.TIN_INGOT.get());
        tag(ModTags.Items.NUGGETS_TIN).add(ModItems.TIN_NUGGET.get());
        tag(ModTags.Items.ORES_TIN).add(ModBlocks.TIN_ORE.get().asItem(), ModBlocks.DEEPSLATE_TIN_ORE.get().asItem());
        tag(ModTags.Items.RAW_ORES_TIN).add(ModItems.RAW_TIN.get());
        tag(ModTags.Items.STORAGE_BLOCKS_TIN).add(ModBlocks.TIN_BLOCK.get().asItem());
        tag(ModTags.Items.STORAGE_BLOCKS_RAW_TIN).add(ModBlocks.RAW_TIN_BLOCK.get().asItem());
        tag(ModTags.Items.PLATES_TIN).add(ModItems.TIN_PLATE.get());
        tag(ModTags.Items.WIRES_TIN).add(ModItems.TIN_WIRE.get());
        tag(ModTags.Items.DUSTS_TIN).add(ModItems.TIN_DUST.get());
        tag(ModTags.Items.CRUSHED_ORES_TIN).add(ModItems.CRUSHED_RAW_TIN.get());
        tag(ModTags.Items.RODS_TIN).add(ModItems.TIN_ROD.get());

        // ── Tungsten Standardized Tags (Forge Common) ────────────────────────
        tag(ModTags.Items.INGOTS_TUNGSTEN).add(ModItems.TUNGSTEN_INGOT.get());
        tag(ModTags.Items.NUGGETS_TUNGSTEN).add(ModItems.TUNGSTEN_NUGGET.get());
        tag(ModTags.Items.ORES_TUNGSTEN).add(ModBlocks.TUNGSTEN_ORE.get().asItem(), ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get().asItem());
        tag(ModTags.Items.RAW_ORES_TUNGSTEN).add(ModItems.RAW_TUNGSTEN.get());
        tag(ModTags.Items.STORAGE_BLOCKS_TUNGSTEN).add(ModBlocks.TUNGSTEN_BLOCK.get().asItem());
        tag(ModTags.Items.STORAGE_BLOCKS_RAW_TUNGSTEN).add(ModBlocks.RAW_TUNGSTEN_BLOCK.get().asItem());
        tag(ModTags.Items.PLATES_TUNGSTEN).add(ModItems.TUNGSTEN_PLATE.get());
        tag(ModTags.Items.WIRES_TUNGSTEN).add(ModItems.TUNGSTEN_WIRE.get());
        tag(ModTags.Items.DUSTS_TUNGSTEN).add(ModItems.TUNGSTEN_DUST.get());
        tag(ModTags.Items.CRUSHED_ORES_TUNGSTEN).add(ModItems.CRUSHED_RAW_TUNGSTEN.get());
        tag(ModTags.Items.RODS_TUNGSTEN).add(ModItems.TUNGSTEN_ROD.get());

        // ── Bronze Standardized Tags (Forge Common) ──────────────────────────
        tag(ModTags.Items.INGOTS_BRONZE_MODERN).add(ModItems.BRONZE_INGOT.get());
        tag(ModTags.Items.NUGGETS_BRONZE).add(ModItems.BRONZE_NUGGET.get());
        tag(ModTags.Items.STORAGE_BLOCKS_BRONZE).add(ModBlocks.BRONZE_BLOCK.get().asItem());
        tag(ModTags.Items.PLATES_BRONZE).add(ModItems.BRONZE_PLATE.get());
        tag(ModTags.Items.WIRES_BRONZE).add(ModItems.BRONZE_WIRE.get());
        tag(ModTags.Items.DUSTS_BRONZE).add(ModItems.BRONZE_DUST.get());
        tag(ModTags.Items.RODS_BRONZE).add(ModItems.BRONZE_ROD.get());

        // ── Brass Standardized Tags (Forge Common) ───────────────────────────
        tag(ModTags.Items.INGOTS_BRASS).add(ModItems.BRASS_INGOT.get());
        tag(ModTags.Items.NUGGETS_BRASS).add(ModItems.BRASS_NUGGET.get());
        tag(ModTags.Items.STORAGE_BLOCKS_BRASS).add(ModBlocks.BRASS_BLOCK.get().asItem());
        tag(ModTags.Items.PLATES_BRASS).add(ModItems.BRASS_PLATE.get());
        tag(ModTags.Items.WIRES_BRASS).add(ModItems.BRASS_WIRE.get());
        tag(ModTags.Items.DUSTS_BRASS).add(ModItems.BRASS_DUST.get());
        tag(ModTags.Items.RODS_BRASS).add(ModItems.BRASS_ROD.get());

        // ── Steel Standardized Tags (Forge Common) ───────────────────────────
        tag(ModTags.Items.INGOTS_STEEL_MODERN).add(ModItems.STEEL_INGOT.get());
        tag(ModTags.Items.NUGGETS_STEEL).add(ModItems.STEEL_NUGGET.get());
        tag(ModTags.Items.STORAGE_BLOCKS_STEEL).add(ModBlocks.STEEL_BLOCK.get().asItem());
        tag(ModTags.Items.PLATES_STEEL).add(ModItems.STEEL_PLATE.get());
        tag(ModTags.Items.WIRES_STEEL).add(ModItems.STEEL_WIRE.get());
        tag(ModTags.Items.DUSTS_STEEL).add(ModItems.STEEL_DUST.get());
        tag(ModTags.Items.RODS_STEEL).add(ModItems.STEEL_ROD.get());

        // ── Tungsten Steel Standardized Tags (Forge Common) ───────────────────
        tag(ModTags.Items.INGOTS_TUNGSTEN_STEEL_MODERN).add(ModItems.TUNGSTEN_STEEL_INGOT.get());
        tag(ModTags.Items.NUGGETS_TUNGSTEN_STEEL).add(ModItems.TUNGSTEN_STEEL_NUGGET.get());
        tag(ModTags.Items.STORAGE_BLOCKS_TUNGSTEN_STEEL).add(ModBlocks.TUNGSTEN_STEEL_BLOCK.get().asItem());
        tag(ModTags.Items.PLATES_TUNGSTEN_STEEL).add(ModItems.TUNGSTEN_STEEL_PLATE.get());
        tag(ModTags.Items.WIRES_TUNGSTEN_STEEL).add(ModItems.TUNGSTEN_STEEL_WIRE.get());
        tag(ModTags.Items.DUSTS_TUNGSTEN_STEEL).add(ModItems.TUNGSTEN_STEEL_DUST.get());
        tag(ModTags.Items.RODS_TUNGSTEN_STEEL).add(ModItems.TUNGSTEN_STEEL_ROD.get());

        // ── Titanium Standardized Tags (Forge Common) ────────────────────────
        tag(ModTags.Items.INGOTS_TITANIUM_MODERN).add(ModItems.TITANIUM_INGOT.get());
        tag(ModTags.Items.NUGGETS_TITANIUM).add(ModItems.TITANIUM_NUGGET.get());
        tag(ModTags.Items.ORES_TITANIUM).add(ModBlocks.TITANIUM_ORE.get().asItem(), ModBlocks.DEEPSLATE_TITANIUM_ORE.get().asItem());
        tag(ModTags.Items.RAW_ORES_TITANIUM).add(ModItems.RAW_TITANIUM.get());
        tag(ModTags.Items.STORAGE_BLOCKS_TITANIUM).add(ModBlocks.TITANIUM_BLOCK.get().asItem());
        tag(ModTags.Items.STORAGE_BLOCKS_RAW_TITANIUM).add(ModBlocks.RAW_TITANIUM_BLOCK.get().asItem());
        tag(ModTags.Items.PLATES_TITANIUM).add(ModItems.TITANIUM_PLATE.get());
        tag(ModTags.Items.WIRES_TITANIUM).add(ModItems.TITANIUM_WIRE.get());
        tag(ModTags.Items.DUSTS_TITANIUM).add(ModItems.TITANIUM_DUST.get());
        tag(ModTags.Items.CRUSHED_ORES_TITANIUM).add(ModItems.CRUSHED_RAW_TITANIUM.get());
        tag(ModTags.Items.RODS_TITANIUM).add(ModItems.TITANIUM_ROD.get());
    }
}
