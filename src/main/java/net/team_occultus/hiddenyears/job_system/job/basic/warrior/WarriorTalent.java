package net.team_occultus.hiddenyears.job_system.job.basic.warrior;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.job_system.HYJobTalent;
import net.team_occultus.hiddenyears.util.SetGetter;

import java.util.Random;

public class WarriorTalent extends HYJobTalent {
    private static final Random random = new Random();

    @Override
    public void hurt(ServerPlayer player, DamageSource source, SetGetter<Float> health, int level, HYJobSkill[] skills) {

    }

    @Override
    public void damage(ServerPlayer player, LivingEntity entity, DamageSource source, SetGetter<Float> health, int level, HYJobSkill[] skills) {
        if (source.getDirectEntity() == source.getEntity() && random.nextInt(10) == 5) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 3));
        }
    }


}
