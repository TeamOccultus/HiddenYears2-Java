package net.team_occultus.hiddenyears.job.job.travller;

import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.job.HYUpgradeNeed;

public class HYTravelerUpgradeNeed implements HYUpgradeNeed {
    @Override
    public boolean canUpgrade(ServerPlayer player) {
        JobAttachment hyPlayer = JobAttachment.get(player);
        if (hyPlayer.getCoin() >= 15) {
            hyPlayer.reduceCoin(15);
            return true;
        }
        return false;
    }
}
