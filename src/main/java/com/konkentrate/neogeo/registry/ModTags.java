package com.konkentrate.neogeo.registry;

import com.konkentrate.neogeo.NeoGeo;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        /// Block tags registry
        public static final TagKey<Block> ORES_ZINC = createTag("ores/zinc");
        public static final TagKey<Block> ORES_TIN = createTag("ores/tin");
        public static final TagKey<Block> ORES_TUNGSTEN = createTag("ores/tungsten");
        public static final TagKey<Block> ORES_TITANIUM = createTag("ores/titanium");

        // Forge Common generic ore tags for compatibility
        public static final TagKey<Block> ORES_IN_GROUND_STONE = BlockTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ores_in_ground/stone"));
        public static final TagKey<Block> ORES_IN_GROUND_DEEPSLATE = BlockTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ores_in_ground/deepslate"));

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, name));
        }

    }

    public static class Items {
        /// Item tags registry

        // Zinc standardized tags (using Forge common namespace for compatibility)
        public static final TagKey<Item> INGOTS_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/zinc"));
        public static final TagKey<Item> NUGGETS_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "nuggets/zinc"));
        public static final TagKey<Item> ORES_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ores/zinc"));
        public static final TagKey<Item> RAW_ORES_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "raw_ores/zinc"));
        public static final TagKey<Item> STORAGE_BLOCKS_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/zinc"));
        public static final TagKey<Item> STORAGE_BLOCKS_RAW_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/raw_zinc"));

        // Tech mod compatibility tags
        public static final TagKey<Item> PLATES_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "plates/zinc"));
        public static final TagKey<Item> WIRES_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "wires/zinc"));
        public static final TagKey<Item> DUSTS_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "dusts/zinc"));
        public static final TagKey<Item> CRUSHED_ORES_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "crushed_ores/zinc"));
        public static final TagKey<Item> RODS_ZINC = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/zinc"));

        // Tin standardized tags
        public static final TagKey<Item> INGOTS_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/tin"));
        public static final TagKey<Item> NUGGETS_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "nuggets/tin"));
        public static final TagKey<Item> ORES_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ores/tin"));
        public static final TagKey<Item> RAW_ORES_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "raw_ores/tin"));
        public static final TagKey<Item> STORAGE_BLOCKS_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/tin"));
        public static final TagKey<Item> STORAGE_BLOCKS_RAW_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/raw_tin"));
        public static final TagKey<Item> PLATES_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "plates/tin"));
        public static final TagKey<Item> WIRES_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "wires/tin"));
        public static final TagKey<Item> DUSTS_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "dusts/tin"));
        public static final TagKey<Item> CRUSHED_ORES_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "crushed_ores/tin"));
        public static final TagKey<Item> RODS_TIN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/tin"));

        // Tungsten standardized tags
        public static final TagKey<Item> INGOTS_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/tungsten"));
        public static final TagKey<Item> NUGGETS_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "nuggets/tungsten"));
        public static final TagKey<Item> ORES_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ores/tungsten"));
        public static final TagKey<Item> RAW_ORES_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "raw_ores/tungsten"));
        public static final TagKey<Item> STORAGE_BLOCKS_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/tungsten"));
        public static final TagKey<Item> STORAGE_BLOCKS_RAW_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/raw_tungsten"));
        public static final TagKey<Item> PLATES_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "plates/tungsten"));
        public static final TagKey<Item> WIRES_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "wires/tungsten"));
        public static final TagKey<Item> DUSTS_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "dusts/tungsten"));
        public static final TagKey<Item> CRUSHED_ORES_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "crushed_ores/tungsten"));
        public static final TagKey<Item> RODS_TUNGSTEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/tungsten"));

        // Bronze standardized tags
        public static final TagKey<Item> INGOTS_BRONZE_MODERN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/bronze"));
        public static final TagKey<Item> NUGGETS_BRONZE = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "nuggets/bronze"));
        public static final TagKey<Item> STORAGE_BLOCKS_BRONZE = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/bronze"));
        public static final TagKey<Item> PLATES_BRONZE = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "plates/bronze"));
        public static final TagKey<Item> WIRES_BRONZE = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "wires/bronze"));
        public static final TagKey<Item> DUSTS_BRONZE = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "dusts/bronze"));
        public static final TagKey<Item> RODS_BRONZE = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/bronze"));

        // Brass standardized tags
        public static final TagKey<Item> INGOTS_BRASS = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/brass"));
        public static final TagKey<Item> NUGGETS_BRASS = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "nuggets/brass"));
        public static final TagKey<Item> STORAGE_BLOCKS_BRASS = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/brass"));
        public static final TagKey<Item> PLATES_BRASS = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "plates/brass"));
        public static final TagKey<Item> WIRES_BRASS = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "wires/brass"));
        public static final TagKey<Item> DUSTS_BRASS = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "dusts/brass"));
        public static final TagKey<Item> RODS_BRASS = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/brass"));

        // Steel standardized tags
        public static final TagKey<Item> INGOTS_STEEL_MODERN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/steel"));
        public static final TagKey<Item> NUGGETS_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "nuggets/steel"));
        public static final TagKey<Item> STORAGE_BLOCKS_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/steel"));
        public static final TagKey<Item> PLATES_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "plates/steel"));
        public static final TagKey<Item> WIRES_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "wires/steel"));
        public static final TagKey<Item> DUSTS_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "dusts/steel"));
        public static final TagKey<Item> RODS_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/steel"));

        // Tungsten Steel standardized tags
        public static final TagKey<Item> INGOTS_TUNGSTEN_STEEL_MODERN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/tungsten_steel"));
        public static final TagKey<Item> NUGGETS_TUNGSTEN_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "nuggets/tungsten_steel"));
        public static final TagKey<Item> STORAGE_BLOCKS_TUNGSTEN_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/tungsten_steel"));
        public static final TagKey<Item> PLATES_TUNGSTEN_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "plates/tungsten_steel"));
        public static final TagKey<Item> WIRES_TUNGSTEN_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "wires/tungsten_steel"));
        public static final TagKey<Item> DUSTS_TUNGSTEN_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "dusts/tungsten_steel"));
        public static final TagKey<Item> RODS_TUNGSTEN_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/tungsten_steel"));

        // Titanium standardized tags
        public static final TagKey<Item> INGOTS_TITANIUM_MODERN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/titanium"));
        public static final TagKey<Item> NUGGETS_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "nuggets/titanium"));
        public static final TagKey<Item> ORES_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ores/titanium"));
        public static final TagKey<Item> RAW_ORES_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "raw_ores/titanium"));
        public static final TagKey<Item> STORAGE_BLOCKS_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/titanium"));
        public static final TagKey<Item> STORAGE_BLOCKS_RAW_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/raw_titanium"));
        public static final TagKey<Item> PLATES_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "plates/titanium"));
        public static final TagKey<Item> WIRES_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "wires/titanium"));
        public static final TagKey<Item> DUSTS_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "dusts/titanium"));
        public static final TagKey<Item> CRUSHED_ORES_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "crushed_ores/titanium"));
        public static final TagKey<Item> RODS_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/titanium"));

        // Used to detect bronze ingots from any mod
        public static final TagKey<Item> INGOTS_BRONZE = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/bronze"));

        // Used to detect steel ingots from any mod
        public static final TagKey<Item> INGOTS_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/steel"));

        // Used to accept any wooden rod (sticks + mod equivalents)
        public static final TagKey<Item> RODS_WOODEN = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "rods/wooden"));

        // Used to detect tungsten steel ingots from any mod
        public static final TagKey<Item> INGOTS_TUNGSTEN_STEEL = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/tungsten_steel"));

        // Used to detect titanium ingots from any mod
        public static final TagKey<Item> INGOTS_TITANIUM = ItemTags.create(
                ResourceLocation.fromNamespaceAndPath("c", "ingots/titanium"));

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, name));
        }

    }
}
