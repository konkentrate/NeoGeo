package com.konkentrate.neogeo.datagen;

import com.konkentrate.neogeo.NeoGeo;
import com.konkentrate.neogeo.registry.ModBlocks;
import com.konkentrate.neogeo.registry.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, NeoGeo.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // ── Zinc ─────────────────────────────────────────────────────────────
        tag(ModTags.Blocks.ORES_ZINC).add(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get());
        tag(ModTags.Blocks.ORES_IN_GROUND_STONE).add(ModBlocks.ZINC_ORE.get());
        tag(ModTags.Blocks.ORES_IN_GROUND_DEEPSLATE).add(ModBlocks.DEEPSLATE_ZINC_ORE.get());

        // ── Tin ──────────────────────────────────────────────────────────────
        tag(ModTags.Blocks.ORES_TIN).add(ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get());
        tag(ModTags.Blocks.ORES_IN_GROUND_STONE).add(ModBlocks.TIN_ORE.get());
        tag(ModTags.Blocks.ORES_IN_GROUND_DEEPSLATE).add(ModBlocks.DEEPSLATE_TIN_ORE.get());

        // ── Tungsten ─────────────────────────────────────────────────────────
        tag(ModTags.Blocks.ORES_TUNGSTEN).add(ModBlocks.TUNGSTEN_ORE.get(), ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get());
        tag(ModTags.Blocks.ORES_IN_GROUND_STONE).add(ModBlocks.TUNGSTEN_ORE.get());
        tag(ModTags.Blocks.ORES_IN_GROUND_DEEPSLATE).add(ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get());

        // ── Titanium ─────────────────────────────────────────────────────────
        tag(ModTags.Blocks.ORES_TITANIUM).add(ModBlocks.TITANIUM_ORE.get(), ModBlocks.DEEPSLATE_TITANIUM_ORE.get());
        tag(ModTags.Blocks.ORES_IN_GROUND_STONE).add(ModBlocks.TITANIUM_ORE.get());
        tag(ModTags.Blocks.ORES_IN_GROUND_DEEPSLATE).add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get());

        // Vanilla mineable/pickaxe tag - All ores and storage blocks
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get(),
                     ModBlocks.ZINC_BLOCK.get(), ModBlocks.RAW_ZINC_BLOCK.get(),
                     ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get(),
                     ModBlocks.TIN_BLOCK.get(), ModBlocks.RAW_TIN_BLOCK.get(),
                     ModBlocks.TUNGSTEN_ORE.get(), ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get(),
                     ModBlocks.TUNGSTEN_BLOCK.get(), ModBlocks.RAW_TUNGSTEN_BLOCK.get(),
                     ModBlocks.BRONZE_BLOCK.get(), ModBlocks.BRASS_BLOCK.get(),
                     ModBlocks.STEEL_BLOCK.get(), ModBlocks.TUNGSTEN_STEEL_BLOCK.get(),
                     ModBlocks.TITANIUM_ORE.get(), ModBlocks.DEEPSLATE_TITANIUM_ORE.get(),
                     ModBlocks.TITANIUM_BLOCK.get(), ModBlocks.RAW_TITANIUM_BLOCK.get());

        // Vanilla needs_iron_tool tag - All ores and storage blocks
        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get(),
                     ModBlocks.ZINC_BLOCK.get(), ModBlocks.RAW_ZINC_BLOCK.get(),
                     ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get(),
                     ModBlocks.TIN_BLOCK.get(), ModBlocks.RAW_TIN_BLOCK.get(),
                     ModBlocks.TUNGSTEN_ORE.get(), ModBlocks.DEEPSLATE_TUNGSTEN_ORE.get(),
                     ModBlocks.TUNGSTEN_BLOCK.get(), ModBlocks.RAW_TUNGSTEN_BLOCK.get(),
                     ModBlocks.BRONZE_BLOCK.get(), ModBlocks.BRASS_BLOCK.get(),
                     ModBlocks.STEEL_BLOCK.get(), ModBlocks.TUNGSTEN_STEEL_BLOCK.get(),
                     ModBlocks.TITANIUM_ORE.get(), ModBlocks.DEEPSLATE_TITANIUM_ORE.get(),
                     ModBlocks.TITANIUM_BLOCK.get(), ModBlocks.RAW_TITANIUM_BLOCK.get());
    }
}
