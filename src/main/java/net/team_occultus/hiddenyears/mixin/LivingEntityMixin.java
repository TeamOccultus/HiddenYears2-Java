package net.team_occultus.hiddenyears.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.job_system.HYJob;
import net.team_occultus.hiddenyears.job_system.HYJobTalent;
import net.team_occultus.hiddenyears.mixin_use.HYLivingEntity;
import net.team_occultus.hiddenyears.mixin_use.job.HYJobOcc;
import net.team_occultus.hiddenyears.util.setter_getter.FloatSetGetter;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LivingEntity.class, priority = 999)
@Implements(@Interface(prefix = "hy$", iface = HYLivingEntity.class))
public abstract class LivingEntityMixin extends EntityMixin {

    @Shadow
    public abstract boolean hurt(DamageSource p_21016_, float p_21017_);

    @Unique
    private boolean hy$isDefaultHurt = false;

    public boolean hy$defaultHurt(DamageSource source, float health) {
        this.hy$isDefaultHurt = true;
        return this.hurt(source, health);
    }

    @Unique
    private FloatSetGetter hy$healthAccessor;

    @Inject(method = "<init>", at = @At("RETURN"))
    public void init(EntityType<? extends LivingEntity> p_20966_, Level p_20967_, CallbackInfo ci) {
        this.hy$healthAccessor = new FloatSetGetter();
    }

    @ModifyVariable(method = "hurt", at = @At("HEAD"), argsOnly = true, index = 2)
    public float hurt2(float health, DamageSource source) {
        if (!this.hy$isDefaultHurt) {
            if (source.is(DamageTypes.PLAYER_ATTACK) && !this.level().isClientSide) {
                ServerPlayer player = (ServerPlayer) source.getEntity();
                this.hy$healthAccessor.set(health);
                HYJobOcc occ = (HYJobOcc) player;
                HYJob job = occ.getJob();
                HYJobTalent talent = job.getTalent();
                if (talent != null) {
                    talent.damage(player, (LivingEntity) (Object) this, source, this.hy$healthAccessor, job.getLevel(), job.skills);
                }
                job.damageEvent(player, (LivingEntity) (Object) this, source, this.hy$healthAccessor, job.getLevel());
                return this.hy$healthAccessor.get();
            }
        } else {
            this.hy$isDefaultHurt = false;
        }
        return health;
    }
}
