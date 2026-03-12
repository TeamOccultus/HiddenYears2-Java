package net.team_occultus.hiddenyears.recipe.magic_smithing_table;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipeSerializer;
import net.team_occultus.hiddenyears.util.recipe.RecipeUtil;
import org.jetbrains.annotations.NotNull;

public class MagicSmithingTableRecipeSerializer implements QuickRecipeSerializer<MagicSmithingTableRecipe> {
    @Override
    public @NotNull MagicSmithingTableRecipe fromJson(@NotNull ResourceLocation id, @NotNull JsonObject jsonObject) {
            return new MagicSmithingTableRecipe(id,
                    MagicSmithingTableRecipe.Type.valueOf2(jsonObject.get("model_type").getAsString()),
                    jsonObject.has("lore")?jsonObject.get("lore").getAsString():"",
                    jsonObject.get("base").getAsString(),
                    jsonObject.get("addition").getAsString(),
                    RecipeUtil.itemStackFromString(jsonObject.get("output")));
    }

    @Override
    public MagicSmithingTableRecipe fromNetwork(@NotNull ResourceLocation id, @NotNull FriendlyByteBuf buf) {
        return new MagicSmithingTableRecipe(id,buf.readEnum(MagicSmithingTableRecipe.Type.class),buf.readUtf(),buf.readUtf(),buf.readUtf(),buf.readItem());
    }

    @Override
    public void toNetwork(@NotNull FriendlyByteBuf buf, @NotNull MagicSmithingTableRecipe recipe) {
        buf.writeEnum(recipe.type());
        buf.writeUtf(recipe.lore());
        buf.writeUtf(recipe.base());
        buf.writeUtf(recipe.addition());
        buf.writeItem(recipe.output());

    }
}
