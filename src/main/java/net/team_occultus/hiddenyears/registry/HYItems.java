package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.item.*;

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
    public static final DeferredItem<SwordItem> BONE_DAGGER = register("bone_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 72, 15, 6, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_dagger"))));
    public static final DeferredItem<PickaxeItem> BONE_HAMMER = register("bone_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 240, 6, 3, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> BONE_HOE = register("bone_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 4, 3, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone"))));
    public static final DeferredItem<PickaxeItem> BONE_PICKAXE = register("bone_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 3, 3, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone"))));
    public static final DeferredItem<SawItem> BONE_SAW = register("bone_saw", SawItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 6, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone"))));
    public static final DeferredItem<ShovelItem> BONE_SHOVEL = register("bone_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 3, 3, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_shovel"))));
    public static final DeferredItem<SwordItem> BONE_SLEDGEHAMMER = register("bone_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 96, 2, 7, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> BONE_SWORD = register("bone_sword", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 15, 5, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "bone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_sword"))));
    //copper
    public static final DeferredItem<SwordItem> COPPER_DAGGER = register("copper_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 115, 15, 8, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "copper_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "copper_dagger"))));
    public static final DeferredItem<PickaxeItem> COPPER_HAMMER = register("copper_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 320, 7, 2, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> COPPER_SAW = register("copper_saw", SawItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 160, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "copper_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "copper_ingot"))));
    public static final DeferredItem<SwordItem> COPPER_SLEDGEHAMMER = register("copper_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 128, 2, 7, 1, () -> Ingredient.EMPTY);
    //crystal
    public static final DeferredItem<AxeItem> CRYSTAL_AXE = register("crystal_axe", AxeItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 8, 7, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot"))));
    public static final DeferredItem<SwordItem> CRYSTAL_DAGGER = register("crystal_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 960, 15, 11, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_dagger"))));
    public static final DeferredItem<PickaxeItem> CRYSTAL_HAMMER = register("crystal_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 3200, 11, 6, 10, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> CRYSTAL_HOE = register("crystal_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 8, 6, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot"))));
    public static final DeferredItem<PickaxeItem> CRYSTAL_PICKAXE = register("crystal_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 8, 6, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot"))));
    public static final DeferredItem<SawItem> CRYSTAL_SAW = register("crystal_saw", SawItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 11, 7, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot"))));
    public static final DeferredItem<ShovelItem> CRYSTAL_SHOVEL = register("crystal_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 8, 6, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_shovel"))));
    public static final DeferredItem<SwordItem> CRYSTAL_SLEDGEHAMMER = register("crystal_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1280, 2, 11, 10, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> CRYSTAL_SWORD = register("crystal_sword", SwordItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 15, 9, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_sword"))));
    //diamond
    public static final DeferredItem<CrowbarItem> DIAMOND_CROWBAR = register("diamond_crowbar", CrowbarItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1561, 11, 7, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "diamond_crowbar")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "diamond"))));
    public static final DeferredItem<SwordItem> DIAMOND_DAGGER = register("diamond_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 937, 15, 10, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "diamond")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "diamond_dagger"))));
    public static final DeferredItem<PickaxeItem> DIAMOND_HAMMER = register("diamond_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 3122, 11, 4, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> DIAMOND_SAW = register("diamond_saw", SawItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1561, 11, 7, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "diamond_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "diamond"))));
    public static final DeferredItem<SwordItem> DIAMOND_SLEDGEHAMMER = register("diamond_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1248, 2, 9, 1, () -> Ingredient.EMPTY);
    //frigid_steel
    public static final DeferredItem<AxeItem> STEEL_AXE = register("frigid_steel_axe", AxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 14, 14, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot"))));
    public static final DeferredItem<SwordItem> STEEL_DAGGER = register("frigid_steel_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2700, 15, 18, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_dagger"))));
    public static final DeferredItem<PickaxeItem> STEEL_HAMMER = register("frigid_steel_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 8000, 17, 13, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> STEEL_HOE = register("frigid_steel_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 14, 13, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot"))));
    public static final DeferredItem<PickaxeItem> STEEL_PICKAXE = register("frigid_steel_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 14, 13, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot"))));
    public static final DeferredItem<SawItem> STEEL_SAW = register("frigid_steel_saw", SawItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 17, 14, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot"))));
    public static final DeferredItem<ShovelItem> STEEL_SHOVEL = register("frigid_steel_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 16, 13, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_shovel"))));
    public static final DeferredItem<SwordItem> STEEL_SLEDGEHAMMER = register("frigid_steel_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3600, 2, 18, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> STEEL_SWORD = register("frigid_steel_sword", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 15, 15, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "frigid_steel_sword"))));
    //golden
    public static final DeferredItem<CrowbarItem> GOLDEN_CROWBAR = register("golden_crowbar", CrowbarItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 32, 15, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "golden_crowbar")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "gold_ingot"))));
    public static final DeferredItem<SwordItem> GOLDEN_DAGGER = register("golden_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 19, 15, 7, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "gold_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "golden_dagger"))));
    public static final DeferredItem<PickaxeItem> GOLDEN_HAMMER = register("golden_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 64, 15, 1, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> GOLDEN_SAW = register("golden_saw", SawItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 32, 15, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "golden_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "gold_ingot"))));
    public static final DeferredItem<SwordItem> GOLDEN_SLEDGEHAMMER = register("golden_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_GOLD_TOOL, 25, 2, 6, 1, () -> Ingredient.EMPTY);
    //iron
    public static final DeferredItem<CrowbarItem> IRON_CROWBAR = register("iron_crowbar", CrowbarItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 250, 9, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "iron_crowbar")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "iron_ingot"))));
    public static final DeferredItem<SwordItem> IRON_DAGGER = register("iron_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 150, 15, 9, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "iron_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "iron_dagger"))));
    public static final DeferredItem<PickaxeItem> IRON_HAMMER = register("iron_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 500, 9, 3, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> IRON_SAW = register("iron_saw", SawItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 250, 9, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "iron_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "iron_ingot"))));
    public static final DeferredItem<SwordItem> IRON_SLEDGEHAMMER = register("iron_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 200, 2, 8, 1, () -> Ingredient.EMPTY);
    //netherite
    public static final DeferredItem<SwordItem> NETHERITE_DAGGER = register("netherite_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1219, 15, 11, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "netherite_dagger"))));
    public static final DeferredItem<PickaxeItem> NETHERITE_HAMMER = register("netherite_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4062, 12, 5, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> NETHERITE_SAW = register("netherite_saw", SawItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2031, 12, 8, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "netherite_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "netherite_ingot"))));
    public static final DeferredItem<SwordItem> NETHERITE_SLEDGEHAMMER = register("netherite_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1624, 2, 10, 1, () -> Ingredient.EMPTY);
    //originite
    public static final DeferredItem<AxeItem> ORIGINITE_AXE = register("originite_axe", AxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 12, 11, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot"))));
    public static final DeferredItem<SwordItem> ORIGINITE_DAGGER = register("originite_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1800, 15, 15, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_dagger"))));
    public static final DeferredItem<PickaxeItem> ORIGINITE_HAMMER = register("originite_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 6000, 15, 10, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> ORIGINITE_HOE = register("originite_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 12, 10, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot"))));
    public static final DeferredItem<PickaxeItem> ORIGINITE_PICKAXE = register("originite_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 12, 10, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot"))));
    public static final DeferredItem<SawItem> ORIGINITE_SAW = register("originite_saw", SawItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 15, 11, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot"))));
    public static final DeferredItem<ShovelItem> ORIGINITE_SHOVEL = register("originite_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 14, 10, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_shovel"))));
    public static final DeferredItem<SwordItem> ORIGINITE_SLEDGEHAMMER = register("originite_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2400, 2, 15, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> ORIGINITE_SWORD = register("originite_sword", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 15, 12, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_sword"))));
    //refined_rock
    public static final DeferredItem<AxeItem> REFINED_ROCK_AXE = register("refined_rock_axe", AxeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 5, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot"))));
    public static final DeferredItem<SwordItem> REFINED_ROCK_DAGGER = register("refined_rock_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 15, 9, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_dagger"))));
    public static final DeferredItem<PickaxeItem> REFINED_ROCK_HAMMER = register("refined_rock_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 400, 8, 4, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> REFINED_ROCK_HOE = register("refined_rock_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 5, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot"))));
    public static final DeferredItem<PickaxeItem> REFINED_ROCK_PICKAXE = register("refined_rock_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 5, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot"))));
    public static final DeferredItem<SawItem> REFINED_ROCK_SAW = register("refined_rock_saw", SawItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 8, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot"))));
    public static final DeferredItem<ShovelItem> REFINED_ROCK_SHOVEL = register("refined_rock_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 5, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_shovel"))));
    public static final DeferredItem<SwordItem> REFINED_ROCK_SLEDGEHAMMER = register("refined_rock_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 160, 2, 9, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> REFINED_ROCK_SWORD = register("refined_rock_sword", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 15, 7, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_sword"))));
    //silver
    public static final DeferredItem<AxeItem> SILVER_AXE = register("silver_axe", AxeItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 7, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot"))));
    public static final DeferredItem<SwordItem> SILVER_DAGGER = register("silver_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 480, 15, 10, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_dagger"))));
    public static final DeferredItem<PickaxeItem> SILVER_HAMMER = register("silver_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 1600, 10, 5, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> SILVER_HOE = register("silver_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot"))));
    public static final DeferredItem<PickaxeItem> SILVER_PICKAXE = register("silver_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot"))));
    public static final DeferredItem<SawItem> SILVER_SAW = register("silver_saw", SawItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 10, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot"))));
    public static final DeferredItem<ShovelItem> SILVER_SHOVEL = register("silver_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_shovel"))));
    public static final DeferredItem<SwordItem> SILVER_SLEDGEHAMMER = register("silver_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 640, 2, 10, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> SILVER_SWORD = register("silver_sword", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 15, 8, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_sword"))));
    //sparkling_gold
    public static final DeferredItem<AxeItem> SPARKLING_GOLD_AXE = register("sparkling_gold_axe", AxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 22, 7, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_axe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot"))));
    public static final DeferredItem<SwordItem> SPARKLING_GOLD_DAGGER = register("sparkling_gold_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1200, 25, 11, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_dagger"))));
    public static final DeferredItem<PickaxeItem> SPARKLING_GOLD_HAMMER = register("sparkling_gold_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4000, 25, 6, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<HoeItem> SPARKLING_GOLD_HOE = register("sparkling_gold_hoe", HoeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 22, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_hoe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot"))));
    public static final DeferredItem<PickaxeItem> SPARKLING_GOLD_PICKAXE = register("sparkling_gold_pickaxe", PickaxeItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 22, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_pickaxe")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot"))));
    public static final DeferredItem<SawItem> SPARKLING_GOLD_SAW = register("sparkling_gold_saw", SawItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 25, 7, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot"))));
    public static final DeferredItem<ShovelItem> SPARKLING_GOLD_SHOVEL = register("sparkling_gold_shovel", ShovelItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 24, 6, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_shovel"))));
    public static final DeferredItem<SwordItem> SPARKLING_GOLD_SLEDGEHAMMER = register("sparkling_gold_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 1600, 2, 11, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SwordItem> SPARKLING_GOLD_SWORD = register("sparkling_gold_sword", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 15, 8, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_ingot")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_sword"))));
    //stone
    public static final DeferredItem<SwordItem> STONE_DAGGER = register("stone_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 79, 15, 8, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "stone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "cobblestone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "stone_dagger"))));
    public static final DeferredItem<PickaxeItem> STONE_HAMMER = register("stone_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 262, 7, 2, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> STONE_SAW = register("stone_saw", SawItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 131, 7, 5, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "stone_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "cobblestone")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "stone"))));
    public static final DeferredItem<SwordItem> STONE_SLEDGEHAMMER = register("stone_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 104, 2, 7, 1, () -> Ingredient.EMPTY);
    //wooden
    public static final DeferredItem<SwordItem> WOODEN_DAGGER = register("wooden_dagger", SwordItem::new, BlockTags.INCORRECT_FOR_WOODEN_TOOL, 35, 15, 7, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "planks")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "wooden_dagger"))));
    public static final DeferredItem<PickaxeItem> WOODEN_HAMMER = register("wooden_hammer", HammerItem::new, BlockTags.INCORRECT_FOR_WOODEN_TOOL, 120, 5, 1, 1, () -> Ingredient.EMPTY);
    public static final DeferredItem<SawItem> WOODEN_SAW = register("wooden_saw", SawItem::new, BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 5, 4, 10, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "wooden_saw")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "planks"))));
    public static final DeferredItem<SwordItem> WOODEN_SLEDGEHAMMER = register("wooden_sledgehammer", SwordItem::new, BlockTags.INCORRECT_FOR_WOODEN_TOOL, 48, 2, 6, 1, () -> Ingredient.EMPTY);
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
    public static final DeferredItem<RecordItem> RECORD_MUTAS_ITEM = register("record_mutas", () -> new RecordItem(new Item.Properties()));
    //start
    public static final DeferredItem<Item> OCCULTUS_WATCH_ITEM = register("occultus_watch", () -> new Item(new Item.Properties()));
    // Weapons
    //arrow
    public static final DeferredItem<Item> DAY_LIGHT_ARROW = register("daylight_arrow", () -> new Item(new Item.Properties()));

    // Armors (Bedrock items/armors; stats from wearable.protection / durability.max_durability)
    public static final DeferredItem<ArmorItem> BONE_HELMET = armor("bone_helmet", HYArmorMaterials.BONE, ArmorItem.Type.HELMET, 121);
    public static final DeferredItem<ArmorItem> BONE_CHESTPLATE = armor("bone_chestplate", HYArmorMaterials.BONE, ArmorItem.Type.CHESTPLATE, 176);
    public static final DeferredItem<ArmorItem> BONE_LEGGINGS = armor("bone_leggings", HYArmorMaterials.BONE, ArmorItem.Type.LEGGINGS, 165);
    public static final DeferredItem<ArmorItem> BONE_BOOTS = armor("bone_boots", HYArmorMaterials.BONE, ArmorItem.Type.BOOTS, 143);
    public static final DeferredItem<ArmorItem> CRYSTAL_HELMET = armor("crystal_helmet", HYArmorMaterials.CRYSTAL, ArmorItem.Type.HELMET, 385);
    public static final DeferredItem<ArmorItem> CRYSTAL_CHESTPLATE = armor("crystal_chestplate", HYArmorMaterials.CRYSTAL, ArmorItem.Type.CHESTPLATE, 560);
    public static final DeferredItem<ArmorItem> CRYSTAL_LEGGINGS = armor("crystal_leggings", HYArmorMaterials.CRYSTAL, ArmorItem.Type.LEGGINGS, 525);
    public static final DeferredItem<ArmorItem> CRYSTAL_BOOTS = armor("crystal_boots", HYArmorMaterials.CRYSTAL, ArmorItem.Type.BOOTS, 455);
    public static final DeferredItem<ArmorItem> DRIFT_SAND_CORONET = armor("drift_sand_coronet", HYArmorMaterials.DRIFT_SAND, ArmorItem.Type.HELMET, 500);
    public static final DeferredItem<ArmorItem> ISIS_CROWN = armor("isis_crown", HYArmorMaterials.ISIS_CROWN, ArmorItem.Type.HELMET, 1200);
    public static final DeferredItem<ArmorItem> RUBY_CROWN = armor("ruby_crown", HYArmorMaterials.RUBY_CROWN, ArmorItem.Type.HELMET, 1200);
    public static final DeferredItem<ArmorItem> FRIGID_STEEL_HELMET = armor("frigid_steel_helmet", HYArmorMaterials.FRIGID_STEEL, ArmorItem.Type.HELMET, 825);
    public static final DeferredItem<ArmorItem> FRIGID_STEEL_CHESTPLATE = armor("frigid_steel_chestplate", HYArmorMaterials.FRIGID_STEEL, ArmorItem.Type.CHESTPLATE, 1200);
    public static final DeferredItem<ArmorItem> FRIGID_STEEL_LEGGINGS = armor("frigid_steel_leggings", HYArmorMaterials.FRIGID_STEEL, ArmorItem.Type.LEGGINGS, 1125);
    public static final DeferredItem<ArmorItem> FRIGID_STEEL_BOOTS = armor("frigid_steel_boots", HYArmorMaterials.FRIGID_STEEL, ArmorItem.Type.BOOTS, 975);
    public static final DeferredItem<ArmorItem> ORIGINITE_HELMET = armor("originite_helmet", HYArmorMaterials.ORIGINITE, ArmorItem.Type.HELMET, 660);
    public static final DeferredItem<ArmorItem> ORIGINITE_CHESTPLATE = armor("originite_chestplate", HYArmorMaterials.ORIGINITE, ArmorItem.Type.CHESTPLATE, 960);
    public static final DeferredItem<ArmorItem> ORIGINITE_LEGGINGS = armor("originite_leggings", HYArmorMaterials.ORIGINITE, ArmorItem.Type.LEGGINGS, 240);
    public static final DeferredItem<ArmorItem> ORIGINITE_BOOTS = armor("originite_boots", HYArmorMaterials.ORIGINITE, ArmorItem.Type.BOOTS, 780);
    public static final DeferredItem<ArmorItem> REFINED_ROCK_HELMET = armor("refined_rock_helmet", HYArmorMaterials.REFINED_ROCK, ArmorItem.Type.HELMET, 385);
    public static final DeferredItem<ArmorItem> REFINED_ROCK_CHESTPLATE = armor("refined_rock_chestplate", HYArmorMaterials.REFINED_ROCK, ArmorItem.Type.CHESTPLATE, 560);
    public static final DeferredItem<ArmorItem> REFINED_ROCK_LEGGINGS = armor("refined_rock_leggings", HYArmorMaterials.REFINED_ROCK, ArmorItem.Type.LEGGINGS, 525);
    public static final DeferredItem<ArmorItem> REFINED_ROCK_BOOTS = armor("refined_rock_boots", HYArmorMaterials.REFINED_ROCK, ArmorItem.Type.BOOTS, 455);
    public static final DeferredItem<ArmorItem> RUBY_HELMET = armor("ruby_helmet", HYArmorMaterials.RUBY, ArmorItem.Type.HELMET, 220);
    public static final DeferredItem<ArmorItem> RUBY_CHESTPLATE = armor("ruby_chestplate", HYArmorMaterials.RUBY, ArmorItem.Type.CHESTPLATE, 320);
    public static final DeferredItem<ArmorItem> RUBY_LEGGINGS = armor("ruby_leggings", HYArmorMaterials.RUBY, ArmorItem.Type.LEGGINGS, 300);
    public static final DeferredItem<ArmorItem> RUBY_BOOTS = armor("ruby_boots", HYArmorMaterials.RUBY, ArmorItem.Type.BOOTS, 260);
    public static final DeferredItem<ArmorItem> SILVER_HELMET = armor("silver_helmet", HYArmorMaterials.SILVER, ArmorItem.Type.HELMET, 275);
    public static final DeferredItem<ArmorItem> SILVER_CHESTPLATE = armor("silver_chestplate", HYArmorMaterials.SILVER, ArmorItem.Type.CHESTPLATE, 400);
    public static final DeferredItem<ArmorItem> SILVER_LEGGINGS = armor("silver_leggings", HYArmorMaterials.SILVER, ArmorItem.Type.LEGGINGS, 375);
    public static final DeferredItem<ArmorItem> SILVER_BOOTS = armor("silver_boots", HYArmorMaterials.SILVER, ArmorItem.Type.BOOTS, 325);
    public static final DeferredItem<ArmorItem> SPARKLING_GOLD_HELMET = armor("sparkling_gold_helmet", HYArmorMaterials.SPARKLING_GOLD, ArmorItem.Type.HELMET, 825);
    public static final DeferredItem<ArmorItem> SPARKLING_GOLD_CHESTPLATE = armor("sparkling_gold_chestplate", HYArmorMaterials.SPARKLING_GOLD, ArmorItem.Type.CHESTPLATE, 1200);
    public static final DeferredItem<ArmorItem> SPARKLING_GOLD_LEGGINGS = armor("sparkling_gold_leggings", HYArmorMaterials.SPARKLING_GOLD, ArmorItem.Type.LEGGINGS, 1125);
    public static final DeferredItem<ArmorItem> SPARKLING_GOLD_BOOTS = armor("sparkling_gold_boots", HYArmorMaterials.SPARKLING_GOLD, ArmorItem.Type.BOOTS, 975);

    // Foods & Medicines (Bedrock minecraft:food + hiddenyears:effective_food)
    //foods
    public static final DeferredItem<Item> CHERRY = register("cherry", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).alwaysEdible().build())));
    public static final DeferredItem<Item> ENCHANTED_RUBY_APPLE = register("enchanted_ruby_apple", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(12).saturationModifier(0.3F).alwaysEdible().build())));
    public static final DeferredItem<EffectFoodItem> ENCHANTED_SANDCAUST_APPLE = register("enchanted_sandcaust_apple", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(6).saturationModifier(0.3F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0), new MobEffectInstance(MobEffects.REGENERATION, 600, 0)), List.of(), false));
    public static final DeferredItem<EffectFoodItem> MAGIC_CHERRY = register("magic_cherry", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(5).saturationModifier(0.3F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.SATURATION, 600, 0)), List.of(), false));
    public static final DeferredItem<Item> RUBY_APPLE = register("ruby_apple", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.3F).alwaysEdible().build())));
    public static final DeferredItem<Item> SAND_FISH = register("sand_fish", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3F).alwaysEdible().build())));
    public static final DeferredItem<EffectFoodItem> SAND_MEAT = register("sand_meat", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(1).saturationModifier(0.3F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.HUNGER, 400, 0)), List.of(), false));
    public static final DeferredItem<EffectFoodItem> SANDCAUST_APPLE = register("sandcaust_apple", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.ABSORPTION, 550, 0), new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 550, 0)), List.of(), false));
    public static final DeferredItem<Item> SCORCHED_MEAT = register("scorched_meat", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.3F).alwaysEdible().build())));
    //medicines
    public static final DeferredItem<EffectFoodItem> COOLING_HERBTEA = register("cooling_herbtea", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build(), List.of(), List.of(), true));
    public static final DeferredItem<EffectFoodItem> DESERT_HERBPOT = register("desert_herbpot", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build(), List.of(), List.of(), true));
    public static final DeferredItem<EffectFoodItem> DESERT_HERBPOT_CONDUIT = register("desert_herbpot_conduit", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.CONDUIT_POWER, 500, 1)), List.of(), false));
    public static final DeferredItem<Item> DESERT_HERBPOT_DROUGHT = register("desert_herbpot_drought", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build())));
    public static final DeferredItem<Item> DESERT_HERBPOT_RAIN = register("desert_herbpot_rain", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build())));
    public static final DeferredItem<EffectFoodItem> DESERT_HERBPOT_RESISTANCE = register("desert_herbpot_resistance", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 500, 1)), List.of(), false));
    public static final DeferredItem<EffectFoodItem> DESERT_HERBPOT_SATURATION = register("desert_herbpot_saturation", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.SATURATION, 500, 1)), List.of(), false));
    public static final DeferredItem<EffectFoodItem> DESERT_HERBPOT_SCORPION = register("desert_herbpot_scorpion", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 4), new MobEffectInstance(MobEffects.HUNGER, 850, 3)), List.of(), false));
    public static final DeferredItem<EffectFoodItem> DESERT_HERBPOT_STRENGTH = register("desert_herbpot_strength", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(1).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 500, 1)), List.of(), false));
    public static final DeferredItem<EffectFoodItem> MEDICINE_1 = register("medicine_1", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.SATURATION, 2400, 0)), List.of(MobEffects.HUNGER, MobEffects.CONFUSION), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_10 = register("medicine_10", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 2400, 0), new MobEffectInstance(MobEffects.WITHER, 2400, 0), new MobEffectInstance(MobEffects.WEAKNESS, 2400, 0)), List.of(), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_11 = register("medicine_11", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(), List.of(), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_12 = register("medicine_12", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 2400, 1)), List.of(MobEffects.BAD_OMEN), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_13 = register("medicine_13", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.WATER_BREATHING, 2000, 0)), List.of(MobEffects.DIG_SLOWDOWN), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_14 = register("medicine_14", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 2400, 0)), List.of(), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_2 = register("medicine_2", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0)), List.of(), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_3 = register("medicine_3", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.NIGHT_VISION, 2000, 0)), List.of(MobEffects.BLINDNESS, MobEffects.DARKNESS), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_4 = register("medicine_4", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.BLINDNESS, 2000, 0), new MobEffectInstance(MobEffects.DARKNESS, 2000, 0)), List.of(MobEffects.NIGHT_VISION), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_5 = register("medicine_5", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.ABSORPTION, 2000, 0)), List.of(MobEffects.POISON, MobEffects.WITHER), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_6 = register("medicine_6", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 2400, 1)), List.of(MobEffects.WEAKNESS), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_7 = register("medicine_7", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 2400, 2)), List.of(MobEffects.MOVEMENT_SLOWDOWN), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_8 = register("medicine_8", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.JUMP, 2400, 2)), List.of(MobEffects.MOVEMENT_SLOWDOWN), true));
    public static final DeferredItem<EffectFoodItem> MEDICINE_9 = register("medicine_9", () -> new EffectFoodItem(new Item.Properties(), new FoodProperties.Builder().nutrition(2).saturationModifier(0.5F).alwaysEdible().build(), List.of(new MobEffectInstance(MobEffects.POISON, 2000, 0)), List.of(), true));

    // Weapons (Bedrock items/weapons)
    //arrows
    public static final DeferredItem<Item> BREEZE_ARROW = register("breeze_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRYSTAL_ENHANCED_ARROW = register("crystal_enhanced_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_ENHANCED_ARROW = register("diamond_enhanced_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ENCHANTED_EXPLODE_ARROW = register("enchanted_explode_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> END_ARROW = register("end_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> EXPLODE_ARROW = register("explode_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FIRE_ARROW = register("fire_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IRON_ENHANCED_ARROW = register("iron_enhanced_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LIGHTNING_ARROW = register("lightning_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_ENHANCED_ARROW = register("netherite_enhanced_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ORIGINITE_ENHANCED_ARROW = register("originite_enhanced_arrow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_ARROW = register("steel_arrow", () -> new Item(new Item.Properties()));
    //bows
    public static final DeferredItem<BowItem> CRYSTAL_ENHANCED_BOW = register("crystal_enhanced_bow", () -> new BowItem(new Item.Properties().durability(800)));
    public static final DeferredItem<BowItem> DAYLIGHT_BOW = register("daylight_bow", () -> new BowItem(new Item.Properties().durability(450)));
    public static final DeferredItem<BowItem> DIAMOND_ENHANCED_BOW = register("diamond_enhanced_bow", () -> new BowItem(new Item.Properties().durability(650)));
    public static final DeferredItem<BowItem> IRON_ENHANCED_BOW = register("iron_enhanced_bow", () -> new BowItem(new Item.Properties().durability(500)));
    public static final DeferredItem<BowItem> NETHERITE_ENHANCED_BOW = register("netherite_enhanced_bow", () -> new BowItem(new Item.Properties().durability(1000)));
    public static final DeferredItem<BowItem> ORIGINITE_ENHANCED_BOW = register("originite_enhanced_bow", () -> new BowItem(new Item.Properties().durability(1500)));
    //crossbows
    public static final DeferredItem<CrossbowItem> BREEZE_CROSSBOW = register("breeze_crossbow", () -> new CrossbowItem(new Item.Properties().durability(800)));
    public static final DeferredItem<CrossbowItem> END_CROSSBOW = register("end_crossbow", () -> new CrossbowItem(new Item.Properties().durability(800)));
    public static final DeferredItem<CrossbowItem> EXPLODE_CROSSBOW = register("explode_crossbow", () -> new CrossbowItem(new Item.Properties().durability(800)));
    public static final DeferredItem<CrossbowItem> FIRE_CROSSBOW = register("fire_crossbow", () -> new CrossbowItem(new Item.Properties().durability(800)));
    public static final DeferredItem<CrossbowItem> LIGHTNING_CROSSBOW = register("lightning_crossbow", () -> new CrossbowItem(new Item.Properties().durability(800)));
    public static final DeferredItem<CrossbowItem> STEEL_CROSSBOW = register("steel_crossbow", () -> new CrossbowItem(new Item.Properties().durability(800)));
    //spears
    public static final DeferredItem<SwordItem> BONE_SPEAR = register("bone_spear", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 120, 15, 3, 15, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "bone_spear"))));
    public static final DeferredItem<SwordItem> CRYSTAL_SPEAR = register("crystal_spear", SwordItem::new, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1600, 15, 6, 50, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "crystal_spear"))));
    public static final DeferredItem<SwordItem> ORIGINITE_SPEAR = register("originite_spear", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 15, 10, 15, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "originite_spear"))));
    public static final DeferredItem<SwordItem> REFINED_ROCK_SPEAR = register("refined_rock_spear", SwordItem::new, BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 15, 4, 15, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "refined_rock_spear"))));
    public static final DeferredItem<SwordItem> SILVER_SPEAR = register("silver_spear", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 800, 15, 5, 15, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "silver_spear"))));
    public static final DeferredItem<SwordItem> SPARKLING_GOLD_SPEAR = register("sparkling_gold_spear", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 15, 6, 15, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sparkling_gold_spear"))));
    public static final DeferredItem<SwordItem> STEEL_SPEAR = register("steel_spear", SwordItem::new, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 4500, 15, 13, 15, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "steel_spear"))));
    //legend_weapons
    public static final DeferredItem<SwordItem> LEGACY_STAFF = register("legacy_staff", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 600, 15, 5, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "legacy_staff")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "magic_origin"))));
    public static final DeferredItem<SwordItem> MUTAS_STAFF = register("mutas_staff", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 600, 15, 5, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "mutas_staff")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "sandstone"))));
    public static final DeferredItem<SwordItem> RADIANT_TOUCH = register("radiant_touch", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 512, 15, 3, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "radiant_touch")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "prismarine_crystals"))));
    public static final DeferredItem<SwordItem> RUBY_IPHON = register("ruby_iphon", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 300, 15, 5, 0, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "ruby_iphon")), BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "ruby_heart"))));
    public static final DeferredItem<SwordItem> SACRED_SWORD = register("sacred_sword", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 1200, 15, 8, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "sacred_sword"))));
    public static final DeferredItem<SwordItem> SHATTERED_SAND_CUDGEL = register("shattered_sand_cudgel", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 500, 15, 6, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "shattered_sand_cudgel"))));
    public static final DeferredItem<SwordItem> SHATTERED_SAND_STAFF = register("shattered_sand_staff", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 1000, 15, 7, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "shattered_sand_staff"))));
    public static final DeferredItem<SwordItem> SUFFERING_SWORD = register("suffering_sword", SwordItem::new, BlockTags.INCORRECT_FOR_IRON_TOOL, 450, 15, 7, 8, () -> Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("hiddenyears", "suffering_sword"))));

    // Articles / Artifacts / Treasures / Boss spawner / Deprecated
    //articles
    public static final DeferredItem<Item> ARTICLE_1 = register("article_1", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_10 = register("article_10", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_11 = register("article_11", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_12 = register("article_12", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_13 = register("article_13", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_14 = register("article_14", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_15 = register("article_15", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_16 = register("article_16", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_17 = register("article_17", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_18 = register("article_18", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_19 = register("article_19", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_20 = register("article_20", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_21 = register("article_21", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_22 = register("article_22", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_23 = register("article_23", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_24 = register("article_24", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_25 = register("article_25", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_26 = register("article_26", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_3 = register("article_3", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_4 = register("article_4", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_5 = register("article_5", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_6 = register("article_6", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_7 = register("article_7", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_8 = register("article_8", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTICLE_9 = register("article_9", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HIDDEN_STORY = register("hidden_story", () -> new Item(new Item.Properties()));
    //artifacts
    public static final DeferredItem<Item> CONTRACT_DUST = register("contract_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CONTRACT_GEM = register("contract_gem", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_BADGE = register("copper_badge", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRUCIFIX_RUNES = register("crucifix_runes", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CURSED_RING = register("cursed_ring", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_BADGE = register("diamond_badge", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ENGULF_GLOVE = register("engulf_glove", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FARMERS_HAT = register("farmers_hat", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FIGHTERS_GLOVE = register("fighters_glove", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FIRE_CAPE = register("fire_cape", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GLUTTONOUS_RUNES = register("gluttonous_runes", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GOLDEN_BADGE = register("golden_badge", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HARE_BOOTS = register("hare_boots", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HERDERS_HAT = register("herders_hat", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IMPRISONED_WING = register("imprisoned_wing", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> INVISIBLE_CAPE = register("invisible_cape", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGIC_FEATHER_CAPE = register("magic_feather_cape", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MASK_OF_THE_SEA = register("mask_of_the_sea", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MINERS_GLOVE = register("miners_glove", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RUBY_RING = register("ruby_ring", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RUBY_RUNES = register("ruby_runes", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SAND_RUNES = register("sand_runes", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SOLDIERS_HELMET = register("soldiers_helmet", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPARKLING_MASK = register("sparkling_mask", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPEED_BOOTS = register("speed_boots", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> THORNS_CAPE = register("thorns_cape", () -> new Item(new Item.Properties()));
    //boss_spawner
    public static final DeferredItem<Item> CRIMSON_EYES = register("crimson_eyes", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DESERT_HEART = register("desert_heart", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PAST_STATUE = register("past_statue", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> REBIRTH_STATUE = register("rebirth_statue", () -> new Item(new Item.Properties()));
    //deprecated
    public static final DeferredItem<Item> ADVENTURER_NOTE = register("adventurer_note", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ENCYCLOPEDIA = register("encyclopedia", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TASK_BOOK = register("task_book", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TROPHY_BUNDLE = register("trophy_bundle", () -> new Item(new Item.Properties()));
    //treasures
    public static final DeferredItem<Item> HOME_COMPASS = register("home_compass", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> KEY_TO_BABEL = register("key_to_babel", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> KEY_TO_LUMINOUS_LAND = register("key_to_luminous_land", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGIC_COMPASS = register("magic_compass", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RUBY_HEART = register("ruby_heart", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RUBY_SKULL = register("ruby_skull", () -> new Item(new Item.Properties()));
    //materials
    public static final DeferredItem<Item> ECHO_DUST = register("echo_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<FuelItem> MAGIC_FUEL = register("magic_fuel", () -> new FuelItem(300, new Item.Properties()));
    public static final DeferredItem<Item> WAYSTONE_CLOCK = register("waystone_clock", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<BundleItem> MONEY_BUNDLE = register("money_bundle", () -> new BundleItem(new Item.Properties().stacksTo(1)));

    //spawn eggs (entities/desert/*.json, is_spawnable)
    public static final DeferredItem<SpawnEggItem> DRIFT_SAND_SOLDIER_SPAWN_EGG = spawnEgg("drift_sand_soldier", HYEntities.DRIFT_SAND_SOLDIER);
    public static final DeferredItem<SpawnEggItem> DRIFT_SAND_BODYGUARD_SPAWN_EGG = spawnEgg("drift_sand_bodyguard", HYEntities.DRIFT_SAND_BODYGUARD);
    public static final DeferredItem<SpawnEggItem> DRIFT_SAND_SERGEANT_SPAWN_EGG = spawnEgg("drift_sand_sergeant", HYEntities.DRIFT_SAND_SERGEANT);
    public static final DeferredItem<SpawnEggItem> DRIFT_SAND_SHOOTER_SPAWN_EGG = spawnEgg("drift_sand_shooter", HYEntities.DRIFT_SAND_SHOOTER);
    public static final DeferredItem<SpawnEggItem> MUMMY_SPAWN_EGG = spawnEgg("mummy", HYEntities.MUMMY);
    public static final DeferredItem<SpawnEggItem> SCORPION_SPAWN_EGG = spawnEgg("scorpion", HYEntities.SCORPION);
    public static final DeferredItem<SpawnEggItem> SANDCAUST_CREEPER_SPAWN_EGG = spawnEgg("sandcaust_creeper", HYEntities.SANDCAUST_CREEPER);
    public static final DeferredItem<SpawnEggItem> SANDCAUST_SILVERFISH_SPAWN_EGG = spawnEgg("sandcaust_silverfish", HYEntities.SANDCAUST_SILVERFISH);
    public static final DeferredItem<SpawnEggItem> SANDCAUST_SKELETON_SPAWN_EGG = spawnEgg("sandcaust_skeleton", HYEntities.SANDCAUST_SKELETON);
    public static final DeferredItem<SpawnEggItem> SANDCAUST_SPIDER_SPAWN_EGG = spawnEgg("sandcaust_spider", HYEntities.SANDCAUST_SPIDER);
    public static final DeferredItem<SpawnEggItem> RABBIT_KILLER_SPAWN_EGG = spawnEgg("rabbit_killer", HYEntities.RABBIT_KILLER);

    private static DeferredItem<SpawnEggItem> spawnEgg(String id, DeferredHolder<EntityType<?>, ? extends EntityType<? extends Mob>> type) {
        return register(id + "_spawn_egg", () -> new SpawnEggItem(type.get(), 0xFFFFFF, 0xFFFFFF, new Item.Properties()));
    }

    private static <T extends Item> DeferredItem<T> register(String id, BiFunction<Tier, Item.Properties, T> factory, TagKey<Block> incorrectForDrops, int uses, float speed, float attackDamage, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        Tier tier = new SimpleTier(incorrectForDrops, uses, speed, attackDamage, enchantmentValue, repairIngredient);
        Item.Properties properties = new Item.Properties().attributes(DiggerItem.createAttributes(tier, 0.0F, -2.4F));
        return register(id, () -> factory.apply(tier, properties));
    }

    private static DeferredItem<ArmorItem> armor(String id, Holder<ArmorMaterial> material, ArmorItem.Type type, int durability) {
        return register(id, () -> new ArmorItem(material, type, new Item.Properties().durability(durability)));
    }

    public static <T extends Item> DeferredItem<T> register(String id, Supplier<T> item) {
        return REGISTRY.register(id, item);
    }
}
