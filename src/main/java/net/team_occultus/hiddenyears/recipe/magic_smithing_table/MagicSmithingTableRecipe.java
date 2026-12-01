package net.team_occultus.hiddenyears.recipe.magic_smithing_table;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.registry.HYRecipeSerializers;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;

public record MagicSmithingTableRecipe(Type type, String lore, String base, String addition,
                                       ItemStack output) implements QuickRecipe {
    public enum Type {
        ADDTIONAL, TRANSFROM;

        public static Type valueOf2(String value) {
            return switch (value) {
                case "addtional" -> ADDTIONAL;
                case "transform" -> TRANSFROM;
                default -> null;
            };
        }

        @Override
        public String toString() {
            return switch (this) {
                case ADDTIONAL -> "addtional";
                case TRANSFROM -> "transform";
            };
        }

    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return HYRecipeSerializers.MAGIC_SMITHING_TABLE.get();
    }

    @Override
    public RecipeType<?> getType() {
        return HYRecipeTypes.MAGIC_SMITHING_TABLE.get();
    }
}
