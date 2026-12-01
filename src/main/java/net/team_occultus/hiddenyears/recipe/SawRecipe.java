package net.team_occultus.hiddenyears.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.team_occultus.hiddenyears.registry.HYRecipeTypes;
import net.team_occultus.hiddenyears.util.recipe.AmountData;
import net.team_occultus.hiddenyears.util.recipe.QuickRecipe;
import org.jetbrains.annotations.NotNull;

public record SawRecipe(Block block, ItemStack output, int min, int max) implements QuickRecipe {
    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return SawRecipeSerializer.INSTANCE;
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeTypes.SAW.get();
    }

    public enum SawRecipeSerializer implements RecipeSerializer<SawRecipe> {
        INSTANCE;
        public static final MapCodec<SawRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("ingredient").forGetter(SawRecipe::block),
                ItemStack.CODEC.fieldOf("output").forGetter(SawRecipe::output),
                AmountData.CODEC.fieldOf("amount").forGetter(recipe -> new AmountData(recipe.min(), recipe.max()))
        ).apply(instance, (block, output, amount) -> new SawRecipe(block, output, amount.mix(), amount.max())));
        public static final StreamCodec<RegistryFriendlyByteBuf, SawRecipe> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.registry(Registries.BLOCK), SawRecipe::block,
                ItemStack.OPTIONAL_STREAM_CODEC, SawRecipe::output,
                ByteBufCodecs.INT, SawRecipe::min,
                ByteBufCodecs.INT, SawRecipe::max,
                SawRecipe::new);

        @Override
        public @NotNull MapCodec<SawRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, SawRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
