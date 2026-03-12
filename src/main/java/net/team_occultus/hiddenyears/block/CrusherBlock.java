package net.team_occultus.hiddenyears.block;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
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

import java.util.Collection;

public class CrusherBlock extends BaseEntityBlock {
    public CrusherBlock() {
        super(BlockBehaviour.Properties.of());
    }
    @Override
    public @NotNull RenderShape getRenderShape(BlockState p_49232_){
        return RenderShape.MODEL;
    }
    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player){
        super.playerWillDestroy(level, pos, state, player);
        CrusherBlockEntity entity = (CrusherBlockEntity) level.getBlockEntity(pos);
        level.addFreshEntity(new ItemEntity(level,pos.getX(),pos.getY(),pos.getZ(),entity.getItem()));
        if(!player.isCreative()){
            level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(state.getBlock().asItem())));
        }
    }
    @Override
    public InteractionResult use(BlockState state,Level level,BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        boolean isServer= player instanceof ServerPlayer;
            ItemStack handItem = player.getItemInHand(hand);
            Collection<CrusherRecipe> recipes =level.getRecipeManager().getAllRecipesFor(HYRecipeType.CrusherRecipeType.get());
            CrusherBlockEntity entity= (CrusherBlockEntity) level.getBlockEntity(pos);
                if (entity.getItem().isEmpty()) {
                    for (CrusherRecipe recipe : recipes) {
                        if (recipe.ingredient().test(handItem)) {
                            if(isServer) {
                                entity.setItem(new ItemStack(handItem.getItem()));
                                player.setItemInHand(hand, new ItemStack(handItem.getItem(), handItem.getCount() - 1));
                            }
                            return InteractionResult.SUCCESS;
                        }
                    }
                    if(isServer) player.sendSystemMessage(Component.translatable("message.hiddenyears.cant_be_crushed"));
                    return InteractionResult.FAIL;
                } else {
                    if (handItem.getItem() instanceof PickaxeItem) {
                        for (CrusherRecipe recipe : recipes) {
                            if (recipe.ingredient().test(entity.getItem())) {
                                if(isServer){
                                    level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY() + 1, pos.getZ(), new ItemStack(
                                            recipe.output().getItem(), recipe.amount()
                                    )));
                                    entity.setItem(ItemStack.EMPTY);
                                    handItem.setDamageValue(handItem.getDamageValue() - 1);
                                    level.playSound(null,pos,SoundEvents.ANVIL_USE, SoundSource.BLOCKS);
                                }
                                return InteractionResult.SUCCESS;
                            }
                        }
                    }
                    return InteractionResult.FAIL;
                }
    }
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos p_153215_, BlockState p_153216_) {
        return new CrusherBlockEntity(p_153215_,p_153216_);
    }
}
