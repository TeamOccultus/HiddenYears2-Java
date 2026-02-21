package net.team_occultus.hiddenyears.recipe.complexPotion;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipeSerializer;
import org.jetbrains.annotations.NotNull;

public class ComplexPotionRecipeSerializer implements QuickRecipeSerializer<ComplexPotionRecipe> {

    @Override
    public @NotNull ComplexPotionRecipe fromJson(@NotNull ResourceLocation id, @NotNull JsonObject jsonObject) {
        String potion = jsonObject.get("potion").getAsString();
        String effect = jsonObject.get("effect").getAsString();
        int amplifier = jsonObject.get("amplifier").getAsInt();
        int duration = jsonObject.get("duration").getAsInt();
        boolean canAlwaysUse= jsonObject.get("canAlwaysUse").getAsBoolean();
        return new ComplexPotionRecipe(id,potion,effect,duration,amplifier,canAlwaysUse);
    }

    @Override
    public ComplexPotionRecipe fromNetwork(@NotNull ResourceLocation id, @NotNull FriendlyByteBuf buf) {
        String potion = buf.readUtf();
        String effect = buf.readUtf();
        int amplifier = buf.readInt();
        int duration = buf.readInt();
        boolean canAlwaysUse= buf.readBoolean();
        return new ComplexPotionRecipe(id,potion,effect,duration,amplifier,canAlwaysUse);
    }

    @Override
    public void toNetwork(@NotNull FriendlyByteBuf buf, @NotNull ComplexPotionRecipe recipe) {
        buf.writeUtf(recipe.potion);
        buf.writeUtf(recipe.effect);
        buf.writeInt(recipe.amplifier);
        buf.writeInt(recipe.duration);
        buf.writeBoolean(recipe.canAlwaysUse);
    }
}
