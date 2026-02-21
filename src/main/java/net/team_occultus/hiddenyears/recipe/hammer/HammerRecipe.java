package net.team_occultus.hiddenyears.recipe.hammer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeSerializer;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;

public class HammerRecipe implements QuickRecipe {
    public final ResourceLocation id;
    public final Ingredient ingredient;
    public final ItemStack output;
    public final int max,min;
    public HammerRecipe(ResourceLocation id,Ingredient ingredient,ItemStack output,int min,int max){
        this.id=id;
        this.ingredient = ingredient;
        this.output =output;
        this.min =min;
        this.max=max;
    }
    @Override
    public ResourceLocation getId() {
        return this.id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializer.HammerRecipeSerializer.get();
    }

    @Override
    public RecipeType<?> getType() {
        return HYRecipeType.HammerRecipeType.get();
    }
}
