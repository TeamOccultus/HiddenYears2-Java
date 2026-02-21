package net.team_occultus.hiddenyears.recipe.complexPotion;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeSerializer;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;
import org.jetbrains.annotations.NotNull;

public class ComplexPotionRecipe implements QuickRecipe {
    public final Ingredient ingredient;
    public final String effect;
    public final int duration;
    public final int amplifier;
    public final boolean canAlwaysUse;
    public final ResourceLocation id;
    public ComplexPotionRecipe(ResourceLocation id, Ingredient ingredient, String effect, int duration, int amplifier, boolean canAlwaysUse){
        this.ingredient = ingredient;
        this.effect = effect;
        this.duration=duration;
        this.amplifier=amplifier;
        this.canAlwaysUse=canAlwaysUse;
        this.id=id;
    }

    @Override
    public @NotNull ResourceLocation getId() {
        return id;
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializer.ComplexPotionRecipeSerializer.get();
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeType.ComplexPotionRecipeType.get();
    }
}
