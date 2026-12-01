package net.team_occultus.hiddenyears.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.item.block.CrusherBlock;
import net.team_occultus.hiddenyears.item.block.DriftSandCabinetBlock;
import net.team_occultus.hiddenyears.item.block.MagicBrewingStandBlock;

import java.util.function.Supplier;

@SuppressWarnings("unused")
public final class HYBlocks {
    public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(HiddenYears.MOD_ID);
    // Ores
    //default
    public static final DeferredBlock<Block> ANCIENT_SUSPICIOUS_SAND = register("ancient_suspicious_sand", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> ANCIENT_WAR_DEBRIS = register("ancient_war_debris", () -> new Block(BlockBehaviour.Properties.of()));
    //compact
    public static final DeferredBlock<Block> COMPACT_COAL_ORE = register("compact_coal_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> COMPACT_COPPER_ORE = register("compact_copper_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> COMPACT_DIAMOND_ORE = register("compact_diamond_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> COMPACT_EMERALD_ORE = register("compact_emerald_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> COMPACT_GOLD_ORE = register("compact_gold_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> COMPACT_IRON_ORE = register("compact_iron_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> COMPACT_LAPIS_ORE = register("compact_lapis_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> COMPACT_REDSTONE_ORE = register("compact_redstone_ore", () -> new Block(BlockBehaviour.Properties.of()));
    //extracts
    public static final DeferredBlock<Block> DEEPSLATE_EXTRACTS_ORE = register("deepslate_extracts_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> EXTRACTS_ORE = register("extracts_ore", () -> new Block(BlockBehaviour.Properties.of()));
    //loose
    public static final DeferredBlock<Block> LOOSE_COAL_ORE = register("loose_coal_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LOOSE_COPPER_ORE = register("loose_copper_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LOOSE_DIAMOND_ORE = register("loose_diamond_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LOOSE_EMERALD_ORE = register("loose_emerald_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LOOSE_GOLD_ORE = register("loose_gold_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LOOSE_IRON_ORE = register("loose_iron_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LOOSE_LAPIS_ORE = register("loose_lapis_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LOOSE_REDSTONE_ORE = register("loose_redstone_ore", () -> new Block(BlockBehaviour.Properties.of()));
    //ruby
    public static final DeferredBlock<Block> DEEPSLATE_RUBY_ORE = register("deepslate_ruby_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> RUBY_ORE = register("ruby_ore", () -> new Block(BlockBehaviour.Properties.of()));
    //sandstone
    public static final DeferredBlock<Block> SANDSTONE_COAL_ORE = register("sandstone_coal_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> SANDSTONE_COPPER_ORE = register("sandstone_copper_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> SANDSTONE_IRON_ORE = register("sandstone_iron_ore", () -> new Block(BlockBehaviour.Properties.of()));
    //silver
    public static final DeferredBlock<Block> DEEPSLATE_SILVER_ORE = register("deepslate_silver_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> SILVER_ORE = register("silver_ore", () -> new Block(BlockBehaviour.Properties.of()));
    //steel
    public static final DeferredBlock<Block> DEEPSLATE_STEEL_ORE = register("deepslate_steel_ore", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> STEEL_ORE = register("steel_ore", () -> new Block(BlockBehaviour.Properties.of()));
    // Misc
    //default
    public static final DeferredBlock<Block> ALCHEMY_TABLE = register("alchemy_table", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> RUBY_STONE_BRICKS = register("ruby_stone_bricks", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> STONE_OF_FEAR = register("stone_of_fear", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> WAYSTONE = register("waystone", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> CRUSHER = register("crusher", () -> new CrusherBlock(BlockBehaviour.Properties.of()));
    //ancient_trial_stone
    public static final DeferredBlock<Block> ANCIENT_TRIAL_STONE = register("ancient_trial_stone", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> ANCIENT_TRIAL_STONE_ACTIVE = register("ancient_trial_stone_active", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> ANCIENT_TRIAL_STONE_DONE = register("ancient_trial_stone_done", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> BOWYERS_BENCH = register("bowyers_bench", () -> new Block(BlockBehaviour.Properties.of()));
    //buried_treasures
    public static final DeferredBlock<DriftSandCabinetBlock> DRIFT_SAND_CABINET = register("drift_sand_cabinet", () -> new DriftSandCabinetBlock(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> EMPTY_LIGHTNING_TREASURE = register("empty_lightning_treasure", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LIGHTNING_TREASURE = register("lightning_treasure", () -> new Block(BlockBehaviour.Properties.of()));
    //construction
    public static final DeferredBlock<Block> DESERT_CASKET_A = register("desert_casket_a", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> DESERT_CASKET_B = register("desert_casket_b", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> DESERT_CASKET_B2 = register("desert_casket_b2", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> DESERT_CASKET_C = register("desert_casket_c", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> RUBY_BRICKS = register("ruby_bricks", () -> new Block(BlockBehaviour.Properties.of()));
    //frames
    public static final DeferredBlock<Block> ACTIVED_LIGHTNING_GRAVE = register("actived_lightning_grave", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> ACTIVED_REBIRTH_FRAME = register("actived_rebirth_frame", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> ACTIVED_RUBY_ALTAR = register("actived_ruby_altar", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> ACTIVED_SAND_GRAVE = register("actived_sand_grave", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> LIGHTNING_GRAVE = register("lightning_grave", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> REBIRTH_FRAME = register("rebirth_frame", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> RUBY_ALTAR = register("ruby_altar", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> SAND_GRAVE = register("sand_grave", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> MAGIC_BREWING_STAND = register("magic_brewing_stand", () -> new MagicBrewingStandBlock(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> MAGIC_SMITHING_TABLE = register("magic_smithing_table", () -> new Block(BlockBehaviour.Properties.of()));
    //metal_blocks
    public static final DeferredBlock<Block> CRYSTAL_BLOCK = register("crystal_block", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> FRIGID_STEEL_BLOCK = register("frigid_steel_block", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> ORIGINITE_BLOCK = register("originite_block", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> REFINED_ROCK = register("refined_rock_block", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> RUBY_BLOCK = register("ruby_block", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> SILVER_BLOCK = register("silver_block", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> SPARKLING_COPPER_BLOCK = register("sparkling_copper_block", () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> SPARKLING_GOLD_BLOCK = register("sparkling_gold_block", () -> new Block(BlockBehaviour.Properties.of()));
    //plants
    public static final DeferredBlock<Block> DARKISH_RED_FLOWER = register("darkish_red_flower", () -> new Block(BlockBehaviour.Properties.of()));

    private static <T extends Block> DeferredBlock<T> register(String id, Supplier<T> block) {
        DeferredBlock<T> r = REGISTRY.register(id, block);
        HYItems.register(id, () -> new BlockItem(r.get(), new Item.Properties()));
        return r;
    }
}
