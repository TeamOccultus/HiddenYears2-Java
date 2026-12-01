package net.team_occultus.hiddenyears.recipe.crowbar;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.team_occultus.hiddenyears.registry.HYRecipeSerializers;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;

public record CrowBarRecipe(Block block, ItemStack output, int min, int max) implements QuickRecipe {

    @Override
    public RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializers.CROWBAR.get();
    }

    @Override
    public RecipeType<?> getType() {
        return HYRecipeTypes.CROWBAR.get();
    }
}
