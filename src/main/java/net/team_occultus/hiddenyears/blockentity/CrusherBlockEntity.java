package net.team_occultus.hiddenyears.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.team_occultus.hiddenyears.register.HYBlockEntity;

public class CrusherBlockEntity extends BlockEntity {
    public CrusherBlockEntity(BlockPos p_155229_, BlockState p_155230_) {
        super(HYBlockEntity.CrusherBlockEntity.get(), p_155229_, p_155230_);
        item = new ItemStackHandler(1);
        item.setStackInSlot(0,ItemStack.EMPTY);
    }
    private final ItemStackHandler item;
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag,provider);
        item.deserializeNBT(provider,tag.getCompound("item"));
    }
    public ItemStack getItem(){
        return item.getStackInSlot(0);
    }
    public void setItem(ItemStack stack){
        item.setStackInSlot(0,stack);
        this.setChanged();
    }
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        tag.put("item",item.serializeNBT(provider));
    }


}
