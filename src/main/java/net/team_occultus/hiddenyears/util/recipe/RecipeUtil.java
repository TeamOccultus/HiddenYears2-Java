package net.team_occultus.hiddenyears.util.recipe;

import com.google.gson.JsonElement;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public class RecipeUtil {
    public static ItemStack itemStackFromString(JsonElement element) {
        return new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(element.getAsString())));
    }

    public static Ingredient ingredientFromString(JsonElement element) {
        return Ingredient.of(itemStackFromString(element));
    }

    public static final class ITEM {
        public static void toNet(ItemStack item, FriendlyByteBuf buf) {
            buf.writeUtf(BuiltInRegistries.ITEM.getKey(item.getItem()).toString());
        }

        public static ItemStack fromNet(FriendlyByteBuf buf) {
            return new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(buf.readUtf())));
        }
    }

    public static final class INGREDIENT {
        public static void toNet(Ingredient ingredient, FriendlyByteBuf buf) {
            buf.writeUtf(BuiltInRegistries.ITEM.getKey(ingredient.getItems()[0].getItem()).toString());
        }

        public static Ingredient fromNet(FriendlyByteBuf buf) {
            return Ingredient.of(new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(buf.readUtf()))));
        }
    }

    public static final class BLOCK {
        public static Block blockFromJson(JsonElement element) {
            String[] location = element.getAsString().split(":");
            return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(location[0], location[1]));
        }

        public static void toNetworkBlock(Block block, FriendlyByteBuf buf) {
            buf.writeUtf(BuiltInRegistries.BLOCK.getKey(block).toString());
        }

        public static Block fromNetworkBlock(FriendlyByteBuf buf) {
            String[] location = buf.readUtf().split(":");
            return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(location[0], location[1]));
        }
    }
}
