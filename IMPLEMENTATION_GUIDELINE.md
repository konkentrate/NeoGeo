# NeoGeo Material Implementation Guideline

This document outlines the complete step-by-step process for adding a new ore/material system (like zinc) to NeoGeo mod using datagen, registry patterns, and standardized tags.

## Overview

This implementation adds a complete material system including:
- Ore blocks (stone + deepslate variants)
- Raw material items
- Refined ingot items
- Nugget items (for subdivision)
- Storage blocks
- Full crafting recipes
- Loot tables
- Block/item tags with Forge Common standardized tags
- World generation (ore veins)
- Creative tab integration
- Localization

## Prerequisites

Before starting, ensure you have:
- A NeoForge Minecraft mod project set up
- Registry classes: `ModItems.java`, `ModBlocks.java`, `ModTags.java`
- Datagen providers in place
- Creative tabs registry
- Language files

---

## Step 1: Define Material Name & Variants

Choose a consistent naming scheme following Minecraft conventions:

**Example: Zinc**
- Material name: `zinc`
- Ore: `zinc_ore` (stone) + `deepslate_zinc_ore` (deepslate)
- Raw form: `raw_zinc`
- Refined form: `zinc_ingot`
- Nugget: `zinc_nugget`
- Storage blocks: `zinc_block` + `raw_zinc_block`

### Naming Pattern Rules
- **Deepslate variants**: Use `deepslate_{material}_ore` (NOT `{material}_deepslate_ore`)
- **Block IDs**: Use lowercase with underscores
- **Field names**: Use UPPER_CASE with underscores
- **Storage blocks**: Use `{material}_block` and `raw_{material}_block`

---

## Step 2: Add Items to Registry (ModItems.java)

### File: `src/main/java/com/konkentrate/neogeo/registry/ModItems.java`

Add all item registrations:

```java
// ── Zinc ─────────────────────────────────────────────────────────────
public static final DeferredItem<Item> ZINC_INGOT = ITEMS.registerSimpleItem("zinc_ingot");
public static final DeferredItem<Item> RAW_ZINC = ITEMS.registerSimpleItem("raw_zinc");
public static final DeferredItem<Item> ZINC_NUGGET = ITEMS.registerSimpleItem("zinc_nugget");

// ── Zinc Tech Mod Compatibility ──────────────────────────────────────
public static final DeferredItem<Item> ZINC_PLATE = ITEMS.registerSimpleItem("zinc_plate");
public static final DeferredItem<Item> ZINC_WIRE = ITEMS.registerSimpleItem("zinc_wire");
public static final DeferredItem<Item> ZINC_DUST = ITEMS.registerSimpleItem("zinc_dust");
public static final DeferredItem<Item> CRUSHED_RAW_ZINC = ITEMS.registerSimpleItem("crushed_raw_zinc");
```

**Items needed:**
- Raw material (what ore drops)
- Refined ingot (result of smelting)
- Nugget (subdivision of ingot)
- Plate (tech mod crafting)
- Wire (tech mod crafting)
- Dust (byproduct/alternative processing)
- Crushed ore (intermediate stage)

---

## Step 3: Add Blocks to Registry (ModBlocks.java)

### File: `src/main/java/com/konkentrate/neogeo/registry/ModBlocks.java`

Add all block registrations with appropriate properties:

```java
// ── Zinc ─────────────────────────────────────────────────────────────
public static final DeferredBlock<Block> ZINC_ORE = registerBlock("zinc_ore",
        () -> new DropExperienceBlock(UniformInt.of(2, 4),
                BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
public static final DeferredBlock<Block> DEEPSLATE_ZINC_ORE = registerBlock("deepslate_zinc_ore",
        () -> new DropExperienceBlock(UniformInt.of(3, 6),
                BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
public static final DeferredBlock<Block> ZINC_BLOCK = registerBlock("zinc_block",
        () -> new Block(BlockBehaviour.Properties.of()
                .strength(5f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
public static final DeferredBlock<Block> RAW_ZINC_BLOCK = registerBlock("raw_zinc_block",
        () -> new Block(BlockBehaviour.Properties.of()
                .strength(5f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
```

**Blocks needed:**
- Stone ore
- Deepslate ore
- Refined storage block
- Raw storage block

**Block properties guide:**
- **Ore strength**: 3.0 (stone) / 4.0 (deepslate)
- **Storage block strength**: 5.0
- **Experience drops**: 2-4 (stone) / 3-6 (deepslate)
- **Tool requirement**: Typically iron for zinc-tier
- **Sounds**: `SoundType.STONE` / `SoundType.DEEPSLATE` / `SoundType.METAL`

---

## Step 4: Define Tags (ModTags.java)

### File: `src/main/java/com/konkentrate/neogeo/registry/ModTags.java`

Add block and item tags using Forge Common namespace for cross-mod compatibility:

```java
public static class Blocks {
    public static final TagKey<Block> ORES_ZINC = createTag("ores/zinc");
    
    private static TagKey<Block> createTag(String name) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, name));
    }
}

public static class Items {
    // Standardized Forge Common tags (namespace: "c:")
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
    
    private static TagKey<Item> createTag(String name) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, name));
    }
}
```

**Tag naming pattern:**
- Forge Common tags use namespace `"c"` (lowercase c for common)
- Mod-specific tags use `NeoGeo.MODID` namespace
- Follow pattern: `{category}/{material}` (e.g., `ingots/zinc`, `ores/zinc`)

---

## Step 5: Setup Datagen - Block Tags

### File: `src/main/java/com/konkentrate/neogeo/datagen/ModBlockTagProvider.java`

```java
@Override
protected void addTags(HolderLookup.Provider provider) {
    // ── Zinc ─────────────────────────────────────────────────────────────
    tag(ModTags.Blocks.ORES_ZINC)
            .add(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get());

    // Vanilla mineable/pickaxe tag
    tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get(),
                 ModBlocks.ZINC_BLOCK.get(), ModBlocks.RAW_ZINC_BLOCK.get());

    // Vanilla needs_iron_tool tag (zinc ores require iron tools to drop)
    tag(BlockTags.NEEDS_IRON_TOOL)
            .add(ModBlocks.ZINC_ORE.get(), ModBlocks.DEEPSLATE_ZINC_ORE.get(),
                 ModBlocks.ZINC_BLOCK.get(), ModBlocks.RAW_ZINC_BLOCK.get());
}
```

**Key vanilla tags:**
- `BlockTags.MINEABLE_WITH_PICKAXE` - Makes ore minable with pickaxe
- `BlockTags.NEEDS_IRON_TOOL` - Requires iron+ tool to drop items
- `BlockTags.NEEDS_STONE_TOOL` - For earlier tier materials

---

## Step 6: Setup Datagen - Item Tags

### File: `src/main/java/com/konkentrate/neogeo/datagen/ModItemTagProvider.java`

```java
@Override
protected void addTags(HolderLookup.Provider provider) {
    // ── Zinc Standardized Tags (Forge Common) ────────────────────────────
    tag(ModTags.Items.INGOTS_ZINC)
            .add(ModItems.ZINC_INGOT.get());

    tag(ModTags.Items.NUGGETS_ZINC)
            .add(ModItems.ZINC_NUGGET.get());

    tag(ModTags.Items.ORES_ZINC)
            .add(ModBlocks.ZINC_ORE.get().asItem(),
                 ModBlocks.DEEPSLATE_ZINC_ORE.get().asItem());

    tag(ModTags.Items.RAW_ORES_ZINC)
            .add(ModItems.RAW_ZINC.get());

    tag(ModTags.Items.STORAGE_BLOCKS_ZINC)
            .add(ModBlocks.ZINC_BLOCK.get().asItem());

    tag(ModTags.Items.STORAGE_BLOCKS_RAW_ZINC)
            .add(ModBlocks.RAW_ZINC_BLOCK.get().asItem());
}
```

**Key points:**
- Assign all items/blocks to their corresponding Forge Common tags
- Use `.asItem()` to convert blocks to items
- Tags enable cross-mod recipe integration

---

## Step 7: Setup Datagen - Block State Models

### File: `src/main/java/com/konkentrate/neogeo/datagen/ModBlockStateProvider.java`

```java
@Override
protected void registerStatesAndModels() {
    // ── Zinc ─────────────────────────────────────────────────────────────
    blockWithItem(ModBlocks.ZINC_ORE);
    blockWithItem(ModBlocks.DEEPSLATE_ZINC_ORE);
    blockWithItem(ModBlocks.ZINC_BLOCK);
    blockWithItem(ModBlocks.RAW_ZINC_BLOCK);
}

private void blockWithItem(DeferredBlock<?> deferredBlock) {
    simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
}
```

**What this generates:**
- Blockstate JSON files
- Block model files (using `cubeAll` for all-same-texture blocks)
- Block item model files

**Note:** Texture files must be provided at `assets/neogeo/textures/block/{name}.png`

---

## Step 8: Setup Datagen - Item Models

### File: `src/main/java/com/konkentrate/neogeo/datagen/ModItemModelProvider.java`

```java
@Override
protected void registerModels() {
    // ── Zinc ─────────────────────────────────────────────────────────────
    basicItem(ModItems.ZINC_INGOT.get());
    basicItem(ModItems.RAW_ZINC.get());
    basicItem(ModItems.ZINC_NUGGET.get());
}
```

**What this generates:**
- Item model JSON files using `item/handheld` or `item/generated` model

**Note:** Texture files must be provided at `assets/neogeo/textures/item/{name}.png`

---

## Step 9: Setup Datagen - Loot Tables

### File: `src/main/java/com/konkentrate/neogeo/datagen/ModBlockLootTableProvider.java`

```java
@Override
protected void generate() {
    // ── Zinc ─────────────────────────────────────────────────────────────
    add(ModBlocks.ZINC_ORE.get(),
            block -> createOreDrop(ModBlocks.ZINC_ORE.get(), ModItems.RAW_ZINC.get()));
    add(ModBlocks.DEEPSLATE_ZINC_ORE.get(),
            block -> createOreDrop(ModBlocks.DEEPSLATE_ZINC_ORE.get(), ModItems.RAW_ZINC.get()));

    dropSelf(ModBlocks.ZINC_BLOCK.get());
    dropSelf(ModBlocks.RAW_ZINC_BLOCK.get());
}
```

**Loot table functions:**
- `createOreDrop()` - Ore drops item (supports Fortune/Silk Touch via vanilla methods)
- `dropSelf()` - Block drops itself

---

## Step 10: Setup Datagen - Recipes

### File: `src/main/java/com/konkentrate/neogeo/datagen/ModRecipeProvider.java`

```java
@Override
protected void buildRecipes(RecipeOutput out) {
    // ── Zinc Recipes ────────────────────────────────────────────────────────
    // Smelting recipes (raw material → ingot)
    oreSmelting(out, List.of(ModItems.RAW_ZINC.get()), RecipeCategory.MISC, 
                ModItems.ZINC_INGOT.get(), 0.7f, 200, "zinc");
    oreBlasting(out, List.of(ModItems.RAW_ZINC.get()), RecipeCategory.MISC, 
                ModItems.ZINC_INGOT.get(), 0.7f, 100, "zinc");

    // Crafting recipes (storage blocks)
    ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ZINC_BLOCK.get())
            .pattern("III")
            .pattern("III")
            .pattern("III")
            .define('I', ModItems.ZINC_INGOT.get())
            .unlockedBy("has_zinc_ingot", has(ModItems.ZINC_INGOT.get()))
            .save(out);

    // Unpacking recipes (block → 9 items, shapeless)
    ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ZINC_INGOT.get(), 9)
            .requires(ModBlocks.ZINC_BLOCK.get())
            .unlockedBy("has_zinc_block", has(ModBlocks.ZINC_BLOCK.get()))
            .save(out, ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, "zinc_ingot_from_block"));

    // Raw block crafting
    ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_ZINC_BLOCK.get())
            .pattern("RRR")
            .pattern("RRR")
            .pattern("RRR")
            .define('R', ModItems.RAW_ZINC.get())
            .unlockedBy("has_raw_zinc", has(ModItems.RAW_ZINC.get()))
            .save(out);

    // Raw block unpacking
    ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.RAW_ZINC.get(), 9)
            .requires(ModBlocks.RAW_ZINC_BLOCK.get())
            .unlockedBy("has_raw_zinc_block", has(ModBlocks.RAW_ZINC_BLOCK.get()))
            .save(out, ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, "raw_zinc_from_block"));

    // Nugget subdivision
    ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ZINC_NUGGET.get(), 9)
            .requires(ModItems.ZINC_INGOT.get())
            .unlockedBy("has_zinc_ingot", has(ModItems.ZINC_INGOT.get()))
            .save(out);

    // Nugget combination (9 nuggets → 1 ingot)
    ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ZINC_INGOT.get())
            .requires(ModItems.ZINC_NUGGET.get(), 9)
            .unlockedBy("has_zinc_nugget", has(ModItems.ZINC_NUGGET.get()))
            .save(out, ResourceLocation.fromNamespaceAndPath(NeoGeo.MODID, "zinc_ingot_from_nuggets"));
}
```

**Recipe types:**
- `oreSmelting()` - Furnace recipes (200 ticks = 10 seconds typical)
- `oreBlasting()` - Blast furnace recipes (100 ticks = 5 seconds)
- `ShapedRecipeBuilder` - 3x3 grid patterns
- `ShapelessRecipeBuilder` - No pattern needed

**Recipe parameters:**
- `RecipeCategory` - Where it appears in recipe book
- XP reward (e.g., 0.7f)
- Cook time in ticks (200 = 1 stack, 100 = half stack)
- `.unlockedBy()` - Unlock condition
- `.save()` - With optional custom name for disambiguation

---

## Step 11: World Generation - Ore Vein

### File: `src/main/resources/presets/layered/data/neogeo/worldgen/configured_feature/vein_{material}.json`

Create: `vein_zinc.json`

```json
{
  "type": "neogeo:ore_vein",
  "config": {
    "length": {
      "type": "minecraft:uniform",
      "min_inclusive": 20,
      "max_inclusive": 40
    },
    "thickness": {
      "type": "minecraft:uniform",
      "min_inclusive": 0.5,
      "max_exclusive": 1.5
    },
    "curvature": {
      "type": "minecraft:uniform",
      "min_inclusive": 0.15,
      "max_exclusive": 0.36
    },
    "irregularity": {
      "type": "minecraft:constant",
      "value": 0.3
    },
    "targets": [
      {
        "predicate": {
          "type": "minecraft:matching_blocks",
          "blocks": ["minecraft:stone"]
        },
        "state_provider": {
          "type": "minecraft:simple_state_provider",
          "state": {
            "Name": "neogeo:zinc_ore"
          }
        }
      },
      {
        "predicate": {
          "type": "minecraft:matching_blocks",
          "blocks": ["minecraft:deepslate"]
        },
        "state_provider": {
          "type": "minecraft:simple_state_provider",
          "state": {
            "Name": "neogeo:deepslate_zinc_ore"
          }
        }
      }
    ]
  }
}
```

**Vein parameters:**
- `length` - Vein length range (20-40 blocks typical)
- `thickness` - Vein cross-section size (0.5-1.5 typical)
- `curvature` - How curved the vein is (0.15-0.36 typical)
- `irregularity` - Randomness in path (0.3 typical)
- `targets` - Maps block types to ore variants

**Note:** Requires `neogeo:ore_vein` feature to be registered in `ModFeatures.java`

---

## Step 12: Localization

### File: `src/main/resources/assets/neogeo/lang/en_us.json`

```json
{
  "block.neogeo.zinc_ore": "Zinc Ore",
  "block.neogeo.deepslate_zinc_ore": "Deepslate Zinc Ore",
  "block.neogeo.zinc_block": "Block of Zinc",
  "block.neogeo.raw_zinc_block": "Block of Raw Zinc",

  "item.neogeo.zinc_ingot": "Zinc Ingot",
  "item.neogeo.raw_zinc": "Raw Zinc",
  "item.neogeo.zinc_nugget": "Zinc Nugget"
}
```

**Key naming pattern:**
- Blocks: `"block.{modid}.{name}": "{Display Name}"`
- Items: `"item.{modid}.{name}": "{Display Name}"`

---

## Step 14: Tech Mod Compatibility Items (Optional)

For compatibility with tech mods like Create, Immersive Engineering, etc., add:

### File: `src/main/java/com/konkentrate/neogeo/registry/ModItems.java`

```java
// ── Zinc Tech Mod Compatibility ──────────────────────────────────────
public static final DeferredItem<Item> ZINC_PLATE = ITEMS.registerSimpleItem("zinc_plate");
public static final DeferredItem<Item> ZINC_WIRE = ITEMS.registerSimpleItem("zinc_wire");
public static final DeferredItem<Item> ZINC_DUST = ITEMS.registerSimpleItem("zinc_dust");
public static final DeferredItem<Item> CRUSHED_RAW_ZINC = ITEMS.registerSimpleItem("crushed_raw_zinc");
public static final DeferredItem<Item> ZINC_ROD = ITEMS.registerSimpleItem("zinc_rod");
```

### File: `src/main/java/com/konkentrate/neogeo/registry/ModTags.java`

Add to `Items` class:

```java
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
```

### File: `src/main/java/com/konkentrate/neogeo/datagen/ModItemModelProvider.java`

```java
// ── Zinc Tech Mod Compatibility ──────────────────────────────────────
basicItem(ModItems.ZINC_PLATE.get());
basicItem(ModItems.ZINC_WIRE.get());
basicItem(ModItems.ZINC_DUST.get());
basicItem(ModItems.CRUSHED_RAW_ZINC.get());
basicItem(ModItems.ZINC_ROD.get());
```

### File: `src/main/java/com/konkentrate/neogeo/datagen/ModItemTagProvider.java`

Add to `addTags()` method:

```java
// ── Zinc Tech Mod Compatibility Tags ─────────────────────────────────
tag(ModTags.Items.PLATES_ZINC)
        .add(ModItems.ZINC_PLATE.get());

tag(ModTags.Items.WIRES_ZINC)
        .add(ModItems.ZINC_WIRE.get());

tag(ModTags.Items.DUSTS_ZINC)
        .add(ModItems.ZINC_DUST.get());

tag(ModTags.Items.CRUSHED_ORES_ZINC)
        .add(ModItems.CRUSHED_RAW_ZINC.get());

tag(ModTags.Items.RODS_ZINC)
        .add(ModItems.ZINC_ROD.get());
```

### File: `src/main/java/com/konkentrate/neogeo/registry/ModCreativeTabs.java`

Add to creative tab `displayItems()`:

```java
// ── Zinc Tech Mod Compatibility ──────────────────────────────────────
output.accept(ModItems.ZINC_PLATE.get());
output.accept(ModItems.ZINC_WIRE.get());
output.accept(ModItems.ZINC_DUST.get());
output.accept(ModItems.CRUSHED_RAW_ZINC.get());
output.accept(ModItems.ZINC_ROD.get());
```

### File: `src/main/resources/assets/neogeo/lang/en_us.json`

```json
"item.neogeo.zinc_plate": "Zinc Plate",
"item.neogeo.zinc_wire": "Zinc Wire",
"item.neogeo.zinc_dust": "Zinc Dust",
"item.neogeo.crushed_raw_zinc": "Crushed Raw Zinc",
"item.neogeo.zinc_rod": "Zinc Rod"
```

**Tech mod item purposes:**
- **Plate**: Used in circuits, machinery, structures
- **Wire**: Used in energy transmission, circuits
- **Dust**: Byproduct of grinding, alternative smelting ingredient
- **Crushed ore**: Intermediate stage (ore → crushed → dust/concentrate)
- **Rod**: Structural component, machinery parts

---

### File: `src/main/java/com/konkentrate/neogeo/registry/ModCreativeTabs.java`

```java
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
                })
                .build());
```

**Tab setup:**
- One generalized `NEOGEO_TAB` for all mod content
- `displayItems()` accepts all items/blocks in logical order
- Use `icon()` for the tab icon (typically refined ingot)

**Order suggestion:**
1. Raw material
2. Refined ingot
3. Nugget
4. Stone ore
5. Deepslate ore
6. Refined block
7. Raw block

Add corresponding language string:
```json
"itemGroup.neogeo.content": "NeoGeo"
```

---

## Complete File Checklist

When adding a new material, modify/create these files:

- [ ] `ModItems.java` - Add raw, ingot, nugget items
- [ ] `ModBlocks.java` - Add stone ore, deepslate ore, storage blocks
- [ ] `ModTags.java` - Add Forge Common tags (c: namespace)
- [ ] `ModBlockTagProvider.java` - Assign blocks to tags
- [ ] `ModItemTagProvider.java` - Assign items to tags
- [ ] `ModBlockStateProvider.java` - Generate block models
- [ ] `ModItemModelProvider.java` - Generate item models
- [ ] `ModBlockLootTableProvider.java` - Define loot tables
- [ ] `ModRecipeProvider.java` - Add all recipes
- [ ] `ModCreativeTabs.java` - Add items to creative tab
- [ ] `en_us.json` - Add localization strings
- [ ] `vein_{material}.json` - Create worldgen feature
- [ ] Block textures at `assets/neogeo/textures/block/{name}.png`
- [ ] Item textures at `assets/neogeo/textures/item/{name}.png`

### Optional - Tech Mod Compatibility
- [ ] `ModItems.java` - Add plate, wire, dust, crushed items
- [ ] `ModTags.java` - Add tech mod tags
- [ ] `ModItemModelProvider.java` - Add tech item models
- [ ] `ModItemTagProvider.java` - Assign tech items to tags
- [ ] `ModCreativeTabs.java` - Add tech items to tab
- [ ] `en_us.json` - Add tech item localization
- [ ] Tech item textures

---

## Running Datagen

To generate all JSON files from datagen:

```bash
./gradlew runData
```

This generates:
- Recipe JSON files
- Loot table JSON files
- Tag JSON files
- Block state JSON files
- Model JSON files

---

## Testing Checklist

After implementation, test:

- [ ] Items appear in creative tab
- [ ] Ore blocks place and break correctly
- [ ] Ores drop correct items
- [ ] Fortune/Silk Touch work on ores
- [ ] Smelting recipes work (furnace + blast furnace)
- [ ] Crafting recipes work
- [ ] Storage block packing/unpacking works
- [ ] Nugget conversion works
- [ ] Ore veins generate in world
- [ ] Tool requirements enforced (iron pickaxe needed)
- [ ] Tags are properly recognized by other mods

---

## Material Tier Reference

When creating new materials, consider tier:

| Tier | Tool | Ore Strength | Storage Strength | XP Drop | Sound |
|------|------|--------------|------------------|---------|-------|
| Stone | Stone | 1.5 | 2.5 | 0-2 | STONE |
| Iron | Iron | 3.0 | 5.0 | 2-4 | METAL |
| Diamond | Diamond | 3.0 | 5.0 | 3-4 | METAL |
| Deepslate | Iron+ | 4.0 | 5.0 | 3-6 | DEEPSLATE |

**Zinc is iron-tier** with:
- Ore strength: 3.0 (stone), 4.0 (deepslate)
- Storage strength: 5.0
- XP drops: 2-4 (stone), 3-6 (deepslate)
- Tool: Iron pickaxe

---

## Common Pitfalls to Avoid

1. **Naming inconsistency** - Use `deepslate_{material}_ore` not `{material}_deepslate_ore`
2. **Missing tags** - Always use Forge Common tags (c: namespace) for cross-mod compatibility
3. **Forgotten localization** - Add all display names to en_us.json
4. **Missing recipes** - Include both furnace AND blast furnace recipes
5. **No loot tables** - Ores must have loot table entries
6. **Missing textures** - Generate all JSONs but textures are manual
7. **Wrong recipe counts** - Use 9 items = 1 block, 9 nuggets = 1 ingot
8. **Creative tab empty** - Add items with `.accept()` in displayItems
9. **Inconsistent XP** - Use consistent XP formula (deepslate typically 1.5x stone)
10. **Forgotten worldgen** - Ore needs configured feature + placement rules

---

## Future Enhancements

Beyond basic implementation, consider:

- [ ] Tools made from material (pickaxe, axe, etc.)
- [ ] Armor made from material
- [ ] Special abilities or uses
- [ ] Custom block models (beyond cubeAll)
- [ ] Loot table modifiers for vanilla structures
- [ ] Enchanted variants
- [ ] Multi-stage processing (ore → concentrate → ingot)
- [ ] Byproducts from smelting
- [ ] Custom sounds
- [ ] Particle effects

---

## Reference Commands

**Run datagen:**
```bash
./gradlew runData
```

**Build and run mod:**
```bash
./gradlew runClient
```

**Search for usages:**
- Use IDE search for `ModItems.ZINC_INGOT` to find all references
- Check `ModTags` for tag definitions
- Check `ModBlocks` for block properties

---

## End of Guidelines

Use this document as a step-by-step template when implementing new materials. Each step builds on previous ones, so follow the order carefully.

For subsequent implementations, reference this guide and adapt the material name while following the same structure and patterns.

