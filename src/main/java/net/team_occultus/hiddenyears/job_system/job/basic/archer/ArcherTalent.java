package net.team_occultus.hiddenyears.job_system.job.basic.archer;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.job_system.HYJobTalent;
import net.team_occultus.hiddenyears.util.SetGetter;

public class ArcherTalent extends HYJobTalent {
    @Override
    public void damage(ServerPlayer player, LivingEntity entity, DamageSource source, SetGetter<Float> health, int level, HYJobSkill[] skills) {
        if (source.getEntity() != source.getDirectEntity()) {
            health.set(health.get() + level * 0.6f);
        }
    }


}
