package net.team_occultus.hiddenyears.item.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.team_occultus.hiddenyears.item.block.entity.MagicBrewingStandBlockEntity;
import net.team_occultus.hiddenyears.recipe.ComplexPotionRecipe;
import net.team_occultus.hiddenyears.registry.HYItems;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;


public class MagicBrewingStandBlock extends BaseEntityBlock {
    public MagicBrewingStandBlock(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull RenderShape getRenderShape(@NotNull BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(MagicBrewingStandBlock::new);
    }

    @Override
    public @NotNull BlockState playerWillDestroy(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull Player player) {
        super.playerWillDestroy(level, pos, state, player);
        MagicBrewingStandBlockEntity entity = (MagicBrewingStandBlockEntity) level.getBlockEntity(pos);
        level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), entity.getItem()));
        if (!player.isCreative()) {
            level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(state.getBlock().asItem())));
        }
        return state;
    }

    private static Optional<ComplexPotionRecipe> getRecipe(Level level, ItemStack item) {
        List<RecipeHolder<ComplexPotionRecipe>> recipes = level.getRecipeManager().getAllRecipesFor(HYRecipeTypes.COMPLEX_POTION.get());
        for (RecipeHolder<ComplexPotionRecipe> recipe1 : recipes) {
            ComplexPotionRecipe recipe = recipe1.value();
            if (recipe.ingredient() == item.getItem()) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(@NotNull ItemStack item, @NotNull BlockState p_316362_, Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult p_316140_) {
        boolean isClientSide = level.isClientSide;
        MagicBrewingStandBlockEntity entity = (MagicBrewingStandBlockEntity) level.getBlockEntity(pos);
        if (!entity.hasItem()) {
            Optional<ComplexPotionRecipe> recipe = getRecipe(level, item);
            if (recipe.isPresent()) {
                item.shrink(1);
                entity.setRecipe(recipe.get());
                entity.setItem(new ItemStack(item.getItem()));
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            } else {
                player.sendSystemMessage(Component.translatable("message.hiddenyears.not_a_ingredient"));
                return ItemInteractionResult.CONSUME;
            }
        } else if (item.getItem() == HYItems.COMPLEX_POTION.get()) {
            ComplexPotionRecipe recipe = entity.getRecipe();
            player.setItemInHand(hand, ItemStack.EMPTY);
            player.playSound(SoundEvents.BREWING_STAND_BREW, 1f, 1f);
            entity.clean();
            entity.setRecipe(null);
            createItemResult(level, entity.getResult(recipe, item), pos);

            return ItemInteractionResult.sidedSuccess(isClientSide);
        }
        return ItemInteractionResult.FAIL;
    }

    private static void createItemResult(Level level, ItemStack result, BlockPos pos) {
        level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY() + 1, pos.getZ(), result));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos blockPos, @NotNull BlockState blockState) {
        return new MagicBrewingStandBlockEntity(blockPos, blockState);
    }
}
