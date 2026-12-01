package net.team_occultus.hiddenyears.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.team_occultus.hiddenyears.HiddenYears;
import org.jetbrains.annotations.NotNull;

public record SkillUseC2SPayload(int index) implements CustomPacketPayload {
    public static final Type<SkillUseC2SPayload> ID = new Type<>(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "skill_use"));
    public static final StreamCodec<FriendlyByteBuf, SkillUseC2SPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, SkillUseC2SPayload::index,
            SkillUseC2SPayload::new
    );

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
