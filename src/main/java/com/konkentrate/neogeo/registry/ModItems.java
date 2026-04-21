package com.konkentrate.neogeo.registry;

import com.konkentrate.neogeo.NeoGeo;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NeoGeo.MODID);

    // ── Zinc ─────────────────────────────────────────────────────────────
    public static final DeferredItem<Item> ZINC_INGOT = ITEMS.registerSimpleItem("zinc_ingot");
    public static final DeferredItem<Item> RAW_ZINC = ITEMS.registerSimpleItem("raw_zinc");
    public static final DeferredItem<Item> ZINC_NUGGET = ITEMS.registerSimpleItem("zinc_nugget");
    public static final DeferredItem<Item> ZINC_PLATE = ITEMS.registerSimpleItem("zinc_plate");
    public static final DeferredItem<Item> ZINC_WIRE = ITEMS.registerSimpleItem("zinc_wire");
    public static final DeferredItem<Item> ZINC_DUST = ITEMS.registerSimpleItem("zinc_dust");
    public static final DeferredItem<Item> CRUSHED_RAW_ZINC = ITEMS.registerSimpleItem("crushed_raw_zinc");
    public static final DeferredItem<Item> ZINC_ROD = ITEMS.registerSimpleItem("zinc_rod");

    // ── Tin ──────────────────────────────────────────────────────────────
    public static final DeferredItem<Item> TIN_INGOT = ITEMS.registerSimpleItem("tin_ingot");
    public static final DeferredItem<Item> RAW_TIN = ITEMS.registerSimpleItem("raw_tin");
    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.registerSimpleItem("tin_nugget");
    public static final DeferredItem<Item> TIN_PLATE = ITEMS.registerSimpleItem("tin_plate");
    public static final DeferredItem<Item> TIN_WIRE = ITEMS.registerSimpleItem("tin_wire");
    public static final DeferredItem<Item> TIN_DUST = ITEMS.registerSimpleItem("tin_dust");
    public static final DeferredItem<Item> CRUSHED_RAW_TIN = ITEMS.registerSimpleItem("crushed_raw_tin");
    public static final DeferredItem<Item> TIN_ROD = ITEMS.registerSimpleItem("tin_rod");

    // ── Bronze ───────────────────────────────────────────────────────────
    public static final DeferredItem<Item> BRONZE_INGOT = ITEMS.registerSimpleItem("bronze_ingot");
    public static final DeferredItem<Item> BRONZE_NUGGET = ITEMS.registerSimpleItem("bronze_nugget");
    public static final DeferredItem<Item> BRONZE_PLATE = ITEMS.registerSimpleItem("bronze_plate");
    public static final DeferredItem<Item> BRONZE_WIRE = ITEMS.registerSimpleItem("bronze_wire");
    public static final DeferredItem<Item> BRONZE_DUST = ITEMS.registerSimpleItem("bronze_dust");
    public static final DeferredItem<Item> BRONZE_ROD = ITEMS.registerSimpleItem("bronze_rod");

    // ── Brass ────────────────────────────────────────────────────────────
    public static final DeferredItem<Item> BRASS_INGOT = ITEMS.registerSimpleItem("brass_ingot");
    public static final DeferredItem<Item> BRASS_NUGGET = ITEMS.registerSimpleItem("brass_nugget");
    public static final DeferredItem<Item> BRASS_PLATE = ITEMS.registerSimpleItem("brass_plate");
    public static final DeferredItem<Item> BRASS_WIRE = ITEMS.registerSimpleItem("brass_wire");
    public static final DeferredItem<Item> BRASS_DUST = ITEMS.registerSimpleItem("brass_dust");
    public static final DeferredItem<Item> BRASS_ROD = ITEMS.registerSimpleItem("brass_rod");

    // ── Steel ────────────────────────────────────────────────────────────
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.registerSimpleItem("steel_ingot");
    public static final DeferredItem<Item> STEEL_NUGGET = ITEMS.registerSimpleItem("steel_nugget");
    public static final DeferredItem<Item> STEEL_PLATE = ITEMS.registerSimpleItem("steel_plate");
    public static final DeferredItem<Item> STEEL_WIRE = ITEMS.registerSimpleItem("steel_wire");
    public static final DeferredItem<Item> STEEL_DUST = ITEMS.registerSimpleItem("steel_dust");
    public static final DeferredItem<Item> STEEL_ROD = ITEMS.registerSimpleItem("steel_rod");

    // ── Tungsten Steel ───────────────────────────────────────────────────
    public static final DeferredItem<Item> TUNGSTEN_STEEL_INGOT = ITEMS.registerSimpleItem("tungsten_steel_ingot");
    public static final DeferredItem<Item> TUNGSTEN_STEEL_NUGGET = ITEMS.registerSimpleItem("tungsten_steel_nugget");
    public static final DeferredItem<Item> TUNGSTEN_STEEL_PLATE = ITEMS.registerSimpleItem("tungsten_steel_plate");
    public static final DeferredItem<Item> TUNGSTEN_STEEL_WIRE = ITEMS.registerSimpleItem("tungsten_steel_wire");
    public static final DeferredItem<Item> TUNGSTEN_STEEL_DUST = ITEMS.registerSimpleItem("tungsten_steel_dust");
    public static final DeferredItem<Item> TUNGSTEN_STEEL_ROD = ITEMS.registerSimpleItem("tungsten_steel_rod");

    // ── Tungsten ─────────────────────────────────────────────────────────
    public static final DeferredItem<Item> TUNGSTEN_INGOT = ITEMS.registerSimpleItem("tungsten_ingot");
    public static final DeferredItem<Item> RAW_TUNGSTEN = ITEMS.registerSimpleItem("raw_tungsten");
    public static final DeferredItem<Item> TUNGSTEN_NUGGET = ITEMS.registerSimpleItem("tungsten_nugget");
    public static final DeferredItem<Item> TUNGSTEN_PLATE = ITEMS.registerSimpleItem("tungsten_plate");
    public static final DeferredItem<Item> TUNGSTEN_WIRE = ITEMS.registerSimpleItem("tungsten_wire");
    public static final DeferredItem<Item> TUNGSTEN_DUST = ITEMS.registerSimpleItem("tungsten_dust");
    public static final DeferredItem<Item> CRUSHED_RAW_TUNGSTEN = ITEMS.registerSimpleItem("crushed_raw_tungsten");
    public static final DeferredItem<Item> TUNGSTEN_ROD = ITEMS.registerSimpleItem("tungsten_rod");

    // ── Titanium ─────────────────────────────────────────────────────────
    public static final DeferredItem<Item> TITANIUM_INGOT = ITEMS.registerSimpleItem("titanium_ingot");
    public static final DeferredItem<Item> RAW_TITANIUM = ITEMS.registerSimpleItem("raw_titanium");
    public static final DeferredItem<Item> TITANIUM_NUGGET = ITEMS.registerSimpleItem("titanium_nugget");
    public static final DeferredItem<Item> TITANIUM_PLATE = ITEMS.registerSimpleItem("titanium_plate");
    public static final DeferredItem<Item> TITANIUM_WIRE = ITEMS.registerSimpleItem("titanium_wire");
    public static final DeferredItem<Item> TITANIUM_DUST = ITEMS.registerSimpleItem("titanium_dust");
    public static final DeferredItem<Item> CRUSHED_RAW_TITANIUM = ITEMS.registerSimpleItem("crushed_raw_titanium");
    public static final DeferredItem<Item> TITANIUM_ROD = ITEMS.registerSimpleItem("titanium_rod");

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}