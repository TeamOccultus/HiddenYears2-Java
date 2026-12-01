package net.team_occultus.hiddenyears.job_system.job.basic.pastor;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.team_occultus.hiddenyears.job_system.HYJobSkill;
import net.team_occultus.hiddenyears.job_system.HYJobTalent;
import net.team_occultus.hiddenyears.util.CoolingTimer;
import net.team_occultus.hiddenyears.util.SetGetter;

import java.util.List;

public class PastorSkill2 extends HYJobSkill {

    private final CoolingTimer timer;

    public PastorSkill2() {
        this.timer = new CoolingTimer(600);
    }

    @Override
    public void useSkill(ServerPlayer player, int lv) {
        this.timer.reset();
        this.use = true;
        ServerLevel level = player.serverLevel();
        List<Player> entities = level.getEntitiesOfClass(Player.class, AABB.ofSize(player.position(), 8, 1, 8));
        entities.remove(player);
        for (Player entity : entities) {
            entity.setHealth(entity.getHealth() + lv * 2.5f);
        }
    }

    @Override
    public boolean canUse() {
        return this.timer.use();
    }

    private boolean use = false;

    @Override
    public void tick(ServerPlayer player, int lv, HYJobTalent talent1) {
        if (this.use) {
            PastorTalent talent = (PastorTalent) talent1;
            talent.timer.reset();
            this.use = false;
        }
    }

    @Override
    public void damage(ServerPlayer player, LivingEntity livingEntity, DamageSource source, SetGetter<Float> health, int lv) {
    }


}