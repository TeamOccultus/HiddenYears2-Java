package net.team_occultus.hiddenyears.job_system.job.basic.warrior;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.team_occultus.hiddenyears.job_system.HYUpgradeNeed;
import net.team_occultus.hiddenyears.mixin_use.HYServerPlayer;
import net.team_occultus.hiddenyears.register.item.HYTreasureItems;

public class WarriorNeed implements HYUpgradeNeed {
    @Override
    public boolean canUpgrade(ServerPlayer player) {
        HYServerPlayer hyPlayer=(HYServerPlayer)player;
        if(hyPlayer.getCoin()>=1000){
            hyPlayer.reduceCoin(1000);
            return true;
        }
        return false;
    }
    @Override
    public void maxLevelEvent(ServerPlayer player){
        player.addItem(new ItemStack(HYTreasureItems.WarriorGemItem.get()));
    }
}
