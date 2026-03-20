package net.team_occultus.hiddenyears.util.recipe;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.*;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Stream;

public abstract class QuickRecipeSerializer<T extends Recipe<?>> implements RecipeSerializer<T> {
    public abstract @NotNull T fromJson(@NotNull JsonObject jsonObject);

    public abstract T fromNetwork(@NotNull FriendlyByteBuf buf);

    public abstract void toNetwork(@NotNull FriendlyByteBuf buf,@NotNull T recipe);
    private final MapCodec<T> CODEC;
    public MapCodec<T> codec(){
        return CODEC;
    }
    public QuickRecipeSerializer(){
        streamCodec=new StreamCodec<>() {
            @Override
            public @NotNull T decode(@NotNull RegistryFriendlyByteBuf registryFriendlyByteBuf) {
                return fromNetwork(registryFriendlyByteBuf);
            }

            @Override
            public void encode(RegistryFriendlyByteBuf o, T t) {
                QuickRecipeSerializer.this.toNetwork(o,t);
            }
        };
        this.CODEC=new MapCodec<>() {
            @Override
            public <T1> Stream<T1> keys(DynamicOps<T1> ops) {
                return Stream.of();
            }

            @Override
            public <T1> DataResult<T> decode(DynamicOps<T1> ops, MapLike<T1> input) {
                JsonOps ops2=(JsonOps) ops;
                MapLike<JsonElement> mapLike=(MapLike<JsonElement>)input;
                JsonObject jsonObject=new JsonObject();
                mapLike.entries().forEach(pair -> {
                    jsonObject.add(pair.getFirst().getAsString(),pair.getSecond());
                });
                return DataResult.success(fromJson(jsonObject));
            }

            @Override
            public <T1> RecordBuilder<T1> encode(T input, DynamicOps<T1> ops, RecordBuilder<T1> prefix) {
                return null;
            }
        };
    }
    private final StreamCodec<RegistryFriendlyByteBuf,T> streamCodec;
    public @NotNull StreamCodec<RegistryFriendlyByteBuf, T> streamCodec(){
        return streamCodec;
    }
}
