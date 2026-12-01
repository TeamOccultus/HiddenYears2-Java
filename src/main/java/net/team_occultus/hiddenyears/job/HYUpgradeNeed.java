package net.team_occultus.hiddenyears.job;

import net.minecraft.server.level.ServerPlayer;

public interface HYUpgradeNeed {
    boolean canUpgrade(ServerPlayer player);

    default void maxLevelEvent(ServerPlayer player) {

    }
}
