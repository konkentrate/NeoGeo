package com.konkentrate.neogeo.registry;

import com.konkentrate.neogeo.NeoGeo;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NeoGeo.MODID);

    public static final Supplier<CreativeModeTab> NEOTOOLS_TAB = CREATIVE_TABS.register("neotools_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.neotools"))
                    .icon(() -> new ItemStack(Items.COPPER_ORE))
                    .displayItems((parameters, output) -> {

                        // Add here, below...


                    })
                    .build());

    public static final Supplier<CreativeModeTab> NEOGEO_TAB = CREATIVE_TABS.register("neogeo_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.neogeo.content"))
                    .icon(() -> new ItemStack(ModItems.ZINC_INGOT.get()))
                    .displayItems((parameters, output) -> {
                        // ── Zinc Items & Blocks ──────────────────────────────────────────────────
                        output.accept(ModItems.ZINC_INGOT.get());
                        output.accept(ModItems.RAW_ZINC.get());
                        output.accept(ModItems.ZINC_NUGGET.get());
                        output.accept(ModBlocks.ZINC_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_ZINC_ORE.get());
                        output.accept(ModBlocks.ZINC_BLOCK.get());
                        output.accept(ModBlocks.RAW_ZINC_BLOCK.get());
                        output.accept(ModItems.ZINC_PLATE.get());
                        output.accept(ModItems.ZINC_WIRE.get());
                        output.accept(ModItems.ZINC_DUST.get());
                        output.accept(ModItems.CRUSHED_RAW_ZINC.get());
                        output.accept(ModItems.ZINC_ROD.get());

                        // ── Tin Items & Blocks ──────────────────────────────────────────────────────
                        output.accept(ModItems.TIN_INGOT.get());
                        output.accept(ModItems.RAW_TIN.get());
                        output.accept(ModItems.TIN_NUGGET.get());
                        output.accept(ModBlocks.TIN_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_TIN_ORE.get());
                        output.accept(ModBlocks.TIN_BLOCK.get());
                        output.accept(ModBlocks.RAW_TIN_BLOCK.get());
                        output.accept(ModItems.TIN_PLATE.get());
                        output.accept(ModItems.TIN_WIRE.get());
                        output.accept(ModItems.TIN_DUST.get());
                        output.accept(ModItems.CRUSHED_RAW_TIN.get());
                        output.accept(ModItems.TIN_ROD.get());

                        // ── Bronze Items & Blocks ───────────────────────────────────────────────────
                        output.accept(ModItems.BRONZE_INGOT.get());
                        output.accept(ModItems.BRONZE_NUGGET.get());
                        output.accept(ModBlocks.BRONZE_BLOCK.get());
                        output.accept(ModItems.BRONZE_PLATE.get());
                        output.accept(ModItems.BRONZE_WIRE.get());
                        output.accept(ModItems.BRONZE_DUST.get());
                        output.accept(ModItems.BRONZE_ROD.get());

                        // ── Brass Items & Blocks ────────────────────────────────────────────────────
                        output.accept(ModItems.BRASS_INGOT.get());
                        output.accept(ModItems.BRASS_NUGGET.get());
                        output.accept(ModBlocks.BRASS_BLOCK.get());
                        output.accept(ModItems.BRASS_PLATE.get());
                        output.accept(ModItems.BRASS_WIRE.get());
                        output.accept(ModItems.BRASS_DUST.get());
                        output.accept(ModItems.BRASS_ROD.get());

                        // ── Steel Items & Blocks ────────────────────────────────────────────────────
                        output.accept(ModItems.STEEL_INGOT.get());
                        output.accept(ModItems.STEEL_NUGGET.get());
                        output.accept(ModBlocks.STEEL_BLOCK.get());
                        output.accept(ModItems.STEEL_PLATE.get());
                        output.accept(ModItems.STEEL_WIRE.get());
                        output.accept(ModItems.STEEL_DUST.get());
                        output.accept(ModItems.STEEL_ROD.get());

                        // ── Tungsten Steel Items & Blocks ───────────────────────────────────────────
                        output.accept(ModItems.TUNGSTEN_STEEL_INGOT.get());
                        output.accept(ModItems.TUNGSTEN_STEEL_NUGGET.get());
                        output.accept(ModBlocks.TUNGSTEN_STEEL_BLOCK.get());
                        output.accept(ModItems.TUNGSTEN_STEEL_PLATE.get());
                        output.accept(ModItems.TUNGSTEN_STEEL_WIRE.get());
                        output.accept(ModItems.TUNGSTEN_STEEL_DUST.get());
                        output.accept(ModItems.TUNGSTEN_STEEL_ROD.get());

                        // ── Titanium Items & Blocks ─────────────────────────────────────────────────
                        output.accept(ModItems.TITANIUM_INGOT.get());
                        output.accept(ModItems.RAW_TITANIUM.get());
                        output.accept(ModItems.TITANIUM_NUGGET.get());
                        output.accept(ModBlocks.TITANIUM_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_TITANIUM_ORE.get());
                        output.accept(ModBlocks.TITANIUM_BLOCK.get());
                        output.accept(ModBlocks.RAW_TITANIUM_BLOCK.get());
                        output.accept(ModItems.TITANIUM_PLATE.get());
                        output.accept(ModItems.TITANIUM_WIRE.get());
                        output.accept(ModItems.TITANIUM_DUST.get());
                        output.accept(ModItems.CRUSHED_RAW_TITANIUM.get());
                        output.accept(ModItems.TITANIUM_ROD.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }
}

