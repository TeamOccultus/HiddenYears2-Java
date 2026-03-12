package net.team_occultus.hiddenyears.register.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYOreBlock {
    public static final DeferredRegister<Block> REGISTER =DeferredRegister.create(ForgeRegistries.BLOCKS, HiddenYears.MODID);
    public static final DeferredRegister<Item> REGISTER2 =DeferredRegister.create(ForgeRegistries.ITEMS, HiddenYears.MODID);

    //default
    public static final RegistryObject<Block> AncientSuspiciousSand = REGISTER.register("ancient_suspicious_sand",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> AncientSuspiciousSandItem = REGISTER2.register("ancient_suspicious_sand",()->new BlockItem(AncientSuspiciousSand.get(),new Item.Properties()));
    public static final RegistryObject<Block> AncientWarDebris = REGISTER.register("ancient_war_debris",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> AncientWarDebrisItem = REGISTER2.register("ancient_war_debris",()->new BlockItem(AncientWarDebris.get(),new Item.Properties()));
    //compact
    public static final RegistryObject<Block> CompactCoal = REGISTER.register("compact_coal_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CompactCoalItem = REGISTER2.register("compact_coal_ore",()->new BlockItem(CompactCoal.get(),new Item.Properties()));
    public static final RegistryObject<Block> CompactCopper = REGISTER.register("compact_copper_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CompactCopperItem = REGISTER2.register("compact_copper_ore",()->new BlockItem(CompactCopper.get(),new Item.Properties()));
    public static final RegistryObject<Block> CompactDiamond = REGISTER.register("compact_diamond_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CompactDiamondItem = REGISTER2.register("compact_diamond_ore",()->new BlockItem(CompactDiamond.get(),new Item.Properties()));
    public static final RegistryObject<Block> CompactEmerald = REGISTER.register("compact_emerald_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CompactEmeraldItem = REGISTER2.register("compact_emerald_ore",()->new BlockItem(CompactEmerald.get(),new Item.Properties()));
    public static final RegistryObject<Block> CompactGold = REGISTER.register("compact_gold_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CompactGoldItem = REGISTER2.register("compact_gold_ore",()->new BlockItem(CompactGold.get(),new Item.Properties()));
    public static final RegistryObject<Block> CompactIron = REGISTER.register("compact_iron_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CompactIronItem = REGISTER2.register("compact_iron_ore",()->new BlockItem(CompactIron.get(),new Item.Properties()));
    public static final RegistryObject<Block> CompactLapis = REGISTER.register("compact_lapis_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CompactLapisItem = REGISTER2.register("compact_lapis_ore",()->new BlockItem(CompactLapis.get(),new Item.Properties()));
    public static final RegistryObject<Block> CompactRedstone = REGISTER.register("compact_redstone_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CompactRedstoneItem = REGISTER2.register("compact_redstone_ore",()->new BlockItem(CompactRedstone.get(),new Item.Properties()));
    //extracts
    public static final RegistryObject<Block> DeepslateExtractsOre = REGISTER.register("deepslate_extracts_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> DeepslateExtractsOreItem = REGISTER2.register("deepslate_extracts_ore",()->new BlockItem(DeepslateExtractsOre.get(),new Item.Properties()));
    public static final RegistryObject<Block> ExtractsOre = REGISTER.register("extracts_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> ExtractsOreItem = REGISTER2.register("extracts_ore",()->new BlockItem(ExtractsOre.get(),new Item.Properties()));
    //loose
    public static final RegistryObject<Block> LooseCoal = REGISTER.register("loose_coal_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> LooseCoalItem = REGISTER2.register("loose_coal_ore",()->new BlockItem(LooseCoal.get(),new Item.Properties()));
    public static final RegistryObject<Block> LooseCopper = REGISTER.register("loose_copper_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> LooseCopperItem = REGISTER2.register("loose_copper_ore",()->new BlockItem(LooseCopper.get(),new Item.Properties()));
    public static final RegistryObject<Block> LooseDiamond = REGISTER.register("loose_diamond_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> LooseDiamondItem = REGISTER2.register("loose_diamond_ore",()->new BlockItem(LooseDiamond.get(),new Item.Properties()));
    public static final RegistryObject<Block> LooseEmerald = REGISTER.register("loose_emerald_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> LooseEmeraldItem = REGISTER2.register("loose_emerald_ore",()->new BlockItem(LooseEmerald.get(),new Item.Properties()));
    public static final RegistryObject<Block> LooseGold = REGISTER.register("loose_gold_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> LooseGoldItem = REGISTER2.register("loose_gold_ore",()->new BlockItem(LooseGold.get(),new Item.Properties()));
    public static final RegistryObject<Block> LooseIron = REGISTER.register("loose_iron_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> LooseIronItem = REGISTER2.register("loose_iron_ore",()->new BlockItem(LooseIron.get(),new Item.Properties()));
    public static final RegistryObject<Block> LooseLapis = REGISTER.register("loose_lapis_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> LooseLapisItem = REGISTER2.register("loose_lapis_ore",()->new BlockItem(LooseLapis.get(),new Item.Properties()));
    public static final RegistryObject<Block> LooseRedstone = REGISTER.register("loose_redstone_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> LooseRedstoneItem = REGISTER2.register("loose_redstone_ore",()->new BlockItem(LooseRedstone.get(),new Item.Properties()));
    //ruby
    public static final RegistryObject<Block> DeepslateRuby = REGISTER.register("deepslate_ruby_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> DeepslateRubyItem = REGISTER2.register("deepslate_ruby_ore",()->new BlockItem(DeepslateRuby.get(),new Item.Properties()));
    public static final RegistryObject<Block> Ruby = REGISTER.register("ruby_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> RubyItem = REGISTER2.register("ruby_ore",()->new BlockItem(Ruby.get(),new Item.Properties()));
    //sandstone
    public static final RegistryObject<Block> Coal = REGISTER.register("sandstone_coal_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CoalItem = REGISTER2.register("sandstone_coal_ore",()->new BlockItem(Coal.get(),new Item.Properties()));
    public static final RegistryObject<Block> Copper = REGISTER.register("sandstone_copper_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> CopperItem = REGISTER2.register("sandstone_copper_ore",()->new BlockItem(Copper.get(),new Item.Properties()));
    public static final RegistryObject<Block> Iron = REGISTER.register("sandstone_iron_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> IronItem = REGISTER2.register("sandstone_iron_ore",()->new BlockItem(Iron.get(),new Item.Properties()));
    //silver
    public static final RegistryObject<Block> DeepslateSilverOre = REGISTER.register("deepslate_silver_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> DeepslateSilverOreItem = REGISTER2.register("deepslate_silver_ore",()->new BlockItem(DeepslateSilverOre.get(),new Item.Properties()));
    public static final RegistryObject<Block> SilverOre = REGISTER.register("silver_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> SilverOreItem = REGISTER2.register("silver_ore",()->new BlockItem(SilverOre.get(),new Item.Properties()));
    //steel
    public static final RegistryObject<Block> DeepslateSteelOre = REGISTER.register("deepslate_steel_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> DeepslateSteelOreItem = REGISTER2.register("deepslate_steel_ore",()->new BlockItem(DeepslateSteelOre.get(),new Item.Properties()));
    public static final RegistryObject<Block> SteelOre = REGISTER.register("steel_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> SteelOreItem = REGISTER2.register("steel_ore",()->new BlockItem(SteelOre.get(),new Item.Properties()));



    public static void register(IEventBus bus){
        REGISTER.register(bus);
        REGISTER2.register(bus);
    }
}