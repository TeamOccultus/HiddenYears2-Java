package net.team_occultus.hiddenyears.recipe.crusher;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeSerializer;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;
import org.jetbrains.annotations.NotNull;

public record CrusherRecipe(ResourceLocation id, Ingredient ingredient, ItemStack output,int amount) implements QuickRecipe {
    @Override
    public @NotNull ResourceLocation getId() {
        return id;
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializer.CrusherRecipeSerializer.get();
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeType.CrusherRecipeType.get();
    }
}
