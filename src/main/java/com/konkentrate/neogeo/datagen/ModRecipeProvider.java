package com.konkentrate.neogeo.datagen;

import com.konkentrate.neogeo.NeoGeo;
import com.konkentrate.neogeo.registry.ModBlocks;
import com.konkentrate.neogeo.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput out) {
        // ── Zinc Recipes ────────────────────────────────────────────────────────
        // Zinc Ingot from Raw Zinc (Smelting)
        oreSmelting(out, List.of(ModItems.RAW_ZINC.get()), RecipeCategory.MISC, ModItems.ZINC_INGOT.get(), 0.7f, 200, "zinc");
        oreBlasting(out, List.of(ModItems.RAW_ZINC.get()), RecipeCategory.MISC, ModItems.ZINC_INGOT.get(), 0.7f, 100, "zinc");

        // Zinc Block from 9 Zinc Ingots
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ZINC_BLOCK.get())
                .pattern("III")
                .pattern("III")
                .pattern("III")
                .define('I', ModItems.ZINC_INGOT.get())
                .unlockedBy("has_zinc_ingot", has(ModItems.ZINC_INGOT.get()))
                .save(out);

        // Zinc Ingot from Zinc Block (Shapeless)
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ZINC_INGOT.get(), 9)
                .requires(ModBlocks.ZINC_BLOCK.get())
                .unlockedBy("has_zinc_block", has(ModBlocks.ZINC_BLOCK.get()))
                .save(out, ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, "zinc_ingot_from_block"));

        // Raw Zinc Block from 9 Raw Zinc
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_ZINC_BLOCK.get())
                .pattern("RRR")
                .pattern("RRR")
                .pattern("RRR")
                .define('R', ModItems.RAW_ZINC.get())
                .unlockedBy("has_raw_zinc", has(ModItems.RAW_ZINC.get()))
                .save(out);

        // Raw Zinc from Raw Zinc Block (Shapeless)
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.RAW_ZINC.get(), 9)
                .requires(ModBlocks.RAW_ZINC_BLOCK.get())
                .unlockedBy("has_raw_zinc_block", has(ModBlocks.RAW_ZINC_BLOCK.get()))
                .save(out, ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, "raw_zinc_from_block"));

        // Zinc Nugget from Zinc Ingot (Shapeless)
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ZINC_NUGGET.get(), 9)
                .requires(ModItems.ZINC_INGOT.get())
                .unlockedBy("has_zinc_ingot", has(ModItems.ZINC_INGOT.get()))
                .save(out);

        // Zinc Ingot from 9 Zinc Nuggets (Shapeless)
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ZINC_INGOT.get())
                .requires(ModItems.ZINC_NUGGET.get(), 9)
                .unlockedBy("has_zinc_nugget", has(ModItems.ZINC_NUGGET.get()))
                .save(out, ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, "zinc_ingot_from_nuggets"));
    }
}
