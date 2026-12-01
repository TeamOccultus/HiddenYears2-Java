package net.team_occultus.hiddenyears.item.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.team_occultus.hiddenyears.data.ComplexPotionData;
import net.team_occultus.hiddenyears.recipe.ComplexPotionRecipe;
import net.team_occultus.hiddenyears.registry.HYBlockEntities;
import net.team_occultus.hiddenyears.registry.HYDataComponents;
import org.jetbrains.annotations.NotNull;

public class MagicBrewingStandBlockEntity extends BlockEntity {
    public MagicBrewingStandBlockEntity(BlockPos pos, BlockState blockState) {
        super(HYBlockEntities.MAGIC_BREWING_STAND.get(), pos, blockState);
        this.item = new ItemStackHandler(1);
        this.item.setStackInSlot(0, ItemStack.EMPTY);
    }

    private final ItemStackHandler item;
    private ComplexPotionRecipe recipe;

    public ComplexPotionRecipe getRecipe() {
        return this.recipe;
    }

    public void setRecipe(ComplexPotionRecipe recipe) {
        this.recipe = recipe;
    }

    public boolean hasItem() {
        return !this.item.getStackInSlot(0).isEmpty();
    }

    public ItemStack getItem() {
        return this.item.getStackInSlot(0);
    }

    public void setItem(ItemStack stack) {
        this.item.setStackInSlot(0, stack);
        this.setChanged();
    }

    public void setItem(ItemStack stack, boolean change) {
        this.item.setStackInSlot(0, stack);
        if (change) this.setChanged();
    }

    @Override
    public void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider provider) {
        super.loadAdditional(tag, provider);
        this.item.deserializeNBT(provider, tag.getCompound("item"));
        if (tag.contains("recipe")) {
            this.recipe = ComplexPotionRecipe.ComplexPotionRecipeSerializer.CODEC.decode(NbtOps.INSTANCE, tag.get("recipe")).getOrThrow().getFirst();
        }
    }

    public ItemStack getResult(ComplexPotionRecipe recipe, ItemStack potion) {
        ItemStack result = potion;
        ComplexPotionData data = result.get(HYDataComponents.COMPLEX_POTION_DATA.get());
        if (data == null) {
            data = new ComplexPotionData();
            result.set(HYDataComponents.COMPLEX_POTION_DATA.get(), data);
        }
        MobEffect effect = BuiltInRegistries.MOB_EFFECT.get(ResourceLocation.parse(recipe.effect()));
        MobEffectInstance instance = new MobEffectInstance(Holder.direct(effect), recipe.duration(), recipe.amplifier());
        data.effects().add(instance);
        result.set(HYDataComponents.COMPLEX_POTION_DATA.get(), data);
        return result;

    }

    @Override
    public void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider provider) {
        super.saveAdditional(tag, provider);
        if (this.recipe != null) {
            tag.put("recipe", ComplexPotionRecipe.ComplexPotionRecipeSerializer.CODEC.encodeStart(NbtOps.INSTANCE, this.recipe).getOrThrow());
        } else {
            tag.remove("recipe");
        }
        tag.put("item", this.item.serializeNBT(provider));
    }

    public void clean() {
        this.item.setStackInSlot(0, ItemStack.EMPTY);
    }
}
