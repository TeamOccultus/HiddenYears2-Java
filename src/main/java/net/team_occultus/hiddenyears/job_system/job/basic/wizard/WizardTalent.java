package net.team_occultus.hiddenyears.job_system.job.basic.wizard;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.job_system.HYJobTalent;
import net.team_occultus.hiddenyears.util.SetGetter;

public class WizardTalent extends HYJobTalent {
    @Override
    public void hurt(ServerPlayer player, DamageSource source, SetGetter<Float> health, int level, HYJobSkill[] skills) {

    }

    @Override
    public void damage(ServerPlayer player, LivingEntity entity, DamageSource source, SetGetter<Float> health, int level, HYJobSkill[] skills) {
        if (source.is(DamageTypes.MAGIC)) {
            health.set(health.get() + level * 0.6f);
        }
    }
}
