package net.team_occultus.hiddenyears.util.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record AmountData(int min, int max) {
    public static final Codec<AmountData> CODEC = RecordCodecBuilder.<AmountData>create(i -> i.group(
            Codec.INT.fieldOf("min").forGetter(AmountData::min),
            Codec.INT.fieldOf("max").forGetter(AmountData::max)
    ).apply(i, AmountData::new)).validate(a -> a.min <= a.max ? DataResult.success(a) : DataResult.error(() -> "AmountData should be min <"));
    public static final StreamCodec<ByteBuf, AmountData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, AmountData::min,
            ByteBufCodecs.INT, AmountData::max,
            AmountData::new
    );
}
