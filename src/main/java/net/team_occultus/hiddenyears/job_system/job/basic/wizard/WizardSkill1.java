package net.team_occultus.hiddenyears.job_system.job.basic.wizard;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.mixin_use.HYLivingEntity;
import net.team_occultus.hiddenyears.util.CoolingTimer;
import net.team_occultus.hiddenyears.util.SetGetter;

import java.util.List;

public class WizardSkill1 extends HYJobSkill {
    private final CoolingTimer timer;
    private final CoolingTimer timerUse;

    public WizardSkill1() {
        this.timer = new CoolingTimer(200);
        this.timerUse = new CoolingTimer(160);
    }

    @Override
    public void damage(ServerPlayer player, LivingEntity livingEntity, DamageSource source, SetGetter<Float> health, int lv) {
        if (!this.timerUse.use() && source.is(DamageTypes.MAGIC)) {
            ServerLevel level = player.serverLevel();
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(player.position(), 5, 1, 5));
            entities.remove(player);
            for (LivingEntity entity : entities) {
                ((HYLivingEntity) entity).defaultHurt(player.damageSources().playerAttack(player), lv * 1.2f);
            }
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
