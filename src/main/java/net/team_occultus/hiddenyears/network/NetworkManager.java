package net.team_occultus.hiddenyears.network;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.network.packet.SkillUseC2SPayload;


@EventBusSubscriber
public final class NetworkManager {
    @SubscribeEvent
    public static void registerPacket(RegisterPayloadHandlersEvent event) {
        event.registrar("1")
                .playToServer(SkillUseC2SPayload.ID, SkillUseC2SPayload.STREAM_CODEC, ServerNetworkHandler::onSkillUse);
    }
}
