package net.team_occultus.hiddenyears.job_system.job.basic.pastor;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.job_system.HYJobTalent;
import net.team_occultus.hiddenyears.util.CoolingTimer;
import net.team_occultus.hiddenyears.util.SetGetter;

import java.util.Random;

public class PastorTalent extends HYJobTalent {
    private final Random random = new Random();
    public final CoolingTimer timer;

    public PastorTalent() {
        this.timer = new CoolingTimer(100);
    }

    @Override
    public void hurt(ServerPlayer player, DamageSource source, SetGetter<Float> health, int level, HYJobSkill[] skills) {
        if (!this.timer.use() && this.random.nextInt(100) % 2 == 0) {
            player.setHealth(player.getHealth() + level * 0.8f);
        }
    }


}
