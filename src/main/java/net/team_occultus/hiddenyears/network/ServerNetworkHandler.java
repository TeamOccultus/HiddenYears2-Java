package net.team_occultus.hiddenyears.network;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.network.packet.SkillUseC2SPayload;

public final class ServerNetworkHandler {
    public static void onSkillUse(SkillUseC2SPayload packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                JobAttachment.get(player).useSkill(player, packet.index());
            }
        });
    }
}
