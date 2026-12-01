package net.team_occultus.hiddenyears.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffectInstance;

import java.util.ArrayList;
import java.util.List;

public record ComplexPotionData(List<MobEffectInstance> effects) {
    public static final Codec<ComplexPotionData> CODEC = RecordCodecBuilder.create(i -> i.group(
            MobEffectInstance.CODEC.listOf().fieldOf("effects").forGetter(ComplexPotionData::effects)
    ).apply(i, ComplexPotionData::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ComplexPotionData> STREAM_CODEC = StreamCodec.composite(
            MobEffectInstance.STREAM_CODEC.apply(ByteBufCodecs.list()), ComplexPotionData::effects,
            ComplexPotionData::new
    );

    public ComplexPotionData() {
        this(new ArrayList<>());
    }

    public ComplexPotionData(List<MobEffectInstance> effects) {
        this.effects = new ArrayList<>(effects);
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof ComplexPotionData(List<MobEffectInstance> effects) && this.effects.equals(effects);
    }
}
