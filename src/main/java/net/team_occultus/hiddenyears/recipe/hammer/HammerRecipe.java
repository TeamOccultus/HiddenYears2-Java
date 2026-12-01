package net.team_occultus.hiddenyears.recipe.hammer;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.registry.HYRecipeSerializers;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;

public record HammerRecipe(Ingredient ingredient, ItemStack output, int min, int max) implements QuickRecipe {

    @Override
    public RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializers.HAMMER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return HYRecipeTypes.HAMMER.get();
    }
}
