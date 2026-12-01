package net.team_occultus.hiddenyears.job_system.job.basic.warrior;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.mixin_use.HYLivingEntity;
import net.team_occultus.hiddenyears.util.CoolingTimer;
import net.team_occultus.hiddenyears.util.SetGetter;

import java.util.List;

public class WarriorSkill2 extends HYJobSkill {

    private final CoolingTimer timer;
    private final CoolingTimer timerUse;

    public WarriorSkill2() {
        this.timer = new CoolingTimer(900);
        this.timerUse = new CoolingTimer(600);
    }

    @Override
    public void useSkill(ServerPlayer player, int lv) {
        this.timer.reset();
        this.timerUse.reset();
        ServerLevel level = player.serverLevel();
        List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(player.position(), 5, 1, 5));
        entities.remove(player);
        for (LivingEntity entity : entities) {
            ((HYLivingEntity) entity).defaultHurt(player.damageSources().playerAttack(player), 6f);
        }
    }

    @Override
    public boolean canUse() {
        return this.timer.use();
    }

    @Override
    public void damage(ServerPlayer player, LivingEntity livingEntity, DamageSource source, SetGetter<Float> health, int lv) {
        if (!this.timerUse.use()) {
            ServerLevel level = player.serverLevel();
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(player.position(), 8, 1, 8));
            entities.remove(player);
            for (LivingEntity entity : entities) {
                ((HYLivingEntity) entity).defaultHurt(player.damageSources().playerAttack(player), lv * 0.8f);
            }
        }
    }


}