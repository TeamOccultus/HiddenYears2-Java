package net.team_occultus.hiddenyears.recipe.complexPotion;

import com.mojang.serialization.*;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.stream.Stream;

import static net.minecraft.core.registries.BuiltInRegistries.ITEM;

public class ComplexPotionRecipeSerializer implements RecipeSerializer<ComplexPotionRecipe> {
    public static final MapCodec<ComplexPotionRecipe> MAP_CODEC = new MapCodec<>() {
        @Override
        public <T> Stream<T> keys(DynamicOps<T> dynamicOps) {
            return Stream.of(dynamicOps.createString("ingredient"),
                    dynamicOps.createString("effect"),
                    dynamicOps.createString("amplifier"),
                    dynamicOps.createString("duraction"),
                    dynamicOps.createString("can_always_use"));
        }

        @Override
        public <T> DataResult<ComplexPotionRecipe> decode(DynamicOps<T> ops, MapLike<T> mapLike) {
            DataResult<Boolean> canAlwaysUse1 = ops.getBooleanValue(mapLike.get("can_always_use"));
            boolean canAlwaysUse = false;
            Item ingredient = ITEM.get(ResourceLocation.parse(ops.getStringValue(mapLike.get("ingredient")).getOrThrow()));
            String effect = ops.getStringValue(mapLike.get("effect")).getOrThrow();
            int amplifier = ops.getNumberValue(mapLike.get("amplifier")).getOrThrow().intValue();
            int duration = ops.getNumberValue(mapLike.get("duration")).getOrThrow().intValue();
            if (canAlwaysUse1.isSuccess()) {
                canAlwaysUse = canAlwaysUse1.getOrThrow();
            }
            return DataResult.success(new ComplexPotionRecipe(ingredient, effect, duration, amplifier, canAlwaysUse));
        }

        @Override
        public <T> RecordBuilder<T> encode(ComplexPotionRecipe recipe, DynamicOps<T> ops, RecordBuilder<T> recordBuilder) {
            recordBuilder.add("amplifier", ops.createNumeric(recipe.amplifier()));
            recordBuilder.add("duration", ops.createNumeric(recipe.duration()));
            recordBuilder.add("effect", ops.createString("effect"));
            recordBuilder.add("can_always_use", ops.createBoolean(recipe.canAlwaysUse()));
            recordBuilder.add("ingredient", ops.createString(ITEM.getKey(recipe.ingredient()).toString()));
            return recordBuilder;
        }
    };
    public static final Codec<ComplexPotionRecipe> CODEC = MAP_CODEC.codec();

    @Override
    public MapCodec<ComplexPotionRecipe> codec() {
        return MAP_CODEC;
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, ComplexPotionRecipe> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public ComplexPotionRecipe decode(RegistryFriendlyByteBuf buf) {
            Item ingredient = ITEM.get(ResourceLocation.parse(buf.readUtf()));
            String effect = buf.readUtf();
            int amplifier = buf.readInt();
            int duration = buf.readInt();
            boolean canAlwaysUse = buf.readBoolean();
            return new ComplexPotionRecipe(ingredient, effect, duration, amplifier, canAlwaysUse);
        }

        @Override
        public void encode(RegistryFriendlyByteBuf buf, ComplexPotionRecipe recipe) {
            buf.writeUtf(ITEM.getKey(recipe.ingredient()).toString());
            buf.writeUtf(recipe.effect());
            buf.writeInt(recipe.amplifier());
            buf.writeInt(recipe.duration());
            buf.writeBoolean(recipe.canAlwaysUse());
        }
    };

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, ComplexPotionRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
