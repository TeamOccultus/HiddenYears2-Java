package net.team_occultus.hiddenyears.job_system;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.util.SetGetter;

public abstract class HYJobSkill {
    public void useSkill(ServerPlayer player, int level) {

    }

    public abstract boolean canUse();

    public boolean messageCannot() {
        return true;
    }

    public void tick(ServerPlayer player, int level, HYJobTalent talent) {

    }

    public void hurt(ServerPlayer player, DamageSource source, SetGetter<Float> health, int level) {

    }

    public void damage(ServerPlayer player, LivingEntity entity, DamageSource source, SetGetter<Float> health, int level) {

    }

    public Component cannotMessage() {
        return Component.translatable("skill.cooldown");
    }

    public Component useMessage() {
        return Component.translatable("message.hiddenyears.job_use_skill");
    }
}
