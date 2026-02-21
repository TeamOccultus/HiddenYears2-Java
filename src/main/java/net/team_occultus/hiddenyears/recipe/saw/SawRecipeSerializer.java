package net.team_occultus.hiddenyears.recipe.saw;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import net.team_occultus.hiddenyears.util.recipe.QuickRecipeSerializer;
import net.team_occultus.hiddenyears.util.recipe.RecipeUtil;
import org.jetbrains.annotations.NotNull;

public class SawRecipeSerializer implements QuickRecipeSerializer<SawRecipe> {
    @Override
    public @NotNull SawRecipe fromJson(@NotNull ResourceLocation id, @NotNull JsonObject jsonObject) {
        Ingredient ingredient = RecipeUtil.ingredientFromString(jsonObject.get("ingredient"));
        JsonObject amount = jsonObject.getAsJsonObject("amount");
        int min = amount.get("min").getAsInt(),max=amount.get("max").getAsInt();
        return new SawRecipe(id,ingredient, RecipeUtil.itemStackFromString(jsonObject.get("output")),min,max);
    }

    @Override
    public SawRecipe fromNetwork(@NotNull ResourceLocation id, @NotNull FriendlyByteBuf buf) {
        Ingredient ingredient = Ingredient.fromNetwork(buf);
        ItemStack output = buf.readItem();
        int min = buf.readInt(),max=buf.readInt();
        return new SawRecipe(id,ingredient,output,min,max);
    }

    @Override
    public void toNetwork(@NotNull FriendlyByteBuf buf, @NotNull SawRecipe recipe) {
        recipe.ingredient.toNetwork(buf);
        buf.writeItem(recipe.output);
        buf.writeInt(recipe.min);
        buf.writeInt(recipe.max);
    }
}
