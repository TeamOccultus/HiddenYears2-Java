package net.team_occultus.hiddenyears.job_system.job.travller;

import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.job_system.HYUpgradeNeed;
import net.team_occultus.hiddenyears.mixin_use.HYServerPlayer;

public class HYTravelerUpgradeNeed implements HYUpgradeNeed {
    @Override
    public boolean canUpgrade(ServerPlayer player) {
        HYServerPlayer hyPlayer = (HYServerPlayer) player;
        if (hyPlayer.getCoin() >= 15) {
            hyPlayer.reduceCoin(15);
            return true;
        }
        return false;
    }
}
