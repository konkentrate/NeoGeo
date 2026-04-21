package com.konkentrate.neogeo.datagen;

import com.konkentrate.neogeo.NeoGeo;
import com.konkentrate.neogeo.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, NeoGeo.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        // ── Zinc ─────────────────────────────────────────────────────────────
        blockWithItem(ModBlocks.ZINC_ORE);
        blockWithItem(ModBlocks.DEEPSLATE_ZINC_ORE);
        blockWithItem(ModBlocks.ZINC_BLOCK);
        blockWithItem(ModBlocks.RAW_ZINC_BLOCK);

        // ── Tin ──────────────────────────────────────────────────────────────
        blockWithItem(ModBlocks.TIN_ORE);
        blockWithItem(ModBlocks.DEEPSLATE_TIN_ORE);
        blockWithItem(ModBlocks.TIN_BLOCK);
        blockWithItem(ModBlocks.RAW_TIN_BLOCK);

        // ── Tungsten ─────────────────────────────────────────────────────────
        blockWithItem(ModBlocks.TUNGSTEN_ORE);
        blockWithItem(ModBlocks.DEEPSLATE_TUNGSTEN_ORE);
        blockWithItem(ModBlocks.TUNGSTEN_BLOCK);
        blockWithItem(ModBlocks.RAW_TUNGSTEN_BLOCK);

        // ── Bronze ───────────────────────────────────────────────────────────
        blockWithItem(ModBlocks.BRONZE_BLOCK);

        // ── Brass ────────────────────────────────────────────────────────────
        blockWithItem(ModBlocks.BRASS_BLOCK);

        // ── Steel ────────────────────────────────────────────────────────────
        blockWithItem(ModBlocks.STEEL_BLOCK);

        // ── Tungsten Steel ───────────────────────────────────────────────────
        blockWithItem(ModBlocks.TUNGSTEN_STEEL_BLOCK);

        // ── Titanium ─────────────────────────────────────────────────────────
        blockWithItem(ModBlocks.TITANIUM_ORE);
        blockWithItem(ModBlocks.DEEPSLATE_TITANIUM_ORE);
        blockWithItem(ModBlocks.TITANIUM_BLOCK);
        blockWithItem(ModBlocks.RAW_TITANIUM_BLOCK);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
