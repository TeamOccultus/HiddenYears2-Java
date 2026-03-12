package net.team_occultus.hiddenyears.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemStackHandler;
import net.team_occultus.hiddenyears.register.HYBlockEntity;

public class CrusherBlockEntity extends BlockEntity{
    public CrusherBlockEntity(BlockPos p_155229_, BlockState p_155230_) {
        super(HYBlockEntity.CrusherBlockEntity.get(), p_155229_, p_155230_);
        item = new ItemStackHandler(1);
        item.setStackInSlot(0,ItemStack.EMPTY);
    }
    private final ItemStackHandler item;
    public void load(CompoundTag tag) {
        super.load(tag);
        item.deserializeNBT(tag.getCompound("item"));
    }
    public ItemStack getItem(){
        return item.getStackInSlot(0);
    }
    public void setItem(ItemStack stack){
        item.setStackInSlot(0,stack);
        this.setChanged();
    }
    public void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("item",item.serializeNBT());
    }
}
