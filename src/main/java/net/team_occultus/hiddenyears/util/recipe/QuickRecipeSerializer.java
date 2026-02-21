package net.team_occultus.hiddenyears.util.recipe;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;

public interface QuickRecipeSerializer<T extends Recipe<?>> extends RecipeSerializer<T> {
    @NotNull T fromJson(@NotNull ResourceLocation id,@NotNull JsonObject jsonObject);

    T fromNetwork(@NotNull ResourceLocation id,@NotNull FriendlyByteBuf buf);

    void toNetwork(@NotNull FriendlyByteBuf buf,@NotNull T recipe);
}
