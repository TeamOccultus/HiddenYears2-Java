package net.team_occultus.hiddenyears.recipe.complexPotion;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipeSerializer;
import net.team_occultus.hiddenyears.util.recipe.RecipeUtil;
import org.jetbrains.annotations.NotNull;

public class ComplexPotionRecipeSerializer extends QuickRecipeSerializer<ComplexPotionRecipe> {

    @Override
    public @NotNull ComplexPotionRecipe fromJson( @NotNull JsonObject jsonObject) {
        Ingredient ingredient = RecipeUtil.ingredientFromString(jsonObject.get("ingredient"));
        String effect = jsonObject.get("effect").getAsString();
        int amplifier = jsonObject.get("amplifier").getAsInt();
        int duration = jsonObject.get("duration").getAsInt();
        boolean canAlwaysUse= jsonObject.has("can_always_use") && jsonObject.get("can_always_use").getAsBoolean();
        return new ComplexPotionRecipe(ingredient,effect,duration,amplifier,canAlwaysUse);
    }

    @Override
    public ComplexPotionRecipe fromNetwork( @NotNull FriendlyByteBuf buf) {
        Ingredient ingredient = RecipeUtil.INGREDIENT.fromNet(buf);
        String effect = buf.readUtf();
        int amplifier = buf.readInt();
        int duration = buf.readInt();
        boolean canAlwaysUse= buf.readBoolean();
        return new ComplexPotionRecipe(ingredient,effect,duration,amplifier,canAlwaysUse);
    }

    @Override
    public void toNetwork(@NotNull FriendlyByteBuf buf, @NotNull ComplexPotionRecipe recipe) {
        RecipeUtil.INGREDIENT.toNet(recipe.ingredient,buf);
        buf.writeUtf(recipe.effect);
        buf.writeInt(recipe.amplifier);
        buf.writeInt(recipe.duration);
        buf.writeBoolean(recipe.canAlwaysUse);
    }
}
