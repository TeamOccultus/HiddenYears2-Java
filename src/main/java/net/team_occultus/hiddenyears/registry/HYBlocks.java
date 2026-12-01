package net.team_occultus.hiddenyears.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.item.GeoModelBlockItem;
import net.team_occultus.hiddenyears.item.block.*;

import java.util.function.Supplier;

@SuppressWarnings("unused")
public final class HYBlocks {
    public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(HiddenYears.MOD_ID);
    // Ores
    //default
    public static final DeferredBlock<Block> ANCIENT_SUSPICIOUS_SAND = register("ancient_suspicious_sand", () -> new Block(BlockBehaviour.Properties.of().strength(0.2F, 0.5F).sound(SoundType.SUSPICIOUS_SAND)));
    public static final DeferredBlock<Block> ANCIENT_WAR_DEBRIS = register("ancient_war_debris", () -> new Block(BlockBehaviour.Properties.of().strength(28.0F, 100.0F).sound(SoundType.ANCIENT_DEBRIS)));
    //compact
    public static final DeferredBlock<Block> COMPACT_COAL_ORE = register("compact_coal_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 5.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> COMPACT_COPPER_ORE = register("compact_copper_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 5.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> COMPACT_DIAMOND_ORE = register("compact_diamond_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 5.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> COMPACT_EMERALD_ORE = register("compact_emerald_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 5.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> COMPACT_GOLD_ORE = register("compact_gold_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 5.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> COMPACT_IRON_ORE = register("compact_iron_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 5.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> COMPACT_LAPIS_ORE = register("compact_lapis_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 5.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> COMPACT_REDSTONE_ORE = register("compact_redstone_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 5.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    //extracts
    public static final DeferredBlock<Block> DEEPSLATE_EXTRACTS_ORE = register("deepslate_extracts_ore", () -> new Block(BlockBehaviour.Properties.of().strength(30.0F, 1200.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> EXTRACTS_ORE = register("extracts_ore", () -> new Block(BlockBehaviour.Properties.of().strength(28.0F, 1000.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    //loose
    public static final DeferredBlock<Block> LOOSE_COAL_ORE = register("loose_coal_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LOOSE_COPPER_ORE = register("loose_copper_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LOOSE_DIAMOND_ORE = register("loose_diamond_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LOOSE_EMERALD_ORE = register("loose_emerald_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LOOSE_GOLD_ORE = register("loose_gold_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LOOSE_IRON_ORE = register("loose_iron_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LOOSE_LAPIS_ORE = register("loose_lapis_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LOOSE_REDSTONE_ORE = register("loose_redstone_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    //ruby
    public static final DeferredBlock<Block> DEEPSLATE_RUBY_ORE = register("deepslate_ruby_ore", () -> new Block(BlockBehaviour.Properties.of().strength(4.5F, 2.5F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RUBY_ORE = register("ruby_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    //sandstone
    public static final DeferredBlock<Block> SANDSTONE_COAL_ORE = register("sandstone_coal_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 3.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> SANDSTONE_COPPER_ORE = register("sandstone_copper_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 3.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> SANDSTONE_IRON_ORE = register("sandstone_iron_ore", () -> new Block(BlockBehaviour.Properties.of().strength(5.0F, 3.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    //silver
    public static final DeferredBlock<Block> DEEPSLATE_SILVER_ORE = register("deepslate_silver_ore", () -> new Block(BlockBehaviour.Properties.of().strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> SILVER_ORE = register("silver_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 3.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    //steel
    public static final DeferredBlock<Block> DEEPSLATE_STEEL_ORE = register("deepslate_steel_ore", () -> new Block(BlockBehaviour.Properties.of().strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> STEEL_ORE = register("steel_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 3.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    //magic_fuel
    public static final DeferredBlock<Block> DEEPSLATE_MAGIC_FUEL_ORE = register("deepslate_magic_fuel_ore", () -> new Block(BlockBehaviour.Properties.of().strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MAGIC_FUEL_ORE = register("magic_fuel_ore", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 3.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    // Misc
    //default
    public static final DeferredBlock<Block> ALCHEMY_TABLE = register("alchemy_table", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RUBY_STONE_BRICKS = register("ruby_stone_bricks", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> STONE_OF_FEAR = register("stone_of_fear", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> WAYSTONE = register("waystone", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 2.5F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> CRUSHER = register("crusher", () -> new CrusherBlock(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    //ancient_trial_stone
    public static final DeferredBlock<Block> ANCIENT_TRIAL_STONE = register("ancient_trial_stone", () -> new Block(BlockBehaviour.Properties.of().strength(2.0F, 10.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ANCIENT_TRIAL_STONE_ACTIVE = register("ancient_trial_stone_active", () -> new Block(BlockBehaviour.Properties.of().strength(2.0F, 10.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ANCIENT_TRIAL_STONE_DONE = register("ancient_trial_stone_done", () -> new Block(BlockBehaviour.Properties.of().strength(2.0F, 10.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> BOWYERS_BENCH = register("bowyers_bench", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.BAMBOO_WOOD).requiresCorrectToolForDrops()));
    //buried_treasures
    public static final DeferredBlock<DriftSandCabinetBlock> DRIFT_SAND_CABINET = register("drift_sand_cabinet", () -> new DriftSandCabinetBlock(BlockBehaviour.Properties.of().strength(1.6F, 16.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> EMPTY_LIGHTNING_TREASURE = register("empty_lightning_treasure", () -> new Block(BlockBehaviour.Properties.of().strength(2.0F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LIGHTNING_TREASURE = register("lightning_treasure", () -> new Block(BlockBehaviour.Properties.of().strength(2.0F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    //construction
    public static final DeferredBlock<Block> DESERT_CASKET_A = register("desert_casket_a", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DESERT_CASKET_B = register("desert_casket_b", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DESERT_CASKET_B2 = register("desert_casket_b2", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DESERT_CASKET_C = register("desert_casket_c", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    //frames
    public static final DeferredBlock<Block> ACTIVED_LIGHTNING_GRAVE = register("actived_lightning_grave", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 10.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ACTIVED_REBIRTH_FRAME = register("actived_rebirth_frame", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 10.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ACTIVED_RUBY_ALTAR = register("actived_ruby_altar", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 10.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ACTIVED_SAND_GRAVE = register("actived_sand_grave", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 10.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> LIGHTNING_GRAVE = register("lightning_grave", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 10.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> REBIRTH_FRAME = register("rebirth_frame", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 10.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RUBY_ALTAR = register("ruby_altar", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 10.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SAND_GRAVE = register("sand_grave", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 10.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MAGIC_BREWING_STAND = register("magic_brewing_stand", () -> new MagicBrewingStandBlock(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MAGIC_SMITHING_TABLE = register("magic_smithing_table", () -> new Block(BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    //metal_blocks
    public static final DeferredBlock<Block> CRYSTAL_BLOCK = register("crystal_block", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.AMETHYST).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> FRIGID_STEEL_BLOCK = register("frigid_steel_block", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ORIGINITE_BLOCK = register("originite_block", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> REFINED_ROCK = register("refined_rock_block", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RUBY_BLOCK = register("ruby_block", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> SILVER_BLOCK = register("silver_block", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> SPARKLING_COPPER_BLOCK = register("sparkling_copper_block", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> SPARKLING_GOLD_BLOCK = register("sparkling_gold_block", () -> new Block(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops()));
    //plants
    public static final DeferredBlock<Block> DARKISH_RED_FLOWER = register("darkish_red_flower", () -> new Block(BlockBehaviour.Properties.of().instabreak().noCollission().sound(SoundType.GRASS)));
    //plants (Bedrock blocks/plants; cross model, instabreak, no collision)
    public static final DeferredBlock<Block> BLUE_HYACINTH = register("blue_hyacinth", () -> flower(0));
    public static final DeferredBlock<Block> BLUE_HYDRANGEA = register("blue_hydrangea", () -> flower(3));
    public static final DeferredBlock<Block> CAMELLIA = register("camellia", () -> flower(0));
    public static final DeferredBlock<Block> DAYLIGHT_ROSE = register("daylight_rose", () -> flower(0));
    public static final DeferredBlock<Block> ENDLESS_SUMMER = register("endless_summer", () -> flower(5));
    public static final DeferredBlock<Block> FLOWER_OF_LUNAMUTATIO = register("flower_of_lunamutatio", () -> flower(5));
    public static final DeferredBlock<Block> IRIS = register("iris", () -> flower(0));
    public static final DeferredBlock<Block> PINK_HYDRANGEA = register("pink_hydrangea", () -> flower(3));
    public static final DeferredBlock<Block> PURPLE_HYACINTH = register("purple_hyacinth", () -> flower(0));
    public static final DeferredBlock<Block> SNOW_LILY_OF_THE_VALLEY = register("snow_lily_of_the_valley", () -> flower(0));
    public static final DeferredBlock<Block> THISTLE = register("thistle", () -> flower(0));
    public static final DeferredBlock<Block> WHITE_HYACINTH = register("white_hyacinth", () -> flower(0));
    public static final DeferredBlock<Block> WHITE_HYDRANGEA = register("white_hydrangea", () -> flower(3));

    //traps (Bedrock hiddenyears:trap component; energy 0..6, charged with magic_fuel)
    public static final DeferredBlock<TrapBlock> CALTROP_TRAP = register("caltrop_trap", () -> trap(1, 3, 6, 3, TrapBlock.Effect.NONE, TrapBlock.Target.ALL));
    public static final DeferredBlock<TrapBlock> CATCH_TRAP = register("catch_trap", () -> trap(12, 17, 6, 3, TrapBlock.Effect.SLOWNESS, TrapBlock.Target.LIVESTOCK));
    public static final DeferredBlock<TrapBlock> EXPLODE_TRAP = register("explode_trap", () -> trap(1, 3, 3, 1, TrapBlock.Effect.EXPLODE, TrapBlock.Target.ALL));
    public static final DeferredBlock<TrapBlock> FIRE_TRAP = register("fire_trap", () -> trap(1, 3, 3, 1, TrapBlock.Effect.FIRE, TrapBlock.Target.ALL));
    public static final DeferredBlock<TrapBlock> HUNTER_TRAP = register("hunter_trap", () -> trap(2, 5, 4, 2, TrapBlock.Effect.SLOWNESS, TrapBlock.Target.ALL));
    public static final DeferredBlock<TrapBlock> LIGHTNING_TRAP = register("lightning_trap", () -> trap(1, 3, 3, 1, TrapBlock.Effect.NONE, TrapBlock.Target.ALL));
    public static final DeferredBlock<TrapBlock> MONSTER_TRAP = register("monster_trap", () -> trap(5, 8, 4, 2, TrapBlock.Effect.SLOWNESS, TrapBlock.Target.MONSTER));
    public static final DeferredBlock<TrapBlock> SHEEP_TRAP = register("sheep_trap", () -> trap(1, 3, 1, 1, TrapBlock.Effect.SHEEP, TrapBlock.Target.PLAYER));
    public static final DeferredBlock<TrapBlock> SUMMON_TRAP = register("summon_trap", () -> trap(1, 3, 3, 1, TrapBlock.Effect.SUMMON, TrapBlock.Target.PLAYER));
    //geo-model blocks (Bedrock .geo.json rendered through GeckoLib)
    public static final DeferredBlock<GeoModelBlock> KING_OF_RUBY_DOLL = registerGeo("king_of_ruby_doll", () -> new GeoModelBlock(BlockBehaviour.Properties.of().strength(0.2F, 6.0F).sound(SoundType.WOOL)));
    public static final DeferredBlock<GeoModelBlock> MUTAS_WRATH_DOLL = registerGeo("mutas_wrath_doll", () -> new GeoModelBlock(BlockBehaviour.Properties.of().strength(0.2F, 6.0F).sound(SoundType.WOOL)));
    public static final DeferredBlock<GeoModelBlock> PHARAOHS_GHOST_DOLL = registerGeo("pharaohs_ghost_doll", () -> new GeoModelBlock(BlockBehaviour.Properties.of().strength(0.2F, 6.0F).sound(SoundType.WOOL)));
    public static final DeferredBlock<RubyGriffinEggBlock> RUBY_GRIFFIN_EGG = registerGeo("ruby_griffin_egg", () -> new RubyGriffinEggBlock(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL)));
    public static final DeferredBlock<CryingRubyGriffinEggBlock> CRYING_RUBY_GRIFFIN_EGG = registerGeo("crying_ruby_griffin_egg", () -> new CryingRubyGriffinEggBlock(BlockBehaviour.Properties.of().strength(3.0F, 6.0F).sound(SoundType.METAL)));

    private static Block flower(int light) {
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().instabreak().noCollission().sound(SoundType.GRASS);
        if (light > 0) {
            properties.lightLevel(state -> light);
        }
        return new Block(properties);
    }

    private static TrapBlock trap(int minDamage, int maxDamage, int maxEnergy, int chargeStep, TrapBlock.Effect effect, TrapBlock.Target target) {
        return new TrapBlock(minDamage, maxDamage, maxEnergy, chargeStep, effect, target,
                BlockBehaviour.Properties.of().strength(2.4F, 2.5F).sound(SoundType.STONE).requiresCorrectToolForDrops()
                        .lightLevel(state -> state.getValue(TrapBlock.ENERGY) == 0 ? 0 : Math.min(5, state.getValue(TrapBlock.ENERGY))));
    }

    private static <T extends Block> DeferredBlock<T> registerGeo(String id, Supplier<T> block) {
        DeferredBlock<T> r = REGISTRY.register(id, block);
        HYItems.register(id, () -> new GeoModelBlockItem(r.get(), new Item.Properties()));
        return r;
    }

    private static <T extends Block> DeferredBlock<T> register(String id, Supplier<T> block) {
        DeferredBlock<T> r = REGISTRY.register(id, block);
        HYItems.register(id, () -> new BlockItem(r.get(), new Item.Properties()));
        return r;
    }
}
