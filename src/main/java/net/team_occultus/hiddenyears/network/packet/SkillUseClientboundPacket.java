package net.team_occultus.hiddenyears.network.packet;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.team_occultus.hiddenyears.mixin_use.job.HYJobOcc;
import net.team_occultus.hiddenyears.network.HYPacketTypes;

public class SkillUseClientboundPacket implements CustomPacketPayload{
    private final int index;
    public SkillUseClientboundPacket(int index){
        this.index=index;
    }

    public int getIndex() {
        return index;
    }
    public static final StreamCodec<FriendlyByteBuf,SkillUseClientboundPacket> STREAM_CODEC;
    public static final IPayloadHandler<SkillUseClientboundPacket> HANDLER;
    static{
        STREAM_CODEC= new StreamCodec<>() {
            @Override
            public SkillUseClientboundPacket decode(FriendlyByteBuf byteBuf) {
                return new SkillUseClientboundPacket(byteBuf.readInt());
            }

            @Override
            public void encode(FriendlyByteBuf buf, SkillUseClientboundPacket packet) {
                buf.writeInt(packet.index);
            }
        };
        HANDLER= (packet, iPayloadContext) -> {
              SkillUseClientboundPacket.handle(iPayloadContext,packet);
        };
    }
    public static void handle(IPayloadContext context, SkillUseClientboundPacket packet){
        context.enqueueWork(()->{
            Player player= context.player();
            HYJobOcc occupation = (HYJobOcc)player;
            occupation.useSkill(packet.index);
        });
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return HYPacketTypes.SKILL_USE_CLIENTBOUND_PACKET_PACKET_TYPE;
    }
}
