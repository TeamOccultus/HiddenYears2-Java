package net.team_occultus.hiddenyears.register.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYOreBlock {
    public static final DeferredRegister<Block> REGISTER =DeferredRegister.create(Registries.BLOCK, HiddenYears.MODID);
    public static final DeferredRegister<Item> REGISTER2 =DeferredRegister.create(Registries.ITEM, HiddenYears.MODID);

    //default
    public static final DeferredHolder<Block,Block> AncientSuspiciousSand = REGISTER.register("ancient_suspicious_sand",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> AncientSuspiciousSandItem = REGISTER2.register("ancient_suspicious_sand",()->new BlockItem(AncientSuspiciousSand.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> AncientWarDebris = REGISTER.register("ancient_war_debris",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> AncientWarDebrisItem = REGISTER2.register("ancient_war_debris",()->new BlockItem(AncientWarDebris.get(),new Item.Properties()));
    //compact
    public static final DeferredHolder<Block,Block> CompactCoal = REGISTER.register("compact_coal_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CompactCoalItem = REGISTER2.register("compact_coal_ore",()->new BlockItem(CompactCoal.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> CompactCopper = REGISTER.register("compact_copper_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CompactCopperItem = REGISTER2.register("compact_copper_ore",()->new BlockItem(CompactCopper.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> CompactDiamond = REGISTER.register("compact_diamond_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CompactDiamondItem = REGISTER2.register("compact_diamond_ore",()->new BlockItem(CompactDiamond.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> CompactEmerald = REGISTER.register("compact_emerald_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CompactEmeraldItem = REGISTER2.register("compact_emerald_ore",()->new BlockItem(CompactEmerald.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> CompactGold = REGISTER.register("compact_gold_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CompactGoldItem = REGISTER2.register("compact_gold_ore",()->new BlockItem(CompactGold.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> CompactIron = REGISTER.register("compact_iron_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CompactIronItem = REGISTER2.register("compact_iron_ore",()->new BlockItem(CompactIron.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> CompactLapis = REGISTER.register("compact_lapis_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CompactLapisItem = REGISTER2.register("compact_lapis_ore",()->new BlockItem(CompactLapis.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> CompactRedstone = REGISTER.register("compact_redstone_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CompactRedstoneItem = REGISTER2.register("compact_redstone_ore",()->new BlockItem(CompactRedstone.get(),new Item.Properties()));
    //extracts
    public static final DeferredHolder<Block,Block> DeepslateExtractsOre = REGISTER.register("deepslate_extracts_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DeepslateExtractsOreItem = REGISTER2.register("deepslate_extracts_ore",()->new BlockItem(DeepslateExtractsOre.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> ExtractsOre = REGISTER.register("extracts_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> ExtractsOreItem = REGISTER2.register("extracts_ore",()->new BlockItem(ExtractsOre.get(),new Item.Properties()));
    //loose
    public static final DeferredHolder<Block,Block> LooseCoal = REGISTER.register("loose_coal_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LooseCoalItem = REGISTER2.register("loose_coal_ore",()->new BlockItem(LooseCoal.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LooseCopper = REGISTER.register("loose_copper_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LooseCopperItem = REGISTER2.register("loose_copper_ore",()->new BlockItem(LooseCopper.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LooseDiamond = REGISTER.register("loose_diamond_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LooseDiamondItem = REGISTER2.register("loose_diamond_ore",()->new BlockItem(LooseDiamond.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LooseEmerald = REGISTER.register("loose_emerald_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LooseEmeraldItem = REGISTER2.register("loose_emerald_ore",()->new BlockItem(LooseEmerald.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LooseGold = REGISTER.register("loose_gold_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LooseGoldItem = REGISTER2.register("loose_gold_ore",()->new BlockItem(LooseGold.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LooseIron = REGISTER.register("loose_iron_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LooseIronItem = REGISTER2.register("loose_iron_ore",()->new BlockItem(LooseIron.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LooseLapis = REGISTER.register("loose_lapis_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LooseLapisItem = REGISTER2.register("loose_lapis_ore",()->new BlockItem(LooseLapis.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LooseRedstone = REGISTER.register("loose_redstone_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LooseRedstoneItem = REGISTER2.register("loose_redstone_ore",()->new BlockItem(LooseRedstone.get(),new Item.Properties()));
    //ruby
    public static final DeferredHolder<Block,Block> DeepslateRuby = REGISTER.register("deepslate_ruby_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DeepslateRubyItem = REGISTER2.register("deepslate_ruby_ore",()->new BlockItem(DeepslateRuby.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> Ruby = REGISTER.register("ruby_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> RubyItem = REGISTER2.register("ruby_ore",()->new BlockItem(Ruby.get(),new Item.Properties()));
    //sandstone
    public static final DeferredHolder<Block,Block> Coal = REGISTER.register("sandstone_coal_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CoalItem = REGISTER2.register("sandstone_coal_ore",()->new BlockItem(Coal.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> Copper = REGISTER.register("sandstone_copper_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CopperItem = REGISTER2.register("sandstone_copper_ore",()->new BlockItem(Copper.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> Iron = REGISTER.register("sandstone_iron_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> IronItem = REGISTER2.register("sandstone_iron_ore",()->new BlockItem(Iron.get(),new Item.Properties()));
    //silver
    public static final DeferredHolder<Block,Block> DeepslateSilverOre = REGISTER.register("deepslate_silver_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DeepslateSilverOreItem = REGISTER2.register("deepslate_silver_ore",()->new BlockItem(DeepslateSilverOre.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> SilverOre = REGISTER.register("silver_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> SilverOreItem = REGISTER2.register("silver_ore",()->new BlockItem(SilverOre.get(),new Item.Properties()));
    //steel
    public static final DeferredHolder<Block,Block> DeepslateSteelOre = REGISTER.register("deepslate_steel_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DeepslateSteelOreItem = REGISTER2.register("deepslate_steel_ore",()->new BlockItem(DeepslateSteelOre.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> SteelOre = REGISTER.register("steel_ore",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> SteelOreItem = REGISTER2.register("steel_ore",()->new BlockItem(SteelOre.get(),new Item.Properties()));



    public static void register(IEventBus bus){
        REGISTER.register(bus);
        REGISTER2.register(bus);
    }
}