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

public record ComplexPotionRecipe(Item ingredient, String effect, int duration, int amplifier,
                                  boolean canAlwaysUse) implements QuickRecipe {
    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return ComplexPotionRecipeSerializer.INSTANCE;
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeTypes.COMPLEX_POTION.get();
    }

    public enum ComplexPotionRecipeSerializer implements RecipeSerializer<ComplexPotionRecipe> {
        INSTANCE;
        public static final MapCodec<ComplexPotionRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("ingredient").forGetter(ComplexPotionRecipe::ingredient),
                Codec.STRING.fieldOf("effect").forGetter(ComplexPotionRecipe::effect),
                Codec.INT.fieldOf("duration").forGetter(ComplexPotionRecipe::duration),
                Codec.INT.fieldOf("amplifier").forGetter(ComplexPotionRecipe::amplifier),
                Codec.BOOL.optionalFieldOf("can_always_use", false).forGetter(ComplexPotionRecipe::canAlwaysUse)
        ).apply(instance, ComplexPotionRecipe::new));
        public static final Codec<ComplexPotionRecipe> CODEC = MAP_CODEC.codec();
        public static final StreamCodec<RegistryFriendlyByteBuf, ComplexPotionRecipe> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.registry(Registries.ITEM), ComplexPotionRecipe::ingredient,
                ByteBufCodecs.STRING_UTF8, ComplexPotionRecipe::effect,
                ByteBufCodecs.INT, ComplexPotionRecipe::duration,
                ByteBufCodecs.INT, ComplexPotionRecipe::amplifier,
                ByteBufCodecs.BOOL, ComplexPotionRecipe::canAlwaysUse,
                ComplexPotionRecipe::new);

        @Override
        public @NotNull MapCodec<ComplexPotionRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, ComplexPotionRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
