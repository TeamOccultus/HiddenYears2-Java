package net.team_occultus.hiddenyears.job.job.basic.warrior;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.job.HYUpgradeNeed;
import net.team_occultus.hiddenyears.registry.HYItems;

public class WarriorNeed implements HYUpgradeNeed {
    @Override
    public boolean canUpgrade(ServerPlayer player) {
        JobAttachment hyPlayer = JobAttachment.get(player);
        if (hyPlayer.getCoin() >= 1000) {
            hyPlayer.reduceCoin(1000);
            return true;
        }
        return false;
    }

    @Override
    public void maxLevelEvent(ServerPlayer player) {
        player.addItem(new ItemStack(HYItems.WARRIOR_GEM_ITEM.get()));
    }
}
