package net.team_occultus.hiddenyears.recipe.crusher;
import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipeSerializer;
import net.team_occultus.hiddenyears.util.recipe.RecipeUtil;
import org.jetbrains.annotations.NotNull;

public class CrusherRecipeSerializer extends QuickRecipeSerializer<CrusherRecipe> {
    @Override
    public @NotNull CrusherRecipe fromJson( @NotNull JsonObject jsonObject) {
        return new CrusherRecipe(RecipeUtil.ingredientFromString(jsonObject.get("ingredient")),
                RecipeUtil.itemStackFromString(jsonObject.get("output")),jsonObject.get("amount").getAsInt());
    }

    @Override
    public CrusherRecipe fromNetwork( @NotNull FriendlyByteBuf buf) {
        return new CrusherRecipe(RecipeUtil.INGREDIENT.fromNet(buf),RecipeUtil.ITEM.fromNet(buf),buf.readInt());
    }

    @Override
    public void toNetwork(@NotNull FriendlyByteBuf buf, @NotNull CrusherRecipe recipe) {
        RecipeUtil.INGREDIENT.toNet(recipe.ingredient(),buf);
        RecipeUtil.ITEM.toNet(recipe.output(),buf);
        buf.writeInt(recipe.amount());
    }
}
