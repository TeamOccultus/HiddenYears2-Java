package net.team_occultus.hiddenyears.util.recipe;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapLike;

import java.util.Map;

//FIXME::
public record AmountData(int mix, int max) {
    public static final Codec<AmountData> CODEC = new Codec<>() {

        @Override
        public <T> DataResult<T> encode(AmountData amountData, DynamicOps<T> ops, T t) {
            T amount = ops.createMap(Map.of(
                    ops.createString("min"), ops.createInt(amountData.mix),
                    ops.createString("max"), ops.createInt(amountData.max)));
            return DataResult.success(amount);
        }

        @Override
        public <T> DataResult<Pair<AmountData, T>> decode(DynamicOps<T> dynamicOps, T t) {
            MapLike<T> map = dynamicOps.getMap(t).getOrThrow();
            int max = dynamicOps.getNumberValue(map.get(dynamicOps.createString("max"))).getOrThrow().intValue();
            int min = dynamicOps.getNumberValue(map.get(dynamicOps.createString("min"))).getOrThrow().intValue();
            return DataResult.success(new Pair<>(new AmountData(min, max), t));
        }
    };
}
