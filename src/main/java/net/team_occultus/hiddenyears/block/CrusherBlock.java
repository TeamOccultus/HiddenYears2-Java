package net.team_occultus.hiddenyears.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.CrafterBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.team_occultus.hiddenyears.blockentity.CrusherBlockEntity;
import net.team_occultus.hiddenyears.recipe.crusher.CrusherRecipe;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CrusherBlock extends     BaseEntityBlock {
        @Override
            protected MapCodec<? extends BaseEntityBlock> codec() {
            return  simpleCodec(CrafterBlock::new);
        }
    
    public CrusherBlock() {
        super(BlockBehaviour.Properties.of());
    }



    @Override
    public @NotNull RenderShape getRenderShape(BlockState p_49232_){
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }
    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player){
        super.playerWillDestroy(level, pos, state, player);
        CrusherBlockEntity entity = (CrusherBlockEntity) level.getBlockEntity(pos);
        level.addFreshEntity(new ItemEntity(level,pos.getX(),pos.getY(),pos.getZ(),entity.getItem()));
        if(!player.isCreative()){
            level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(state.getBlock().asItem())));
        }
        return state;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack p_316304_, BlockState p_316362_, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult p_316140_) {
        boolean isServer= player instanceof ServerPlayer;
        ItemStack handItem = player.getMainHandItem();
        List<RecipeHolder<CrusherRecipe>> recipes =level.getRecipeManager().getAllRecipesFor(HYRecipeType.CrusherRecipeType.get());
        CrusherBlockEntity entity= (CrusherBlockEntity) level.getBlockEntity(pos);
        if (handItem.getItem() instanceof PickaxeItem) {
            for (RecipeHolder<CrusherRecipe> recipe1 : recipes) {
                CrusherRecipe recipe = recipe1.value();
                if (recipe.ingredient().test(entity.getItem())) {
                    if(isServer){
                        level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY() + 1, pos.getZ(), new ItemStack(
                                recipe.output().getItem(), recipe.amount()
                        )));
                        entity.setItem(ItemStack.EMPTY);
                        handItem.setDamageValue(handItem.getDamageValue() - 1);
                        level.playSound(null,pos,SoundEvents.ANVIL_USE, SoundSource.BLOCKS);
                    }
                    return ItemInteractionResult.SUCCESS;
                }
            }
        }
        return ItemInteractionResult.FAIL;
    }
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        boolean isServer= player instanceof ServerPlayer;
        ItemStack handItem = player.getMainHandItem();
        List<RecipeHolder<CrusherRecipe>> recipes =level.getRecipeManager().getAllRecipesFor(HYRecipeType.CrusherRecipeType.get());
        CrusherBlockEntity entity= (CrusherBlockEntity) level.getBlockEntity(pos);
        for (RecipeHolder<CrusherRecipe> recipe1 : recipes) {
            CrusherRecipe recipe =recipe1.value();
            if (recipe.ingredient().test(handItem)) {
                if(isServer) {
                    entity.setItem(new ItemStack(handItem.getItem()));
                    player.setItemInHand(InteractionHand.MAIN_HAND,new ItemStack(handItem.getItem(), handItem.getCount() - 1));
                }
                return InteractionResult.SUCCESS;
            }
        }
        if(isServer) player.sendSystemMessage(Component.translatable("message.hiddenyears.cant_be_crushed"));
        return InteractionResult.FAIL;
    }
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos p_153215_, BlockState p_153216_) {
        return new CrusherBlockEntity(p_153215_,p_153216_);
    }
}
