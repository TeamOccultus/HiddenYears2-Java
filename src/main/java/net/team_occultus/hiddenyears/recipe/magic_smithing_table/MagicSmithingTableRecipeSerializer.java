package net.team_occultus.hiddenyears.recipe.magic_smithing_table;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipeSerializer;
import net.team_occultus.hiddenyears.util.recipe.RecipeUtil;
import org.jetbrains.annotations.NotNull;

public class MagicSmithingTableRecipeSerializer extends QuickRecipeSerializer<MagicSmithingTableRecipe> {
    @Override
    public @NotNull MagicSmithingTableRecipe fromJson(@NotNull JsonObject jsonObject) {
            return new MagicSmithingTableRecipe(
                    MagicSmithingTableRecipe.Type.valueOf2(jsonObject.get("model_type").getAsString()),
                    jsonObject.has("lore")?jsonObject.get("lore").getAsString():"",
                    jsonObject.get("base").getAsString(),
                    jsonObject.get("addition").getAsString(),
                    RecipeUtil.itemStackFromString(jsonObject.get("output")));
    }

    @Override
    public MagicSmithingTableRecipe fromNetwork( @NotNull FriendlyByteBuf buf) {
        return new MagicSmithingTableRecipe(buf.readEnum(MagicSmithingTableRecipe.Type.class),buf.readUtf(),buf.readUtf(),buf.readUtf(), RecipeUtil.ITEM.fromNet(buf));
    }

    @Override
    public void toNetwork(@NotNull FriendlyByteBuf buf, @NotNull MagicSmithingTableRecipe recipe) {
        buf.writeEnum(recipe.type());
        buf.writeUtf(recipe.lore());
        buf.writeUtf(recipe.base());
        buf.writeUtf(recipe.addition());
        RecipeUtil.ITEM.toNet(recipe.output(),buf);

    }
}
