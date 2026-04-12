package net.team_occultus.hiddenyears.recipe.magic_smithing_table;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeSerializer;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;

public record MagicSmithingTableRecipe(Type type, String lore, String base, String addition, ItemStack output) implements QuickRecipe {
    public enum Type{ADDTIONAL,TRANSFROM;
        public static Type valueOf2(String value){
            return switch (value) {
                case "addtional" -> Type.ADDTIONAL;
                case "transform" -> Type.TRANSFROM;
                default -> null;
            };
        }
        @Override
        public String toString(){
            return switch (this) {
                case Type.ADDTIONAL -> "addtional";
                case Type.TRANSFROM -> "transform";
            };
        }

    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializer.MagicSmithingTableRecipeSerializer.get();
    }

    @Override
    public RecipeType<?> getType() {
        return HYRecipeType.MagicSmithingTableRecipeType.get();
    }
}
