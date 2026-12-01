package net.team_occultus.hiddenyears.item.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.team_occultus.hiddenyears.recipe.crusher.CrusherRecipe;
import net.team_occultus.hiddenyears.recipe.crusher.CrusherRecipeSerializer;
import net.team_occultus.hiddenyears.registry.HYBlockEntities;
import org.jetbrains.annotations.NotNull;

public class CrusherBlockEntity extends BlockEntity {
    public CrusherBlockEntity(BlockPos p_155229_, BlockState p_155230_) {
        super(HYBlockEntities.CRUSHER.get(), p_155229_, p_155230_);
        this.item = new ItemStackHandler(1);
    }

    private final ItemStackHandler item;

    public boolean hasItem() {
        return !this.item.getStackInSlot(0).isEmpty();
    }

    private CrusherRecipe nowRecipe;

    public CrusherRecipe getRecipe() {
        return this.nowRecipe;
    }

    public void setRecipe(CrusherRecipe recipe, boolean change) {
        this.nowRecipe = recipe;
        if (change) this.setChanged();
    }

    public boolean isEmpty() {
        return this.item.getStackInSlot(0).isEmpty();
    }

    public ItemStack getItem() {
        return this.item.getStackInSlot(0);
    }

    public void setItem(ItemStack item, boolean change) {
        this.item.setStackInSlot(0, item);
        if (change) this.setChanged();
    }

    public void setItem(ItemStack item) {
        this.item.setStackInSlot(0, item);
        this.setChanged();
    }

    @Override
    public void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider provider) {
        super.loadAdditional(tag, provider);
        this.item.deserializeNBT(provider, tag.getCompound("item"));
        if (tag.contains("recipe")) {
            this.nowRecipe = CrusherRecipeSerializer.CODEC.decode(NbtOps.INSTANCE, tag.get("recipe")).getOrThrow().getFirst();
        }
    }

    @Override
    public void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider provider) {
        super.saveAdditional(tag, provider);
        tag.put("item", this.item.serializeNBT(provider));
        if (this.nowRecipe != null) {
            tag.put("recipe", CrusherRecipeSerializer.CODEC.encodeStart(NbtOps.INSTANCE, this.nowRecipe).getOrThrow());
        } else {
            tag.remove("recipe");
        }
    }


    public void clean() {
        this.item.setStackInSlot(0, ItemStack.EMPTY);
    }
}
