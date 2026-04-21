package com.konkentrate.neogeo.datagen;

import com.konkentrate.neogeo.NeoGeo;
import com.konkentrate.neogeo.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, NeoGeo.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // ── Zinc ─────────────────────────────────────────────────────────────
        basicItem(ModItems.ZINC_INGOT.get());
        basicItem(ModItems.RAW_ZINC.get());
        basicItem(ModItems.ZINC_NUGGET.get());
        basicItem(ModItems.ZINC_PLATE.get());
        basicItem(ModItems.ZINC_WIRE.get());
        basicItem(ModItems.ZINC_DUST.get());
        basicItem(ModItems.CRUSHED_RAW_ZINC.get());
        basicItem(ModItems.ZINC_ROD.get());

        // ── Tin ──────────────────────────────────────────────────────────────
        basicItem(ModItems.TIN_INGOT.get());
        basicItem(ModItems.RAW_TIN.get());
        basicItem(ModItems.TIN_NUGGET.get());
        basicItem(ModItems.TIN_PLATE.get());
        basicItem(ModItems.TIN_WIRE.get());
        basicItem(ModItems.TIN_DUST.get());
        basicItem(ModItems.CRUSHED_RAW_TIN.get());
        basicItem(ModItems.TIN_ROD.get());

        // ── Tungsten ─────────────────────────────────────────────────────────
        basicItem(ModItems.TUNGSTEN_INGOT.get());
        basicItem(ModItems.RAW_TUNGSTEN.get());
        basicItem(ModItems.TUNGSTEN_NUGGET.get());
        basicItem(ModItems.TUNGSTEN_PLATE.get());
        basicItem(ModItems.TUNGSTEN_WIRE.get());
        basicItem(ModItems.TUNGSTEN_DUST.get());
        basicItem(ModItems.CRUSHED_RAW_TUNGSTEN.get());
        basicItem(ModItems.TUNGSTEN_ROD.get());

        // ── Bronze ───────────────────────────────────────────────────────────
        basicItem(ModItems.BRONZE_INGOT.get());
        basicItem(ModItems.BRONZE_NUGGET.get());
        basicItem(ModItems.BRONZE_PLATE.get());
        basicItem(ModItems.BRONZE_WIRE.get());
        basicItem(ModItems.BRONZE_DUST.get());
        basicItem(ModItems.BRONZE_ROD.get());

        // ── Brass ────────────────────────────────────────────────────────────
        basicItem(ModItems.BRASS_INGOT.get());
        basicItem(ModItems.BRASS_NUGGET.get());
        basicItem(ModItems.BRASS_PLATE.get());
        basicItem(ModItems.BRASS_WIRE.get());
        basicItem(ModItems.BRASS_DUST.get());
        basicItem(ModItems.BRASS_ROD.get());

        // ── Steel ────────────────────────────────────────────────────────────
        basicItem(ModItems.STEEL_INGOT.get());
        basicItem(ModItems.STEEL_NUGGET.get());
        basicItem(ModItems.STEEL_PLATE.get());
        basicItem(ModItems.STEEL_WIRE.get());
        basicItem(ModItems.STEEL_DUST.get());
        basicItem(ModItems.STEEL_ROD.get());

        // ── Tungsten Steel ───────────────────────────────────────────────────
        basicItem(ModItems.TUNGSTEN_STEEL_INGOT.get());
        basicItem(ModItems.TUNGSTEN_STEEL_NUGGET.get());
        basicItem(ModItems.TUNGSTEN_STEEL_PLATE.get());
        basicItem(ModItems.TUNGSTEN_STEEL_WIRE.get());
        basicItem(ModItems.TUNGSTEN_STEEL_DUST.get());
        basicItem(ModItems.TUNGSTEN_STEEL_ROD.get());

        // ── Titanium ─────────────────────────────────────────────────────────
        basicItem(ModItems.TITANIUM_INGOT.get());
        basicItem(ModItems.RAW_TITANIUM.get());
        basicItem(ModItems.TITANIUM_NUGGET.get());
        basicItem(ModItems.TITANIUM_PLATE.get());
        basicItem(ModItems.TITANIUM_WIRE.get());
        basicItem(ModItems.TITANIUM_DUST.get());
        basicItem(ModItems.CRUSHED_RAW_TITANIUM.get());
        basicItem(ModItems.TITANIUM_ROD.get());
    }
}
