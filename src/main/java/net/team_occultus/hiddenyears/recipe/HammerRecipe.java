package net.team_occultus.hiddenyears.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import net.team_occultus.hiddenyears.util.recipe.AmountData;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;
import org.jetbrains.annotations.NotNull;

public record HammerRecipe(Ingredient ingredient, ItemStack output, int min, int max) implements QuickRecipe {
    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return HammerRecipeSerializer.INSTANCE;
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeTypes.HAMMER.get();
    }

    public enum HammerRecipeSerializer implements RecipeSerializer<HammerRecipe> {
        INSTANCE;
        public static final MapCodec<HammerRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(HammerRecipe::ingredient),
                ItemStack.CODEC.fieldOf("output").forGetter(HammerRecipe::output),
                AmountData.CODEC.fieldOf("amount").forGetter(recipe -> new AmountData(recipe.min(), recipe.max()))
        ).apply(instance, (ingredient, output, amount) -> new HammerRecipe(ingredient, output, amount.mix(), amount.max())));
        public static final StreamCodec<RegistryFriendlyByteBuf, HammerRecipe> STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, HammerRecipe::ingredient,
                ItemStack.OPTIONAL_STREAM_CODEC, HammerRecipe::output,
                ByteBufCodecs.INT, HammerRecipe::min,
                ByteBufCodecs.INT, HammerRecipe::max,
                HammerRecipe::new);

        @Override
        public @NotNull MapCodec<HammerRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, HammerRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
