package net.team_occultus.hiddenyears.recipe.saw;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeSerializer;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;

public class SawRecipe implements QuickRecipe {
    public final ResourceLocation id;
    public final Block block;
    public final ItemStack output;
    public final int max,min;
    public SawRecipe(ResourceLocation id,Block block,ItemStack output,int min,int max){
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
        return HYRecipeSerializer.SawRecipeSerializer.get();
    }

    @Override
    public RecipeType<?> getType() {
        return HYRecipeType.SawRecipeType.get();
    }
}
