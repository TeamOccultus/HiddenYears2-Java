package net.team_occultus.hiddenyears.recipe.complexPotion;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.registry.HYRecipeSerializers;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;
import org.jetbrains.annotations.NotNull;

public record ComplexPotionRecipe(Item ingredient, String effect, int duration, int amplifier,
                                  boolean canAlwaysUse) implements QuickRecipe {

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializers.COMPLEX_POTION.get();
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeTypes.COMPLEX_POTION.get();
    }
}
