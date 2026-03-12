package net.team_occultus.hiddenyears.recipe.crowbar;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeSerializer;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;

public class CrowBarRecipe implements QuickRecipe{
    public final ResourceLocation id;
    public final Block block;
    public final ItemStack output;
    public final int max,min;
    public CrowBarRecipe(ResourceLocation id, Block block, ItemStack output, int min, int max){
        this.id=id;
        this.block = block;
        this.output =output;
        this.min =min;
        this.max=max;
    }
    @Override
    public ResourceLocation getId() {
        return id;
    }
    @Override
    public RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializer.CrowBarRecipeSerializer.get();
    }

    @Override
    public RecipeType<?> getType() {
        return HYRecipeType.CrowBarRecipeTYPE.get();
    }
}
