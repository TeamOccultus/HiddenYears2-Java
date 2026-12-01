package net.team_occultus.hiddenyears.job_system.job.basic.archer;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.util.CoolingTimer;
import net.team_occultus.hiddenyears.util.SetGetter;

public class ArcherSkill2 extends HYJobSkill {

    private final CoolingTimer timer;

    public ArcherSkill2() {
        this.timer = new CoolingTimer(240);
    }

    @Override
    public void useSkill(ServerPlayer player, int lv) {
        this.timer.reset();
        this.use = true;

    }

    @Override
    public boolean canUse() {
        return this.timer.use();
    }

    private boolean use = false;

    @Override
    public void damage(ServerPlayer player, LivingEntity livingEntity, DamageSource source, SetGetter<Float> health, int lv) {
        if (this.use && source.getDirectEntity() != source.getEntity()) {
            livingEntity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 160, 2));
            health.set(health.get() + lv * 1.8f);
            this.use = false;
        }
    }


}