package net.team_occultus.hiddenyears.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.function.IntFunction;

public record MagicSmithingTableRecipe(Type type, String lore, String base, String addition,
                                       ItemStack output) implements QuickRecipe {
    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return MagicSmithingTableRecipeSerializer.INSTANCE;
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeTypes.MAGIC_SMITHING_TABLE.get();
    }

    public enum MagicSmithingTableRecipeSerializer implements RecipeSerializer<MagicSmithingTableRecipe> {
        INSTANCE;
        public static final MapCodec<MagicSmithingTableRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Type.CODEC.fieldOf("model_type").forGetter(MagicSmithingTableRecipe::type),
                Codec.STRING.optionalFieldOf("lore", "").forGetter(MagicSmithingTableRecipe::lore),
                Codec.STRING.fieldOf("base").forGetter(MagicSmithingTableRecipe::base),
                Codec.STRING.fieldOf("addition").forGetter(MagicSmithingTableRecipe::addition),
                ItemStack.CODEC.optionalFieldOf("output", ItemStack.EMPTY).forGetter(MagicSmithingTableRecipe::output)
        ).apply(instance, MagicSmithingTableRecipe::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, MagicSmithingTableRecipe> STREAM_CODEC = StreamCodec.composite(
                Type.STREAM_CODEC, MagicSmithingTableRecipe::type,
                ByteBufCodecs.STRING_UTF8, MagicSmithingTableRecipe::lore,
                ByteBufCodecs.STRING_UTF8, MagicSmithingTableRecipe::base,
                ByteBufCodecs.STRING_UTF8, MagicSmithingTableRecipe::addition,
                ItemStack.OPTIONAL_STREAM_CODEC, MagicSmithingTableRecipe::output,
                MagicSmithingTableRecipe::new);

        @Override
        public @NotNull MapCodec<MagicSmithingTableRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, MagicSmithingTableRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }

    public enum Type implements StringRepresentable {
        ADDITIONAL, TRANSFORM; //FIXME:: To 2 standalone recipe type.
        public static final Codec<Type> CODEC = StringRepresentable.fromValues(Type::values);
        public static final IntFunction<Type> BY_ID = ByIdMap.continuous(Type::ordinal, values(), ByIdMap.OutOfBoundsStrategy.WRAP);
        public static final StreamCodec<ByteBuf, Type> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, Type::ordinal);

        @Override
        public @NotNull String getSerializedName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}
