package net.team_occultus.hiddenyears.recipe.saw;

import com.mojang.serialization.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.Block;
import net.team_occultus.hiddenyears.util.recipe.AmountData;
import net.team_occultus.hiddenyears.util.recipe.RecipeUtil;

import java.util.stream.Stream;

public class SawRecipeSerializer implements RecipeSerializer<SawRecipe> {

    public static final MapCodec<SawRecipe> MAP_CODEC = new MapCodec<>() {
        @Override
        public <T> Stream<T> keys(DynamicOps<T> ops) {
            return Stream.of(
                    ops.createString("amount"),
                    ops.createString("ingredient"),
                    ops.createString("output")
            );
        }

        @Override
        public <T> DataResult<SawRecipe> decode(DynamicOps<T> ops, MapLike<T> input) {
            AmountData amount = AmountData.CODEC.decode(ops, input.get("amount")).getOrThrow().getFirst();
            Block ingredient = BuiltInRegistries.BLOCK.get(ResourceLocation.parse(ops.getStringValue(input.get("ingredient")).getOrThrow()));
            ItemStack item = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(ops.getStringValue(input.get("output")).getOrThrow())));
            return DataResult.success(new SawRecipe(ingredient, item, amount.mix(), amount.max()));
        }

        @Override
        public <T> RecordBuilder<T> encode(SawRecipe input, DynamicOps<T> ops, RecordBuilder<T> prefix) {
            prefix.add(ops.createString("amount"), AmountData.CODEC.encodeStart(ops, new AmountData(input.min(), input.max())));
            prefix.add(ops.createString("ingredient"), ops.createString(BuiltInRegistries.BLOCK.getKey(input.block()).toString()));
            prefix.add(ops.createString("output"), ops.createString(BuiltInRegistries.ITEM.getKey(input.output().getItem()).toString()));
            return prefix;
        }
    };

    @Override
    public MapCodec<SawRecipe> codec() {
        return MAP_CODEC;
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, SawRecipe> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public SawRecipe decode(RegistryFriendlyByteBuf buf) {
            Block block = RecipeUtil.BLOCK.fromNetworkBlock(buf);
            ItemStack output = !buf.readBoolean() ? ItemStack.STREAM_CODEC.decode(buf) : ItemStack.EMPTY;
            int min = buf.readInt(), max = buf.readInt();
            return new SawRecipe(block, output, min, max);
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buf, SawRecipe recipe) {
            RecipeUtil.BLOCK.toNetworkBlock(recipe.block(), buf);
            boolean empty = recipe.output().isEmpty();
            buf.writeBoolean(empty);
            if (!empty) ItemStack.STREAM_CODEC.encode(buf, recipe.output());
            buf.writeInt(recipe.min());
            buf.writeInt(recipe.max());
        }
    };

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, SawRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
