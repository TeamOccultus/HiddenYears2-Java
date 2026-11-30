package net.team_occultus.hiddenyears.register.item;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.event.HYFirstPlayerLoginEvent;
import net.team_occultus.hiddenyears.item.treasures.CoinItem;
import net.team_occultus.hiddenyears.item.treasures.DecisionGemVItem;
import net.team_occultus.hiddenyears.item.treasures.OblivionGemItem;
import net.team_occultus.hiddenyears.item.treasures.RecordItem;
import net.team_occultus.hiddenyears.item.treasures.TravelGemItem;
import net.team_occultus.hiddenyears.job_system.HYJobType;

public class HYTreasureItems {
    public static final DeferredRegister<Item> REGISTER= DeferredRegister.createItems(HiddenYears.MODID);
    //default
    public static final DeferredHolder<Item,Item> AaruDreamItem = REGISTER.register("aaru_dream",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> AncientScrapItem = REGISTER.register("ancient_scrap",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> BleakTotemItem = REGISTER.register("bleak_totem",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> BlessingOfIsisItem = REGISTER.register("blessing_of_isis",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> DriftSandKeyItem = REGISTER.register("drift_sand_key",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> ErosionTotemItem = REGISTER.register("erosion_totem",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> LightningKeyItem = REGISTER.register("lightning_key",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SoulOfFearItem = REGISTER.register("soul_of_fear",()->new Item(new Item.Properties()));
    //babels
    public static final DeferredHolder<Item,Item> BabelTowerWreckageSandItem = REGISTER.register("babel_tower_wreckage_sand",()->new Item(new Item.Properties()));
    //coins
    public static final DeferredHolder<Item,Item> CopperCoinItem = REGISTER.register("copper_coin",()->new CoinItem(10));
    public static final DeferredHolder<Item,Item> DiamondCoinItem = REGISTER.register("diamond_coin",()->new CoinItem(500));
    public static final DeferredHolder<Item,Item> EchoCoinItem = REGISTER.register("echo_coin",()->new CoinItem(1000));
    public static final DeferredHolder<Item,Item> GoldCoinItem = REGISTER.register("gold_coin",()->new CoinItem(100));
    //stack_of
    public static final DeferredHolder<Item, Item> StackOfCopperCoinItem = REGISTER.register("stack_of_copper_coin",()->new CoinItem(90));
    public static final DeferredHolder<Item,Item> StackOfDiamondCoinItem = REGISTER.register("stack_of_diamond_coin",()->new CoinItem(4500));
    public static final DeferredHolder<Item,Item> StackOfEchoCoinItem = REGISTER.register("stack_of_echo_coin",()->new CoinItem(9000));
    public static final DeferredHolder<Item,Item> StackOfGoldCoinItem = REGISTER.register("stack_of_gold_coin",()->new CoinItem(900));
    //gems
    public static final DeferredHolder<Item,Item> AncientExtractsItem = REGISTER.register("ancient_extracts",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> HomeGemItem = REGISTER.register("home_gem",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> ReturnGemItem = REGISTER.register("return_gem",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RubyItem = REGISTER.register("ruby",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> SparklingStoneItem = REGISTER.register("sparkling_stone",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> OblivionGemItem = REGISTER.register("oblivion_gem",()->new OblivionGemItem(new Item.Properties()));
    public static final DeferredHolder<Item,Item> TravelGemItem = REGISTER.register("travel_gem",()->new TravelGemItem(new Item.Properties()));
    public static final DeferredHolder<Item,Item> DecisionGemItem = REGISTER.register("decision_gem",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> ArcherGemItem = REGISTER.register("archer_gem",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> PastorGemItem = REGISTER.register("pastor_gem",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> WizardGemItem = REGISTER.register("wizard_gem",()->new Item(new Item.Properties()));
    public static final DeferredHolder<Item,Item> WarriorGemItem = REGISTER.register("warrior_gem",()->new Item(new Item.Properties()));
    //records
    public static final DeferredHolder<Item,Item> RecordPharaohsItem = REGISTER.register("record_pharaohs",()->new RecordItem(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RecordPlainsItem = REGISTER.register("record_plains",()->new RecordItem(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RecordRubyItem = REGISTER.register("record_ruby",()->new RecordItem(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RecordSandBreathItem = REGISTER.register("record_sand_breath",()->new RecordItem(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RecordGloomOfTheWoodsItem = REGISTER.register("record_gloom_of_the_woods",()->new RecordItem(new Item.Properties()));
    public static final DeferredHolder<Item,Item> RecordSilentSnowItem = REGISTER.register("record_silent_snow",()->new RecordItem(new Item.Properties()));
    //start
    public static final DeferredHolder<Item,Item> OccultusWatchItem = REGISTER.register("occultus_watch",()->new Item(new Item.Properties()));
    @SubscribeEvent
    public static void playerFirstLogin(HYFirstPlayerLoginEvent event){
        Player player= event.getEntity();
        player.addItem(new ItemStack(TravelGemItem.get()));
    }
}
