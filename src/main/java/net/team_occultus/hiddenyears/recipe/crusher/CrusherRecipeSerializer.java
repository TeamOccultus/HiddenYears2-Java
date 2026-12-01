package net.team_occultus.hiddenyears.recipe.crusher;

import com.mojang.serialization.*;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Stream;

import static net.minecraft.core.registries.BuiltInRegistries.ITEM;

public class CrusherRecipeSerializer implements RecipeSerializer<CrusherRecipe> {

    public static final MapCodec<CrusherRecipe> MAP_CODEC = new MapCodec<>() {

        @Override
        public <T> Stream<T> keys(DynamicOps<T> ops) {
            return Stream.of(
                    ops.createString("amount"),
                    ops.createString("ingredient"),
                    ops.createString("output")
            );
        }

        @Override
        public <T> DataResult<CrusherRecipe> decode(DynamicOps<T> ops, MapLike<T> input) {
            int amount = ops.getNumberValue(input.get("amount"), 15).intValue();
            Item ingredient = ITEM.get(ResourceLocation.parse(ops.getStringValue(input.get("ingredient")).getOrThrow()));
            Item output = ITEM.get(ResourceLocation.parse(ops.getStringValue(input.get("output")).getOrThrow()));
            return DataResult.success(new CrusherRecipe(ingredient, output, amount));
        }

        @Override
        public <T> RecordBuilder<T> encode(CrusherRecipe input, DynamicOps<T> ops, RecordBuilder<T> prefix) {
            prefix.add(ops.createString("amount"), ops.createNumeric(input.amount()));
            prefix.add(ops.createString("ingredient"), ops.createString(ITEM.getKey(input.ingredient()).toString()));
            prefix.add(ops.createString("output"), ops.createString(ITEM.getKey(input.output()).toString()));
            return prefix;
        }
    };

    public static final Codec<CrusherRecipe> CODEC = MAP_CODEC.codec();

    @Override
    public @NotNull MapCodec<CrusherRecipe> codec() {
        return MAP_CODEC;
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, CrusherRecipe> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public @NotNull CrusherRecipe decode(@NotNull RegistryFriendlyByteBuf buf) {
            Item ingredient = ITEM.get(buf.readResourceLocation());
            Item output = ITEM.get(buf.readResourceLocation());
            int amount = buf.readInt();
            return new CrusherRecipe(ingredient, output, amount);
        }

        @Override
        public void encode(@NotNull RegistryFriendlyByteBuf buf, CrusherRecipe recipe) {
            buf.writeResourceLocation(ITEM.getKey(recipe.ingredient()));
            buf.writeResourceLocation(ITEM.getKey(recipe.output()));
            buf.writeInt(recipe.amount());
        }
    };

    @Override
    public @NotNull StreamCodec<RegistryFriendlyByteBuf, CrusherRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
