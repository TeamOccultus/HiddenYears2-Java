package net.team_occultus.hiddenyears.item.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.team_occultus.hiddenyears.HiddenYears;
import org.jetbrains.annotations.NotNull;

/**
 * Port of the Bedrock {@code hiddenyears:egg_block} component: the egg grows through
 * {@code starock:growth} 0..2 on a 1200-1800 tick timer.
 * <p>
 * Bedrock replaces the block with {@code hiddenyears:ruby_griffin} once growth passes
 * {@code max_growth}; that entity is not ported yet, so the egg stops at the last stage
 * instead of deleting itself and spawning nothing.
 */
public class RubyGriffinEggBlock extends GeoModelBlock {
    public static final IntegerProperty GROWTH = IntegerProperty.create("growth", 0, 2);
    public static final int MAX_GROWTH = 2;
    public static final MapCodec<RubyGriffinEggBlock> CODEC = simpleCodec(RubyGriffinEggBlock::new);
    private static final int MIN_DELAY = 1200;
    private static final int MAX_DELAY = 1800;

    public RubyGriffinEggBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(GROWTH, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(GROWTH);
    }

    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @NotNull ResourceLocation geoTexture(@NotNull BlockState state) {
        return ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID,
                "textures/block/ruby_griffin_egg_stage_" + state.getValue(GROWTH) + ".png");
    }

    @Override
    public void onPlace(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (!oldState.is(this) && !level.isClientSide()) {
            level.scheduleTick(pos, this, MIN_DELAY + level.getRandom().nextInt(MAX_DELAY - MIN_DELAY + 1));
        }
    }

    @Override
    public void tick(@NotNull BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
        int growth = state.getValue(GROWTH);
        if (growth >= MAX_GROWTH) {
            return;
        }
        level.setBlock(pos, state.setValue(GROWTH, growth + 1), 3);
        if (growth + 1 < MAX_GROWTH) {
            level.scheduleTick(pos, this, MIN_DELAY + random.nextInt(MAX_DELAY - MIN_DELAY + 1));
        }
    }
}
