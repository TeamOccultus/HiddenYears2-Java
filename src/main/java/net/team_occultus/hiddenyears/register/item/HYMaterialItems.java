package net.team_occultus.hiddenyears.register.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYMaterialItems {
    public static final DeferredRegister<Item>  REGISTER = DeferredRegister.create(ForgeRegistries.ITEMS, HiddenYears.MODID);
    //default
    public static final RegistryObject<Item> CoalDust = REGISTER.register("coal_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> CoalNugget = REGISTER.register("coal_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> CopperDust = REGISTER.register("copper_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> CopperNugget = REGISTER.register("copper_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> DiamondDust = REGISTER.register("diamond_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> DiamondNugget = REGISTER.register("diamond_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> EmeraldDust = REGISTER.register("emerald_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> EmeraldNugget = REGISTER.register("emerald_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> GoldDust = REGISTER.register("gold_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> GoldSand = REGISTER.register("gold_sand",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> IronDust = REGISTER.register("iron_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> LapisDust = REGISTER.register("lapis_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> LapisNugget = REGISTER.register("lapis_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> MagicDust = REGISTER.register("magic_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> MagicOrigin = REGISTER.register("magic_origin",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> NetheriteDust = REGISTER.register("netherite_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> NetheriteNugget = REGISTER.register("netherite_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> QuartzDust = REGISTER.register("quartz_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> QuartzNugget = REGISTER.register("quartz_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> RedstoneNugget = REGISTER.register("redstone_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> StoneNugget = REGISTER.register("stone_nugget",()->new Item(new Item.Properties()));
    //crystal
    public static final RegistryObject<Item> CrystalDust = REGISTER.register("crystal_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> CrystalIngot = REGISTER.register("crystal_ingot",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> CrystalNugget = REGISTER.register("crystal_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> EnchantedAmethystShard = REGISTER.register("enchanted_amethyst_shard",()->new Item(new Item.Properties()));
    //embryos
    public static final RegistryObject<Item> EndStoneEmbryo = REGISTER.register("end_stone_embryo",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> NetherrackEmbryo = REGISTER.register("netherrack_embryo",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> StoneEmbryo = REGISTER.register("stone_embryo",()->new Item(new Item.Properties()));
    //frigid_steel
    public static final RegistryObject<Item> FrigidSteelDust = REGISTER.register("frigid_steel_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> FrigidSteelIngot = REGISTER.register("frigid_steel_ingot",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> FrigidSteelNugget = REGISTER.register("frigid_steel_nugget",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> RawSteel = REGISTER.register("raw_steel",()->new Item(new Item.Properties()));
    //originite
    public static final RegistryObject<Item> OriginiteDust = REGISTER.register("originite_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> OriginiteIngot = REGISTER.register("originite_ingot",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> OriginiteNugget = REGISTER.register("originite_nugget",()->new Item(new Item.Properties()));
    //refined_rock
    public static final RegistryObject<Item> RefinedRockDust = REGISTER.register("refined_rock_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> RefinedRockIngot = REGISTER.register("refined_rock_ingot",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> RefinedRockNugget = REGISTER.register("refined_rock_nugget",()->new Item(new Item.Properties()));
    //sand_herb
    public static final RegistryObject<Item> RabbitPaw = REGISTER.register("rabbit_paw",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SandBone = REGISTER.register("sand_bone",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SandSpiderEye = REGISTER.register("sand_spider_eye",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> ScorpionPincers = REGISTER.register("scorpion_pincers",()->new Item(new Item.Properties()));
    //silver
    public static final RegistryObject<Item> RawSilver = REGISTER.register("raw_silver",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SilverDust = REGISTER.register("silver_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SilverIngot = REGISTER.register("silver_ingot",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SilverNugget = REGISTER.register("silver_nugget",()->new Item(new Item.Properties()));
    //sparkling_copper
    public static final RegistryObject<Item> SparklingCopperDust = REGISTER.register("sparkling_copper_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SparklingCopperIngot = REGISTER.register("sparkling_copper_ingot",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SparklingCopperNugget = REGISTER.register("sparkling_copper_nugget",()->new Item(new Item.Properties()));
    //sparkling_gold
    public static final RegistryObject<Item> SparklingGoldDust = REGISTER.register("sparkling_gold_dust",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SparklingGoldIngot = REGISTER.register("sparkling_gold_ingot",()->new Item(new Item.Properties()));
    public static final RegistryObject<Item> SparklingGoldNugget = REGISTER.register("sparkling_gold_nugget",()->new Item(new Item.Properties()));
}
