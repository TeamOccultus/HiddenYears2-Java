package net.team_occultus.hiddenyears.register.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYMaterialItems {
    public static final DeferredRegister<Item> REGISTER = DeferredRegister.create(Registries.ITEM, HiddenYears.MODID);
    //default
    public static final DeferredHolder<Item,Item> CoalDust = REGISTER.register("coal_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> CoalNugget = REGISTER.register("coal_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> CopperDust = REGISTER.register("copper_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> CopperNugget = REGISTER.register("copper_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> DiamondDust = REGISTER.register("diamond_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> DiamondNugget = REGISTER.register("diamond_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> EmeraldDust = REGISTER.register("emerald_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> EmeraldNugget = REGISTER.register("emerald_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> GoldDust = REGISTER.register("gold_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> GoldSand = REGISTER.register("gold_sand",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> IronDust = REGISTER.register("iron_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> LapisDust = REGISTER.register("lapis_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> LapisNugget = REGISTER.register("lapis_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> MagicDust = REGISTER.register("magic_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> MagicFire = REGISTER.register("magic_fire",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> MagicOrigin = REGISTER.register("magic_origin",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> NetheriteDust = REGISTER.register("netherite_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> NetheriteNugget = REGISTER.register("netherite_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> QuartzDust = REGISTER.register("quartz_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> QuartzNugget = REGISTER.register("quartz_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RedstoneNugget = REGISTER.register("redstone_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> StoneNugget = REGISTER.register("stone_nugget",()->new Item(new Item.Properties()));
    //crystal
    public static final DeferredHolder<Item,Item> CrystalDust = REGISTER.register("crystal_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> CrystalIngot = REGISTER.register("crystal_ingot",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> CrystalNugget = REGISTER.register("crystal_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> EnchantedAmethystShard = REGISTER.register("enchanted_amethyst_shard",()->new Item(new Item.Properties()));
    //embryos
    public static final DeferredHolder<Item,Item> EndStoneEmbryo = REGISTER.register("end_stone_embryo",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> NetherrackEmbryo = REGISTER.register("netherrack_embryo",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> StoneEmbryo = REGISTER.register("stone_embryo",()->new Item(new Item.Properties()));
    //frigid_steel
    public static final DeferredHolder<Item,Item> FrigidSteelDust = REGISTER.register("frigid_steel_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> FrigidSteelIngot = REGISTER.register("frigid_steel_ingot",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> FrigidSteelNugget = REGISTER.register("frigid_steel_nugget",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RawSteel = REGISTER.register("raw_steel",()->new Item(new Item.Properties()));
    //originite
    public static final DeferredHolder<Item,Item> OriginiteDust = REGISTER.register("originite_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> OriginiteIngot = REGISTER.register("originite_ingot",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> OriginiteNugget = REGISTER.register("originite_nugget",()->new Item(new Item.Properties()));
    //refined_rock
    public static final DeferredHolder<Item,Item> RefinedRockDust = REGISTER.register("refined_rock_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RefinedRockIngot = REGISTER.register("refined_rock_ingot",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RefinedRockNugget = REGISTER.register("refined_rock_nugget",()->new Item(new Item.Properties()));
    //sand_herb
    public static final DeferredHolder<Item,Item> RabbitPaw = REGISTER.register("rabbit_paw",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SandBone = REGISTER.register("sand_bone",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SandSpiderEye = REGISTER.register("sandcaust_spider_eye",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> ScorpionPincers = REGISTER.register("scorpion_pincers",()->new Item(new Item.Properties()));
    //silver
    public static final DeferredHolder<Item,Item> RawSilver = REGISTER.register("raw_silver",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SilverDust = REGISTER.register("silver_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SilverIngot = REGISTER.register("silver_ingot",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SilverNugget = REGISTER.register("silver_nugget",()->new Item(new Item.Properties()));
    //sparkling_copper
    public static final DeferredHolder<Item,Item> SparklingCopperDust = REGISTER.register("sparkling_copper_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SparklingCopperIngot = REGISTER.register("sparkling_copper_ingot",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SparklingCopperNugget = REGISTER.register("sparkling_copper_nugget",()->new Item(new Item.Properties()));
    //sparkling_gold
    public static final DeferredHolder<Item,Item> SparklingGoldDust = REGISTER.register("sparkling_gold_dust",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SparklingGoldIngot = REGISTER.register("sparkling_gold_ingot",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SparklingGoldNugget = REGISTER.register("sparkling_gold_nugget",()->new Item(new Item.Properties()));
}
