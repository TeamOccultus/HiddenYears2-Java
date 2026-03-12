package net.team_occultus.hiddenyears.util.recipe;

import com.google.gson.JsonElement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

public class RecipeUtil {
    public static ItemStack itemStackFromString(JsonElement element){
        CompoundTag itemTag = new CompoundTag();
        itemTag.putString("id",element.getAsString());
        itemTag.putInt("Count",1);
        return ItemStack.of(itemTag);
    }
    public static Ingredient ingredientFromString(JsonElement element){
        return Ingredient.of(itemStackFromString(element));
    }

    public static class BLOCK{
        public static Block blockFromJson(JsonElement element){
            String[] location =element.getAsString().split(":");
            return ForgeRegistries.BLOCKS.getValue(new ResourceLocation(location[0],location[1]));
        }
        public static void toNetworkBlock(Block block,FriendlyByteBuf buf){
            buf.writeUtf(ForgeRegistries.BLOCKS.getKey(block).toString());
        }
        public static Block fromNetworkBlock(FriendlyByteBuf buf){
            String[] location = buf.readUtf().split(":");
            return ForgeRegistries.BLOCKS.getValue(new ResourceLocation(location[0],location[1]));
        }
    }
}
