package net.team_occultus.hiddenyears.util.recipe;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.Level;

public interface QuickRecipe extends net.minecraft.world.item.crafting.Recipe<RecipeInput> {

    @Override
    default boolean matches(RecipeInput recipeInput, Level level) {
        return false;
    }

    @Override
    default ItemStack assemble(RecipeInput recipeInput, HolderLookup.Provider provider) {
        return null;
    }

    @Override
    default ItemStack getResultItem(HolderLookup.Provider provider) {
        return null;
    }
    default boolean canCraftInDimensions(int p_43999_, int p_44000_) {
        return false;
    }

}
