package net.team_occultus.hiddenyears.job.job.basic.wizard;

import com.google.common.util.concurrent.AtomicDouble;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.team_occultus.hiddenyears.job.HYJobSkill;
import net.team_occultus.hiddenyears.mixin_use.HYLivingEntity;
import net.team_occultus.hiddenyears.util.CoolingTimer;

import java.util.List;

public class WizardSkill1 extends HYJobSkill {
    private final CoolingTimer timer;
    private final CoolingTimer timerUse;

    public WizardSkill1() {
        this.timer = new CoolingTimer(200);
        this.timerUse = new CoolingTimer(160);
    }

    @Override
    public void damage(ServerPlayer player, LivingEntity livingEntity, DamageSource source, AtomicDouble health, int lv) {
        if (!this.timerUse.use() && source.is(DamageTypes.MAGIC)) {
            ServerLevel level = player.serverLevel();
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(player.position(), 5, 1, 5));
            entities.remove(player);
            for (LivingEntity entity : entities) {
                ((HYLivingEntity) entity).hy$defaultHurt(player.damageSources().playerAttack(player), lv * 1.2f);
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
