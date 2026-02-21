package net.team_occultus.hiddenyears.recipe.crusher;
import com.google.gson.JsonObject;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipeSerializer;
import net.team_occultus.hiddenyears.util.recipe.RecipeUtil;
import org.jetbrains.annotations.NotNull;

public class CrusherRecipeSerializer implements QuickRecipeSerializer<CrusherRecipe> {
    @Override
    public @NotNull CrusherRecipe fromJson(@NotNull ResourceLocation id, @NotNull JsonObject jsonObject) {
        return new CrusherRecipe(id,RecipeUtil.ingredientFromString(jsonObject.get("ingredient")),
                RecipeUtil.itemStackFromString(jsonObject.get("output")),jsonObject.get("amount").getAsInt());
    }

    @Override
    public CrusherRecipe fromNetwork(@NotNull ResourceLocation id, @NotNull FriendlyByteBuf buf) {
        return new CrusherRecipe(id,Ingredient.fromNetwork(buf),buf.readItem(),buf.readInt());
    }

    @Override
    public void toNetwork(@NotNull FriendlyByteBuf buf, @NotNull CrusherRecipe recipe) {
        recipe.ingredient().toNetwork(buf);
        buf.writeItem(recipe.output());
        buf.writeInt(recipe.amount());
    }
}
