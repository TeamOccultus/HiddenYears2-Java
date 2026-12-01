package net.team_occultus.hiddenyears.mixin;

import com.google.common.util.concurrent.AtomicDouble;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.job.HYJob;
import net.team_occultus.hiddenyears.job.HYJobTalent;
import net.team_occultus.hiddenyears.mixin_use.HYLivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements HYLivingEntity {
    public LivingEntityMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Unique
    private boolean hy$isDefaultHurt = false;

    @Unique
    private LivingEntity hy$self() {
        return (LivingEntity) (Object) this;
    }

    @Override
    public boolean hy$defaultHurt(DamageSource source, float health) {
        this.hy$isDefaultHurt = true;
        return this.hurt(source, health);
    }

    @Unique
    private AtomicDouble hy$healthAccessor;

    @Inject(method = "<init>", at = @At("RETURN"))
    public void init(EntityType<? extends LivingEntity> entityType, Level level, CallbackInfo ci) {
        this.hy$healthAccessor = new AtomicDouble();
    }

    @ModifyVariable(method = "hurt", at = @At("HEAD"), argsOnly = true, index = 2)
    public float hurt2(float health, DamageSource source) {
        if (!this.hy$isDefaultHurt) {
            if (source.is(DamageTypes.PLAYER_ATTACK) && !this.level().isClientSide && source.getEntity() instanceof ServerPlayer player) {
                this.hy$healthAccessor.set(health);
                HYJob job = JobAttachment.get(player).getJob();
                HYJobTalent talent = job.getTalent();
                if (talent != null)
                    talent.damage(player, this.hy$self(), source, this.hy$healthAccessor, job.getLevel(), job.skills);
                job.damageEvent(player, this.hy$self(), source, this.hy$healthAccessor, job.getLevel());
                return (float) this.hy$healthAccessor.get();
            }
        } else {
            this.hy$isDefaultHurt = false;
        }
        return health;
    }
}
