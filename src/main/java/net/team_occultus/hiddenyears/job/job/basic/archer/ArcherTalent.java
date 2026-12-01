package net.team_occultus.hiddenyears.job.job.basic.archer;

import com.google.common.util.concurrent.AtomicDouble;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.job.HYJobSkill;
import net.team_occultus.hiddenyears.job.HYJobTalent;

public class ArcherTalent extends HYJobTalent {
    @Override
    public void damage(ServerPlayer player, LivingEntity entity, DamageSource source, AtomicDouble health, int level, HYJobSkill[] skills) {
        if (source.getEntity() != source.getDirectEntity()) {
            health.set(health.get() + level * 0.6f);
        }
    }


}
