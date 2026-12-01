package net.team_occultus.hiddenyears.job_system.job.basic.archer;

import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.util.CoolingTimer;

public class ArcherSkill1 extends HYJobSkill {
    private final CoolingTimer timer;

    public ArcherSkill1() {
        this.timer = new CoolingTimer(200);
    }

    @Override
    public void useSkill(ServerPlayer player, int level) {
        this.timer.reset();
        player.setHealth(player.getHealth() + level * 1.2f);
    }

    @Override
    public boolean canUse() {
        return this.timer.use();
    }
}
