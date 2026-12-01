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
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.team_occultus.hiddenyears.item.block.entity.CrusherBlockEntity;
import net.team_occultus.hiddenyears.recipe.CrusherRecipe;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class CrusherBlock extends BaseEntityBlock {
    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(CrusherBlock::new);
    }

    public CrusherBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }


    @Override
    public @NotNull RenderShape getRenderShape(@NotNull BlockState p_49232_) {
        return RenderShape.MODEL;
    }

    @Override
    public @NotNull BlockState playerWillDestroy(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull Player player) {
        super.playerWillDestroy(level, pos, state, player);
        if (!(level.getBlockEntity(pos) instanceof CrusherBlockEntity blockEntity)) return state;
        level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), blockEntity.getItem()));
        if (!player.isCreative()) {
            level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(state.getBlock().asItem())));
        }
        return state;
    }

    private static Optional<CrusherRecipe> getRecipeIngredient(List<RecipeHolder<CrusherRecipe>> recipes, ItemStack ingredient) {
        for (RecipeHolder<CrusherRecipe> r : recipes) {
            CrusherRecipe recipe = r.value();
            if (recipe.ingredient() == ingredient.getItem()) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(@NotNull ItemStack handItem, @NotNull BlockState state, Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof CrusherBlockEntity blockEntity))
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (blockEntity.isEmpty()) {
            List<RecipeHolder<CrusherRecipe>> recipes = level.getRecipeManager().getAllRecipesFor(HYRecipeTypes.CRUSHER.get());
            Optional<CrusherRecipe> recipe = getRecipeIngredient(recipes, handItem);
            if (recipe.isPresent()) {
                blockEntity.setRecipe(recipe.get(), true);
                handItem.shrink(1);
                blockEntity.setItem(new ItemStack(handItem.getItem()), true);
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            } else {
                player.sendSystemMessage(Component.translatable("message.hiddenyears.cant_be_crushed"));
                return ItemInteractionResult.CONSUME;
            }
        } else if (handItem.getItem() instanceof PickaxeItem) {
            if (!level.isClientSide()) {
                handItem.setDamageValue(handItem.getDamageValue() - 1);
                CrusherRecipe recipe = blockEntity.getRecipe();
                createItemResult(level, new ItemStack(recipe.output(), recipe.amount()), pos);
                blockEntity.clean();
            }
            player.playSound(SoundEvents.ANVIL_USE, 1f, 1f);
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return ItemInteractionResult.FAIL;
    }

    private static void createItemResult(Level level, ItemStack result, BlockPos pos) {
        level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY() + 1, pos.getZ(), result));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos p_153215_, @NotNull BlockState p_153216_) {
        return new CrusherBlockEntity(p_153215_, p_153216_);
    }
}
