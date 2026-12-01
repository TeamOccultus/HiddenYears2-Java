package net.team_occultus.hiddenyears.recipe.hammer;

import com.mojang.serialization.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.team_occultus.hiddenyears.util.recipe.AmountData;

import java.util.stream.Stream;

public class HammerRecipeSerializer implements RecipeSerializer<HammerRecipe> {
    public static final MapCodec<HammerRecipe> MAP_CODEC = new MapCodec<>() {
        @Override
        public <T> Stream<T> keys(DynamicOps<T> ops) {
            return Stream.of(
                    ops.createString("amount"),
                    ops.createString("ingredient"),
                    ops.createString("output")
            );
        }

        @Override
        public <T> DataResult<HammerRecipe> decode(DynamicOps<T> ops, MapLike<T> input) {
            AmountData amount = AmountData.CODEC.decode(ops, input.get("amount")).getOrThrow().getFirst();
            Ingredient ingredient = Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.parse(ops.getStringValue(input.get("ingredient")).getOrThrow())));
            ItemStack output = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(ops.getStringValue(input.get("output")).getOrThrow())));
            return DataResult.success(new HammerRecipe(ingredient, output, amount.mix(), amount.max()));
        }

        @Override
        public <T> RecordBuilder<T> encode(HammerRecipe input, DynamicOps<T> ops, RecordBuilder<T> prefix) {
            prefix.add(ops.createString("amount"), AmountData.CODEC.encodeStart(ops, new AmountData(input.min(), input.max())));
            prefix.add(ops.createString("ingredient"), ops.createString(BuiltInRegistries.ITEM.getKey(input.ingredient().getItems()[0].getItem()).toString()));
            prefix.add(ops.createString("output"), ops.createString(BuiltInRegistries.ITEM.getKey(input.output().getItem()).toString()));
            return prefix;
        }
    };

    @Override
    public MapCodec<HammerRecipe> codec() {
        return MAP_CODEC;
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, HammerRecipe> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public HammerRecipe decode(RegistryFriendlyByteBuf buf) {
            Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
            boolean empty = buf.readBoolean();
            ItemStack output = ItemStack.EMPTY;
            if (!empty) output = ItemStack.STREAM_CODEC.decode(buf);
            int min = buf.readInt(), max = buf.readInt();
            return new HammerRecipe(ingredient, output, min, max);
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buf, HammerRecipe recipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.ingredient());
            buf.writeBoolean(recipe.output().isEmpty());
            if (!recipe.output().isEmpty()) ItemStack.STREAM_CODEC.encode(buf, recipe.output());
            buf.writeInt(recipe.min());
            buf.writeInt(recipe.max());
        }
    };

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, HammerRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
