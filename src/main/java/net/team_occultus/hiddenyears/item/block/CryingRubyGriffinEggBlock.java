package net.team_occultus.hiddenyears.item.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.registry.HYBlocks;
import net.team_occultus.hiddenyears.registry.HYItems;
import org.jetbrains.annotations.NotNull;

/**
 * Port of the Bedrock {@code hiddenyears:egg_embryo_block} component: using
 * {@code hiddenyears:magic_origin} on the block converts it into {@code ruby_griffin_egg}.
 */
public class CryingRubyGriffinEggBlock extends GeoModelBlock {
    public static final MapCodec<CryingRubyGriffinEggBlock> CODEC = simpleCodec(CryingRubyGriffinEggBlock::new);

    public CryingRubyGriffinEggBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @NotNull ResourceLocation geoTexture(@NotNull BlockState state) {
        return ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/block/ruby_griffin_egg_stage_0.png");
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(@NotNull ItemStack stack, @NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hit) {
        if (!stack.is(HYItems.MAGIC_ORIGIN.get())) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!level.isClientSide()) {
            if (!player.isCreative()) {
                stack.shrink(1);
            }
            level.setBlock(pos, HYBlocks.RUBY_GRIFFIN_EGG.get().defaultBlockState(), 3);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide());
    }
}
