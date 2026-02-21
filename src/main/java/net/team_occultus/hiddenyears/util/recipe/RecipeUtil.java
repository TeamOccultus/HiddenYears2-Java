package net.team_occultus.hiddenyears.util.recipe;

import com.google.gson.JsonElement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class RecipeUtil {
    public static ItemStack itemStackFromString(JsonElement element){
        CompoundTag itemTag = new CompoundTag();
        itemTag.putString("item",element.getAsString());
        return ItemStack.of(itemTag);
    }
    public static Ingredient ingredientFromString(JsonElement element){
        return Ingredient.of(itemStackFromString(element));
    }
}
