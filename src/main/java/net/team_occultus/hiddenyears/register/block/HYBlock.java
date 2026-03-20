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
import net.team_occultus.hiddenyears.block.*;

public class HYBlock {
    public static final DeferredRegister<Block> REGISTER =DeferredRegister.create(Registries.BLOCK, HiddenYears.MODID);
    public static final DeferredRegister<Item> REGISTER2 =DeferredRegister.create(Registries.ITEM, HiddenYears.MODID);

    //default
    public static final DeferredHolder<Block,Block> AlchemyTable = REGISTER.register("alchemy_table",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> AlchemyTableItem = REGISTER2.register("alchemy_table",()->new BlockItem(AlchemyTable.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> RubyStoneBricks = REGISTER.register("ruby_stone_bricks",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> RubyStoneBricksItem = REGISTER2.register("ruby_stone_bricks",()->new BlockItem(RubyStoneBricks.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> StoneOfFear = REGISTER.register("stone_of_fear",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> StoneOfFearItem = REGISTER2.register("stone_of_fear",()->new BlockItem(StoneOfFear.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> Waystone = REGISTER.register("waystone",()->new WaystoneBlock(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> WaystoneItem = REGISTER2.register("waystone",()->new BlockItem(Waystone.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> Crusher = REGISTER.register("crusher",CrusherBlock::new);
    public static final DeferredHolder<Item,BlockItem> CrusherItem = REGISTER2.register("crusher",()->new BlockItem(Crusher.get(),new Item.Properties()));
    //ancient_trial_stone
    public static final DeferredHolder<Block,Block> AncientTrialStone = REGISTER.register("ancient_trial_stone",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> AncientTrialStoneItem = REGISTER2.register("ancient_trial_stone",()->new BlockItem(AncientTrialStone.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> AncientTrialStoneActive = REGISTER.register("ancient_trial_stone_active",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> AncientTrialStoneActiveItem = REGISTER2.register("ancient_trial_stone_active",()->new BlockItem(AncientTrialStoneActive.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> AncientTrialStoneDone = REGISTER.register("ancient_trial_stone_done",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> AncientTrialStoneDoneItem = REGISTER2.register("ancient_trial_stone_done",()->new BlockItem(AncientTrialStoneDone.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> BowyersBench = REGISTER.register("bowyers_bench",()->new BowyersBenchBlock(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> BowyersBenchItem = REGISTER2.register("bowyers_bench",()->new BlockItem(BowyersBench.get(),new Item.Properties()));
    //buried_treasures
    public static final DeferredHolder<Block,Block> DriftSandCabinet = REGISTER.register("drift_sand_cabinet",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DriftSandCabinetItem = REGISTER2.register("drift_sand_cabinet",()->new BlockItem(DriftSandCabinet.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> EmptyDriftSandCabinet = REGISTER.register("empty_drift_sand_cabinet",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> EmptyDriftSandCabinetItem = REGISTER2.register("empty_drift_sand_cabinet",()->new BlockItem(EmptyDriftSandCabinet.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> EmptyLightningTreasure = REGISTER.register("empty_lightning_treasure",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> EmptyLightningTreasureItem = REGISTER2.register("empty_lightning_treasure",()->new BlockItem(EmptyLightningTreasure.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LightningTreasure = REGISTER.register("lightning_treasure",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LightningTreasureItem = REGISTER2.register("lightning_treasure",()->new BlockItem(LightningTreasure.get(),new Item.Properties()));
    //construction
    public static final DeferredHolder<Block,Block> DesertCasketA = REGISTER.register("desert_casket_a",()->new DesertCasketABlock(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DesertCasketAItem = REGISTER2.register("desert_casket_a",()->new BlockItem(DesertCasketA.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> DesertCasketB = REGISTER.register("desert_casket_b",()->new DesertCasketBBlock(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DesertCasketBItem = REGISTER2.register("desert_casket_b",()->new BlockItem(DesertCasketB.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> DesertCasketB2 = REGISTER.register("desert_casket_b2",()->new DesertCasketB2Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DesertCasketB2Item = REGISTER2.register("desert_casket_b2",()->new BlockItem(DesertCasketB2.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> DesertCasketC = REGISTER.register("desert_casket_c",()->new DesertCasketCBlock(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DesertCasketCItem = REGISTER2.register("desert_casket_c",()->new BlockItem(DesertCasketC.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> RubyBricks = REGISTER.register("ruby_bricks",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> RubyBricksItem = REGISTER2.register("ruby_bricks",()->new BlockItem(RubyBricks.get(),new Item.Properties()));
    //frames
    public static final DeferredHolder<Block,Block> ActivedLightningGrave = REGISTER.register("actived_lightning_grave",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> ActivedLightningGraveItem = REGISTER2.register("actived_lightning_grave",()->new BlockItem(ActivedLightningGrave.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> ActivedRebirthFrame = REGISTER.register("actived_rebirth_frame",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> ActivedRebirthFrameItem = REGISTER2.register("actived_rebirth_frame",()->new BlockItem(ActivedRebirthFrame.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> ActivedRubyAltar = REGISTER.register("actived_ruby_altar",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> ActivedRubyAltarItem = REGISTER2.register("actived_ruby_altar",()->new BlockItem(ActivedRubyAltar.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> ActivedSandGrave = REGISTER.register("actived_sand_grave",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> ActivedSandGraveItem = REGISTER2.register("actived_sand_grave",()->new BlockItem(ActivedSandGrave.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> LightningGrave = REGISTER.register("lightning_grave",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> LightningGraveItem = REGISTER2.register("lightning_grave",()->new BlockItem(LightningGrave.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> RebirthFrame = REGISTER.register("rebirth_frame",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> RebirthFrameItem = REGISTER2.register("rebirth_frame",()->new BlockItem(RebirthFrame.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> RubyAltar = REGISTER.register("ruby_altar",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> RubyAltarItem = REGISTER2.register("ruby_altar",()->new BlockItem(RubyAltar.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> SandGrave = REGISTER.register("sand_grave",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> SandGraveItem = REGISTER2.register("sand_grave",()->new BlockItem(SandGrave.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> MagicBrewingStand = REGISTER.register("magic_brewing_stand",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> MagicBrewingStandItem = REGISTER2.register("magic_brewing_stand",()->new BlockItem(MagicBrewingStand.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> MagicSmithingTable = REGISTER.register("magic_smithing_table",()->new MagicSmithingTableBlock(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> MagicSmithingTableItem = REGISTER2.register("magic_smithing_table",()->new BlockItem(MagicSmithingTable.get(),new Item.Properties()));
    //metal_blocks
    public static final DeferredHolder<Block,Block> CrystalBlock = REGISTER.register("crystal_block",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> CrystalBlockItem = REGISTER2.register("crystal_block",()->new BlockItem(CrystalBlock.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> FrigidSteelBlock = REGISTER.register("frigid_steel_block",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> FrigidSteelBlockItem = REGISTER2.register("frigid_steel_block",()->new BlockItem(FrigidSteelBlock.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> OriginiteBlock = REGISTER.register("originite_block",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> OriginiteBlockItem = REGISTER2.register("originite_block",()->new BlockItem(OriginiteBlock.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> RefinedRock = REGISTER.register("refined_rock",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> RefinedRockItem = REGISTER2.register("refined_rock",()->new BlockItem(RefinedRock.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> RubyBlock = REGISTER.register("ruby_block",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> RubyBlockItem = REGISTER2.register("ruby_block",()->new BlockItem(RubyBlock.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> SilverBlock = REGISTER.register("silver_block",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> SilverBlockItem = REGISTER2.register("silver_block",()->new BlockItem(SilverBlock.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> SparklingCopperBlock = REGISTER.register("sparkling_copper_block",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> SparklingCopperBlockItem = REGISTER2.register("sparkling_copper_block",()->new BlockItem(SparklingCopperBlock.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> SparklingGoldBlock = REGISTER.register("sparkling_gold_block",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> SparklingGoldBlockItem = REGISTER2.register("sparkling_gold_block",()->new BlockItem(SparklingGoldBlock.get(),new Item.Properties()));
    //plants
    public static final DeferredHolder<Block,Block> DarkishRedFlower = REGISTER.register("darkish_red_flower",()->new Block(BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item,BlockItem> DarkishRedFlowerItem = REGISTER2.register("darkish_red_flower",()->new BlockItem(DarkishRedFlower.get(),new Item.Properties()));
    public static final DeferredHolder<Block,Block> Cabinet = REGISTER.register("cabinet.geo",()->new CabinetBlock(BlockBehaviour.Properties.of()));



    public static void register(IEventBus bus){
        REGISTER.register(bus);
        REGISTER2.register(bus);
        HYOreBlock.register(bus);
    }
}
