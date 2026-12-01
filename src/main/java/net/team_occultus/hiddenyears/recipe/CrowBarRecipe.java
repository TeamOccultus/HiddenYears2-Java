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

public record CrowBarRecipe(Block block, ItemStack output, int min, int max) implements QuickRecipe {
    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return CrowBarRecipeSerializer.INSTANCE;
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return HYRecipeTypes.CROWBAR.get();
    }

    public enum CrowBarRecipeSerializer implements RecipeSerializer<CrowBarRecipe> {
        INSTANCE;
        public static final MapCodec<CrowBarRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("ingredient").forGetter(CrowBarRecipe::block),
                ItemStack.CODEC.fieldOf("output").forGetter(CrowBarRecipe::output),
                AmountData.CODEC.fieldOf("amount").forGetter(recipe -> new AmountData(recipe.min(), recipe.max()))
        ).apply(instance, (block, output, amount) -> new CrowBarRecipe(block, output, amount.mix(), amount.max())));
        public static final StreamCodec<RegistryFriendlyByteBuf, CrowBarRecipe> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.registry(Registries.BLOCK), CrowBarRecipe::block,
                ItemStack.OPTIONAL_STREAM_CODEC, CrowBarRecipe::output,
                ByteBufCodecs.INT, CrowBarRecipe::min,
                ByteBufCodecs.INT, CrowBarRecipe::max,
                CrowBarRecipe::new);

        @Override
        public @NotNull MapCodec<CrowBarRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, CrowBarRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
