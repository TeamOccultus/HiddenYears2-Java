package net.team_occultus.hiddenyears.job_system.job.basic.warrior;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.util.CoolingTimer;
import net.team_occultus.hiddenyears.util.SetGetter;

public class WarriorSkill1 extends HYJobSkill {
    private final CoolingTimer timer;
    private final CoolingTimer timerUse;

    public WarriorSkill1() {
        this.timer = new CoolingTimer(200);
        this.timerUse = new CoolingTimer(160);
    }

    @Override
    public void damage(ServerPlayer player, LivingEntity entity, DamageSource source, SetGetter<Float> health, int level) {
        if (!this.timerUse.use()) {
            health.set(health.get() + level * 0.6f);
        }
    }

    @Override
    public void useSkill(ServerPlayer player, int level) {
        this.timer.reset();
        this.timerUse.reset();
    }

    @Override
    public boolean canUse() {
        return this.timer.use();
    }
}
