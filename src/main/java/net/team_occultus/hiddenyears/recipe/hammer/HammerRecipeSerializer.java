package net.team_occultus.hiddenyears.recipe.hammer;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.team_occultus.hiddenyears.recipe.crowbar.CrowBarRecipe;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipeSerializer;
import net.team_occultus.hiddenyears.util.recipe.RecipeUtil;
import org.jetbrains.annotations.NotNull;

public class HammerRecipeSerializer implements QuickRecipeSerializer<CrowBarRecipe> {

    @Override
    public @NotNull CrowBarRecipe fromJson(@NotNull ResourceLocation id, @NotNull JsonObject jsonObject) {
        Block block = RecipeUtil.BLOCK.blockFromJson(jsonObject.get("ingredient"));
        JsonObject amount = jsonObject.getAsJsonObject("amount");
        int min = amount.get("min").getAsInt(),max=amount.get("max").getAsInt();
        return new CrowBarRecipe(id,block, RecipeUtil.itemStackFromString(jsonObject.get("output")),min,max);
    }

    @Override
    public CrowBarRecipe fromNetwork(@NotNull ResourceLocation id, @NotNull FriendlyByteBuf buf) {
        Block block = RecipeUtil.BLOCK.fromNetworkBlock(buf);
        ItemStack output = buf.readItem();
        int min = buf.readInt(),max=buf.readInt();
        return new CrowBarRecipe(id,block,output,min,max);
    }

    @Override
    public void toNetwork(@NotNull FriendlyByteBuf buf, @NotNull CrowBarRecipe recipe) {
        RecipeUtil.BLOCK.toNetworkBlock(recipe.block,buf);
        buf.writeItem(recipe.output);
        buf.writeInt(recipe.min);
        buf.writeInt(recipe.max);
    }
}
