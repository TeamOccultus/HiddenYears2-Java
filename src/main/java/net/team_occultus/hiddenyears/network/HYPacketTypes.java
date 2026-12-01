package net.team_occultus.hiddenyears.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.network.packet.SkillUseClientboundPacket;

import static net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;


@EventBusSubscriber(modid = HiddenYears.MOD_ID)
public class HYPacketTypes {
    public static final Type<SkillUseClientboundPacket> SKILL_USE_CLIENTBOUND_PACKET_PACKET_TYPE = registerType("skill_use");

    private static <T extends CustomPacketPayload> Type<T> registerType(String id) {
        return new Type<>(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, id));
    }

    @SubscribeEvent
    public static void registerPacket(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("3.0.0");
        registrar.playToServer(SKILL_USE_CLIENTBOUND_PACKET_PACKET_TYPE, SkillUseClientboundPacket.STREAM_CODEC, SkillUseClientboundPacket.HANDLER);
    }
}
