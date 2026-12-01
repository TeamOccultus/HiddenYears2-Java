package net.team_occultus.hiddenyears.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;
import org.jetbrains.annotations.NotNull;

public record CrusherRecipe(Item ingredient, Item output, int amount) implements QuickRecipe {
    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return CrusherRecipeSerializer.INSTANCE;
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeTypes.CRUSHER.get();
    }

    public enum CrusherRecipeSerializer implements RecipeSerializer<CrusherRecipe> {
        INSTANCE;
        public static final MapCodec<CrusherRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("ingredient").forGetter(CrusherRecipe::ingredient),
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("output").forGetter(CrusherRecipe::output),
                Codec.INT.optionalFieldOf("amount", 15).forGetter(CrusherRecipe::amount)
        ).apply(instance, CrusherRecipe::new));
        public static final Codec<CrusherRecipe> CODEC = MAP_CODEC.codec();
        public static final StreamCodec<RegistryFriendlyByteBuf, CrusherRecipe> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.registry(Registries.ITEM), CrusherRecipe::ingredient,
                ByteBufCodecs.registry(Registries.ITEM), CrusherRecipe::output,
                ByteBufCodecs.INT, CrusherRecipe::amount,
                CrusherRecipe::new);

        @Override
        public @NotNull MapCodec<CrusherRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, CrusherRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
