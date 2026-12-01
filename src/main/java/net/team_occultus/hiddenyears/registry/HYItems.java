package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.item.medicines.ComplexPotionItem;
import net.team_occultus.hiddenyears.item.tools.*;
import net.team_occultus.hiddenyears.item.treasures.CoinItem;
import net.team_occultus.hiddenyears.item.treasures.OblivionGemItem;
import net.team_occultus.hiddenyears.item.treasures.RecordItem;
import net.team_occultus.hiddenyears.item.treasures.TravelGemItem;

import java.util.LinkedList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public final class HYItems {
    public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(HiddenYears.MOD_ID);
    public static final List<Supplier<Item>> EQUIPMENTS = new LinkedList<>();
    // Materials
    //default
    public static final DeferredItem<Item> COAL_DUST = register("coal_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COAL_NUGGET = register("coal_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_DUST = register("copper_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_NUGGET = register("copper_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_DUST = register("diamond_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_NUGGET = register("diamond_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> EMERALD_DUST = register("emerald_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> EMERALD_NUGGET = register("emerald_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GOLD_DUST = register("gold_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GOLD_SAND = register("gold_sand", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IRON_DUST = register("iron_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LAPIS_DUST = register("lapis_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LAPIS_NUGGET = register("lapis_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGIC_DUST = register("magic_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGIC_FIRE = register("magic_fire", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGIC_ORIGIN = register("magic_origin", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_DUST = register("netherite_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_NUGGET = register("netherite_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> QUARTZ_DUST = register("quartz_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> QUARTZ_NUGGET = register("quartz_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> REDSTONE_NUGGET = register("redstone_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STONE_NUGGET = register("stone_nugget", () -> new Item(new Item.Properties()));
    //crystal
    public static final DeferredItem<Item> CRYSTAL_DUST = register("crystal_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRYSTAL_INGOT = register("crystal_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRYSTAL_NUGGET = register("crystal_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ENCHANTED_AMETHYST_SHARD = register("enchanted_amethyst_shard", () -> new Item(new Item.Properties()));
    //embryos
    public static final DeferredItem<Item> END_STONE_EMBRYO = register("end_stone_embryo", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERRACK_EMBRYO = register("netherrack_embryo", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STONE_EMBRYO = register("stone_embryo", () -> new Item(new Item.Properties()));
    //frigid_steel
    public static final DeferredItem<Item> FRIGID_STEEL_DUST = register("frigid_steel_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FRIGID_STEEL_INGOT = register("frigid_steel_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FRIGID_STEEL_NUGGET = register("frigid_steel_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_STEEL = register("raw_steel", () -> new Item(new Item.Properties()));
    //originite
    public static final DeferredItem<Item> ORIGINITE_DUST = register("originite_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ORIGINITE_INGOT = register("originite_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ORIGINITE_NUGGET = register("originite_nugget", () -> new Item(new Item.Properties()));
    //refined_rock
    public static final DeferredItem<Item> REFINED_ROCK_DUST = register("refined_rock_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> REFINED_ROCK_INGOT = register("refined_rock_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> REFINED_ROCK_NUGGET = register("refined_rock_nugget", () -> new Item(new Item.Properties()));
    //sand_herb
    public static final DeferredItem<Item> RABBIT_PAW = register("rabbit_paw", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SAND_BONE = register("sand_bone", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SAND_SPIDER_EYE = register("sandcaust_spider_eye", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SCORPION_PINCERS = register("scorpion_pincers", () -> new Item(new Item.Properties()));
    //silver
    public static final DeferredItem<Item> RAW_SILVER = register("raw_silver", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SILVER_DUST = register("silver_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SILVER_INGOT = register("silver_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SILVER_NUGGET = register("silver_nugget", () -> new Item(new Item.Properties()));
    //sparkling_copper
    public static final DeferredItem<Item> SPARKLING_COPPER_DUST = register("sparkling_copper_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPARKLING_COPPER_INGOT = register("sparkling_copper_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPARKLING_COPPER_NUGGET = register("sparkling_copper_nugget", () -> new Item(new Item.Properties()));
    //sparkling_gold
    public static final DeferredItem<Item> SPARKLING_GOLD_DUST = register("sparkling_gold_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPARKLING_GOLD_INGOT = register("sparkling_gold_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPARKLING_GOLD_NUGGET = register("sparkling_gold_nugget", () -> new Item(new Item.Properties()));
    // Medicines
    public static final DeferredItem<ComplexPotionItem> COMPLEX_POTION = register("complex_potion", () -> new ComplexPotionItem(new Item.Properties().component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true).stacksTo(1).food(ComplexPotionItem.FOOD_PROPERTIES)));
    // Tools
    //bone
    public static final DeferredItem<AxeItem> BONE_AXE = register("bone_axe", AxeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 3, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone"))));
    public static final DeferredItem<DaggerItem> BONE_DAGGER = register("bone_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 72, 15, 6, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_dagger"))));
    public static final DeferredItem<HammerItem> BONE_HAMMER = register("bone_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 240, 6, 3, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> BONE_HOE = register("bone_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 4, 3, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone"))));
    public static final DeferredItem<PickaxeItem> BONE_PICKAXE = register("bone_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 3, 3, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone"))));
    public static final DeferredItem<SawItem> BONE_SAW = register("bone_saw", SawItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 6, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone"))));
    public static final DeferredItem<ShovelItem> BONE_SHOVEL = register("bone_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 3, 3, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_shovel"))));
    public static final DeferredItem<SledgehammerItem> BONE_SLEDGEHAMMER = register("bone_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 96, 2, 7, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> BONE_SWORD = register("bone_sword", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 15, 5, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_sword"))));
    //copper
    public static final DeferredItem<DaggerItem> COPPER_DAGGER = register("copper_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 115, 15, 8, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "copper_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "copper_dagger"))));
    public static final DeferredItem<HammerItem> COPPER_HAMMER = register("copper_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 320, 7, 2, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> COPPER_SAW = register("copper_saw", SawItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 160, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "copper_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "copper_ingot"))));
    public static final DeferredItem<SledgehammerItem> COPPER_SLEDGEHAMMER = register("copper_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 128, 2, 7, 1, () -> Ingredient.EMPTY);
    //crystal
    public static final DeferredItem<AxeItem> CRYSTAL_AXE = register("crystal_axe", AxeItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 8, 7, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot"))));
    public static final DeferredItem<DaggerItem> CRYSTAL_DAGGER = register("crystal_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 960, 15, 11, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_dagger"))));
    public static final DeferredItem<HammerItem> CRYSTAL_HAMMER = register("crystal_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 3200, 11, 6, 10, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> CRYSTAL_HOE = register("crystal_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 8, 6, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot"))));
    public static final DeferredItem<PickaxeItem> CRYSTAL_PICKAXE = register("crystal_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 8, 6, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot"))));
    public static final DeferredItem<SawItem> CRYSTAL_SAW = register("crystal_saw", SawItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 11, 7, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot"))));
    public static final DeferredItem<ShovelItem> CRYSTAL_SHOVEL = register("crystal_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 8, 6, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_shovel"))));
    public static final DeferredItem<SledgehammerItem> CRYSTAL_SLEDGEHAMMER = register("crystal_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1280, 2, 11, 10, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> CRYSTAL_SWORD = register("crystal_sword", SwordItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 15, 9, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_sword"))));
    //diamond
    public static final DeferredItem<CrowbarItem> DIAMOND_CROWBAR = register("diamond_crowbar", CrowbarItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1561, 11, 7, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "diamond_crowbar")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "diamond"))));
    public static final DeferredItem<DaggerItem> DIAMOND_DAGGER = register("diamond_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 937, 15, 10, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "diamond")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "diamond_dagger"))));
    public static final DeferredItem<HammerItem> DIAMOND_HAMMER = register("diamond_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 3122, 11, 4, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> DIAMOND_SAW = register("diamond_saw", SawItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1561, 11, 7, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "diamond_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "diamond"))));
    public static final DeferredItem<SledgehammerItem> DIAMOND_SLEDGEHAMMER = register("diamond_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1248, 2, 9, 1, () -> Ingredient.EMPTY);
    //frigid_steel
    public static final DeferredItem<AxeItem> STEEL_AXE = register("frigid_steel_axe", AxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 14, 14, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot"))));
    public static final DeferredItem<DaggerItem> STEEL_DAGGER = register("frigid_steel_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2700, 15, 18, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_dagger"))));
    public static final DeferredItem<HammerItem> STEEL_HAMMER = register("frigid_steel_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 8000, 17, 13, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> STEEL_HOE = register("frigid_steel_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 14, 13, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot"))));
    public static final DeferredItem<PickaxeItem> STEEL_PICKAXE = register("frigid_steel_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 14, 13, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot"))));
    public static final DeferredItem<SawItem> STEEL_SAW = register("frigid_steel_saw", SawItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 17, 14, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot"))));
    public static final DeferredItem<ShovelItem> STEEL_SHOVEL = register("frigid_steel_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 16, 13, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_shovel"))));
    public static final DeferredItem<SledgehammerItem> STEEL_SLEDGEHAMMER = register("frigid_steel_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3600, 2, 18, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> STEEL_SWORD = register("frigid_steel_sword", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 15, 15, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_sword"))));
    //golden
    public static final DeferredItem<CrowbarItem> GOLDEN_CROWBAR = register("golden_crowbar", CrowbarItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 32, 15, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "golden_crowbar")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "gold_ingot"))));
    public static final DeferredItem<DaggerItem> GOLDEN_DAGGER = register("golden_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 19, 15, 7, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "gold_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "golden_dagger"))));
    public static final DeferredItem<HammerItem> GOLDEN_HAMMER = register("golden_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 64, 15, 1, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> GOLDEN_SAW = register("golden_saw", SawItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 32, 15, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "golden_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "gold_ingot"))));
    public static final DeferredItem<SledgehammerItem> GOLDEN_SLEDGEHAMMER = register("golden_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 25, 2, 6, 1, () -> Ingredient.EMPTY);
    //iron
    public static final DeferredItem<CrowbarItem> IRON_CROWBAR = register("iron_crowbar", CrowbarItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 250, 9, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "iron_crowbar")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "iron_ingot"))));
    public static final DeferredItem<DaggerItem> IRON_DAGGER = register("iron_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 150, 15, 9, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "iron_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "iron_dagger"))));
    public static final DeferredItem<HammerItem> IRON_HAMMER = register("iron_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 500, 9, 3, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> IRON_SAW = register("iron_saw", SawItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 250, 9, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "iron_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "iron_ingot"))));
    public static final DeferredItem<SledgehammerItem> IRON_SLEDGEHAMMER = register("iron_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 200, 2, 8, 1, () -> Ingredient.EMPTY);
    //netherite
    public static final DeferredItem<DaggerItem> NETHERITE_DAGGER = register("netherite_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1219, 15, 11, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "netherite_dagger"))));
    public static final DeferredItem<HammerItem> NETHERITE_HAMMER = register("netherite_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4062, 12, 5, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> NETHERITE_SAW = register("netherite_saw", SawItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2031, 12, 8, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "netherite_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_ingot"))));
    public static final DeferredItem<SledgehammerItem> NETHERITE_SLEDGEHAMMER = register("netherite_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1624, 2, 10, 1, () -> Ingredient.EMPTY);
    //originite
    public static final DeferredItem<AxeItem> ORIGINITE_AXE = register("originite_axe", AxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 12, 11, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot"))));
    public static final DeferredItem<DaggerItem> ORIGINITE_DAGGER = register("originite_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1800, 15, 15, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_dagger"))));
    public static final DeferredItem<HammerItem> ORIGINITE_HAMMER = register("originite_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 6000, 15, 10, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> ORIGINITE_HOE = register("originite_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 12, 10, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot"))));
    public static final DeferredItem<PickaxeItem> ORIGINITE_PICKAXE = register("originite_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 12, 10, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot"))));
    public static final DeferredItem<SawItem> ORIGINITE_SAW = register("originite_saw", SawItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 15, 11, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot"))));
    public static final DeferredItem<ShovelItem> ORIGINITE_SHOVEL = register("originite_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 14, 10, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_shovel"))));
    public static final DeferredItem<SledgehammerItem> ORIGINITE_SLEDGEHAMMER = register("originite_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2400, 2, 15, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> ORIGINITE_SWORD = register("originite_sword", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 15, 12, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_sword"))));
    //refined_rock
    public static final DeferredItem<AxeItem> REFINED_ROCK_AXE = register("refined_rock_axe", AxeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 5, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot"))));
    public static final DeferredItem<DaggerItem> REFINED_ROCK_DAGGER = register("refined_rock_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 15, 9, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_dagger"))));
    public static final DeferredItem<HammerItem> REFINED_ROCK_HAMMER = register("refined_rock_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 400, 8, 4, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> REFINED_ROCK_HOE = register("refined_rock_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 5, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot"))));
    public static final DeferredItem<PickaxeItem> REFINED_ROCK_PICKAXE = register("refined_rock_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 5, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot"))));
    public static final DeferredItem<SawItem> REFINED_ROCK_SAW = register("refined_rock_saw", SawItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 8, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot"))));
    public static final DeferredItem<ShovelItem> REFINED_ROCK_SHOVEL = register("refined_rock_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 5, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_shovel"))));
    public static final DeferredItem<SledgehammerItem> REFINED_ROCK_SLEDGEHAMMER = register("refined_rock_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 160, 2, 9, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> REFINED_ROCK_SWORD = register("refined_rock_sword", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 15, 7, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_sword"))));
    //silver
    public static final DeferredItem<AxeItem> SILVER_AXE = register("silver_axe", AxeItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 7, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot"))));
    public static final DeferredItem<DaggerItem> SILVER_DAGGER = register("silver_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 480, 15, 10, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_dagger"))));
    public static final DeferredItem<HammerItem> SILVER_HAMMER = register("silver_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 1600, 10, 5, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> SILVER_HOE = register("silver_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot"))));
    public static final DeferredItem<PickaxeItem> SILVER_PICKAXE = register("silver_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot"))));
    public static final DeferredItem<SawItem> SILVER_SAW = register("silver_saw", SawItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 10, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot"))));
    public static final DeferredItem<ShovelItem> SILVER_SHOVEL = register("silver_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_shovel"))));
    public static final DeferredItem<SledgehammerItem> SILVER_SLEDGEHAMMER = register("silver_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 640, 2, 10, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> SILVER_SWORD = register("silver_sword", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 15, 8, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_sword"))));
    //sparkling_gold
    public static final DeferredItem<AxeItem> SPARKLING_GOLD_AXE = register("sparkling_gold_axe", AxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 22, 7, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot"))));
    public static final DeferredItem<DaggerItem> SPARKLING_GOLD_DAGGER = register("sparkling_gold_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1200, 25, 11, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_dagger"))));
    public static final DeferredItem<HammerItem> SPARKLING_GOLD_HAMMER = register("sparkling_gold_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4000, 25, 6, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> SPARKLING_GOLD_HOE = register("sparkling_gold_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 22, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot"))));
    public static final DeferredItem<PickaxeItem> SPARKLING_GOLD_PICKAXE = register("sparkling_gold_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 22, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot"))));
    public static final DeferredItem<SawItem> SPARKLING_GOLD_SAW = register("sparkling_gold_saw", SawItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 25, 7, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot"))));
    public static final DeferredItem<ShovelItem> SPARKLING_GOLD_SHOVEL = register("sparkling_gold_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 24, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_shovel"))));
    public static final DeferredItem<SledgehammerItem> SPARKLING_GOLD_SLEDGEHAMMER = register("sparkling_gold_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1600, 2, 11, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> SPARKLING_GOLD_SWORD = register("sparkling_gold_sword", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 15, 8, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_sword"))));
    //stone
    public static final DeferredItem<DaggerItem> STONE_DAGGER = register("stone_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 79, 15, 8, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "stone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "cobblestone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "stone_dagger"))));
    public static final DeferredItem<HammerItem> STONE_HAMMER = register("stone_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 262, 7, 2, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> STONE_SAW = register("stone_saw", SawItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 131, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "stone_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "cobblestone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "stone"))));
    public static final DeferredItem<SledgehammerItem> STONE_SLEDGEHAMMER = register("stone_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 104, 2, 7, 1, () -> Ingredient.EMPTY);
    //wooden
    public static final DeferredItem<DaggerItem> WOODEN_DAGGER = register("wooden_dagger", DaggerItem::new, BlockTags.INCORRECT_FOR_WOODEN_TOOL, 35, 15, 7, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "planks")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "wooden_dagger"))));
    public static final DeferredItem<HammerItem> WOODEN_HAMMER = register("wooden_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_WOODEN_TOOL, 120, 5, 1, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> WOODEN_SAW = register("wooden_saw", SawItem::new, BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 5, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "wooden_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "planks"))));
    public static final DeferredItem<SledgehammerItem> WOODEN_SLEDGEHAMMER = register("wooden_sledgehammer", SledgehammerItem::new, BlockTags.INCORRECT_FOR_WOODEN_TOOL, 48, 2, 6, 1, () -> Ingredient.EMPTY);
    // Treasures
    //default
    public static final DeferredItem<Item> AARU_DREAM_ITEM = register("aaru_dream", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ANCIENT_SCRAP_ITEM = register("ancient_scrap", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLEAK_TOTEM_ITEM = register("bleak_totem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLESSING_OF_ISIS_ITEM = register("blessing_of_isis", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DRIFT_SAND_KEY_ITEM = register("drift_sand_key", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> EROSION_TOTEM_ITEM = register("erosion_totem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LIGHTNING_KEY_ITEM = register("lightning_key", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SOUL_OF_FEAR_ITEM = register("soul_of_fear", () -> new Item(new Item.Properties()));
    //babels
    public static final DeferredItem<Item> BABEL_TOWER_WRECKAGE_SAND_ITEM = register("babel_tower_wreckage_sand", () -> new Item(new Item.Properties()));
    //coins
    public static final DeferredItem<CoinItem> COPPER_COIN_ITEM = register("copper_coin", () -> new CoinItem(10));
    public static final DeferredItem<CoinItem> DIAMOND_COIN_ITEM = register("diamond_coin", () -> new CoinItem(500));
    public static final DeferredItem<CoinItem> ECHO_COIN_ITEM = register("echo_coin", () -> new CoinItem(1000));
    public static final DeferredItem<CoinItem> GOLD_COIN_ITEM = register("gold_coin", () -> new CoinItem(100));
    //stack_of
    public static final DeferredItem<CoinItem> STACK_OF_COPPER_COIN_ITEM = register("stack_of_copper_coin", () -> new CoinItem(90));
    public static final DeferredItem<CoinItem> STACK_OF_DIAMOND_COIN_ITEM = register("stack_of_diamond_coin", () -> new CoinItem(4500));
    public static final DeferredItem<CoinItem> STACK_OF_ECHO_COIN_ITEM = register("stack_of_echo_coin", () -> new CoinItem(9000));
    public static final DeferredItem<CoinItem> STACK_OF_GOLD_COIN_ITEM = register("stack_of_gold_coin", () -> new CoinItem(900));
    //gems
    public static final DeferredItem<Item> ANCIENT_EXTRACTS_ITEM = register("ancient_extracts", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HOME_GEM_ITEM = register("home_gem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RETURN_GEM_ITEM = register("return_gem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RUBY_ITEM = register("ruby", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPARKLING_STONE_ITEM = register("sparkling_stone", () -> new Item(new Item.Properties()));
    public static final DeferredItem<OblivionGemItem> OBLIVION_GEM_ITEM = register("oblivion_gem", () -> new OblivionGemItem(new Item.Properties()));
    public static final DeferredItem<TravelGemItem> TRAVEL_GEM_ITEM = register("travel_gem", () -> new TravelGemItem(new Item.Properties()));
    public static final DeferredItem<Item> DECISION_GEM_ITEM = register("decision_gem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARCHER_GEM_ITEM = register("archer_gem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PASTOR_GEM_ITEM = register("pastor_gem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WIZARD_GEM_ITEM = register("wizard_gem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WARRIOR_GEM_ITEM = register("warrior_gem", () -> new Item(new Item.Properties()));
    //records
    public static final DeferredItem<RecordItem> RECORD_PHARAOHS_ITEM = register("record_pharaohs", () -> new RecordItem(new Item.Properties()));
    public static final DeferredItem<RecordItem> RECORD_PLAINS_ITEM = register("record_plains", () -> new RecordItem(new Item.Properties()));
    public static final DeferredItem<RecordItem> RECORD_RUBY_ITEM = register("record_ruby", () -> new RecordItem(new Item.Properties()));
    public static final DeferredItem<RecordItem> RECORD_SAND_BREATH_ITEM = register("record_sand_breath", () -> new RecordItem(new Item.Properties()));
    public static final DeferredItem<RecordItem> RECORD_GLOOM_OF_THE_WOODS_ITEM = register("record_gloom_of_the_woods", () -> new RecordItem(new Item.Properties()));
    public static final DeferredItem<RecordItem> RECORD_SILENT_SNOW_ITEM = register("record_silent_snow", () -> new RecordItem(new Item.Properties()));
    //start
    public static final DeferredItem<Item> OCCULTUS_WATCH_ITEM = register("occultus_watch", () -> new Item(new Item.Properties()));
    // Weapons
    //arrow
    public static final DeferredItem<Item> DAY_LIGHT_ARROW = register("daylight_arrow", () -> new Item(new Item.Properties()));

    private static <T extends Item> DeferredItem<T> register(String id, BiFunction<Tier, Item.Properties, T> factory, TagKey<Block> incorrectForDrops, int uses, float speed, float attackDamage, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        Tier tier = new SimpleTier(incorrectForDrops, uses, speed, attackDamage, enchantmentValue, repairIngredient);
        Item.Properties properties = new Item.Properties().attributes(DiggerItem.createAttributes(tier, 0.0F, -2.4F));
        return register(id, () -> factory.apply(tier, properties));
    }

    public static <T extends Item> DeferredItem<T> register(String id, Supplier<T> item) {
        return REGISTRY.register(id, item);
    }
}
