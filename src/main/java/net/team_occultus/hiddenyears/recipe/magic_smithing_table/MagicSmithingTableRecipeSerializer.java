package net.team_occultus.hiddenyears.recipe.magic_smithing_table;

import com.mojang.serialization.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.stream.Stream;

public class MagicSmithingTableRecipeSerializer implements RecipeSerializer<MagicSmithingTableRecipe> {

    public static final MapCodec<MagicSmithingTableRecipe> MAP_CODEC = new MapCodec<>() {
        @Override
        public <T> Stream<T> keys(DynamicOps<T> ops) {
            return Stream.of(
                    ops.createString("model_type"),
                    ops.createString("lore"),
                    ops.createString("base"),
                    ops.createString("addition"),
                    ops.createString("output")
            );
        }

        @Override
        public <T> DataResult<MagicSmithingTableRecipe> decode(DynamicOps<T> ops, MapLike<T> input) {
            MagicSmithingTableRecipe.Type type = MagicSmithingTableRecipe.Type.valueOf2(ops.getStringValue(input.get("model_type")).getOrThrow());
            DataResult<String> lore1 = ops.getStringValue(input.get("lore"));
            String lore = "";
            if (lore1.isSuccess()) {
                lore = lore1.getOrThrow();
            }
            String base = ops.getStringValue(input.get("base")).getOrThrow();
            String addition = ops.getStringValue(input.get("addition")).getOrThrow();
            ItemStack output = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(ops.getStringValue(input.get("output")).getOrThrow())));
            return DataResult.success(new MagicSmithingTableRecipe(type, lore, base, addition, output));
        }

        @Override
        public <T> RecordBuilder<T> encode(MagicSmithingTableRecipe input, DynamicOps<T> ops, RecordBuilder<T> prefix) {
            prefix.add("model_type", ops.createString(input.type().toString()));
            prefix.add("lore", ops.createString(input.lore()));
            prefix.add("base", ops.createString(input.base()));
            prefix.add("addition", ops.createString(input.addition()));
            prefix.add("output", ops.createString(BuiltInRegistries.ITEM.getKey(input.output().getItem()).toString()));
            return prefix;
        }
    };


    @Override
    public MapCodec<MagicSmithingTableRecipe> codec() {
        return MAP_CODEC;
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, MagicSmithingTableRecipe> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public MagicSmithingTableRecipe decode(RegistryFriendlyByteBuf buf) {
            return new MagicSmithingTableRecipe(
                    buf.readEnum(MagicSmithingTableRecipe.Type.class), buf.readUtf(), buf.readUtf(),
                    buf.readUtf(), !buf.readBoolean() ? ItemStack.STREAM_CODEC.decode(buf) : ItemStack.EMPTY);
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buf, MagicSmithingTableRecipe recipe) {
            buf.writeEnum(recipe.type());
            buf.writeUtf(recipe.lore());
            buf.writeUtf(recipe.base());
            buf.writeUtf(recipe.addition());
            boolean empty = recipe.output().isEmpty();
            buf.writeBoolean(empty);
            if (!empty) ItemStack.STREAM_CODEC.encode(buf, recipe.output());
        }
    };

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, MagicSmithingTableRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
