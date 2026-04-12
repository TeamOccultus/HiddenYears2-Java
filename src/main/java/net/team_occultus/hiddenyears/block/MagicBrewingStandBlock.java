package net.team_occultus.hiddenyears.block;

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
import net.team_occultus.hiddenyears.blockentity.MagicBrewingStandBlockEntity;
import net.team_occultus.hiddenyears.recipe.complexPotion.ComplexPotionRecipe;
import net.team_occultus.hiddenyears.register.item.HYMedicinesItem;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;


public class MagicBrewingStandBlock extends BaseEntityBlock {
    public MagicBrewingStandBlock(Properties properties) {
        super(properties);
    }
    @Override
    public RenderShape getRenderShape(BlockState state){
        return RenderShape.MODEL;
    }
    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(MagicBrewingStandBlock::new);
    }
    @Override
    public @NotNull BlockState playerWillDestroy(@NotNull Level level, BlockPos pos, BlockState state, Player player){
        super.playerWillDestroy(level, pos, state, player);
        MagicBrewingStandBlockEntity entity = (MagicBrewingStandBlockEntity) level.getBlockEntity(pos);
        level.addFreshEntity(new ItemEntity(level,pos.getX(),pos.getY(),pos.getZ(),entity.getItem()));
        if(!player.isCreative()){
            level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(state.getBlock().asItem())));
        }
        return state;
    }
    private static Optional<ComplexPotionRecipe> getRecipe(Level level, ItemStack item){
        List<RecipeHolder<ComplexPotionRecipe>> recipes =level.getRecipeManager().getAllRecipesFor(HYRecipeType.ComplexPotionRecipeType.get());
        for(RecipeHolder<ComplexPotionRecipe> recipe1:recipes){
            ComplexPotionRecipe recipe =recipe1.value();
            if(recipe.ingredient==item.getItem()){
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }
    @Override
    protected ItemInteractionResult useItemOn(ItemStack item, BlockState p_316362_, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult p_316140_) {
        boolean isClientSide= level.isClientSide;
        MagicBrewingStandBlockEntity entity= (MagicBrewingStandBlockEntity) level.getBlockEntity(pos);
            if(!entity.hasItem()){
                Optional<ComplexPotionRecipe> recipe =getRecipe(level,item);
                if(recipe.isPresent()){
                    item.shrink(1);
                    entity.setRecipe(recipe.get());
                    entity.setItem(new ItemStack(item.getItem()));
                    return ItemInteractionResult.sidedSuccess(level.isClientSide);
                }else {
                    player.sendSystemMessage(Component.translatable("message.hiddenyears.not_a_ingredient"));
                    return ItemInteractionResult.CONSUME;
                }
            }else if(item.getItem()==HYMedicinesItem.ComplexPotion.get()){
                ComplexPotionRecipe recipe = entity.getRecipe();
                player.setItemInHand(hand,ItemStack.EMPTY);
                player.playSound(SoundEvents.BREWING_STAND_BREW,1f,1f);
                entity.clean();
                entity.setRecipe(null);
                createItemResult(level,entity.getResult(recipe,item),pos);

                return ItemInteractionResult.sidedSuccess(isClientSide);
            }
        return ItemInteractionResult.FAIL;
    }
    private static void createItemResult(Level level,ItemStack result,BlockPos pos){
        level.addFreshEntity(new ItemEntity(level,pos.getX(),pos.getY()+1,pos.getZ(),result));
    }
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new MagicBrewingStandBlockEntity(blockPos,blockState);
    }
}
