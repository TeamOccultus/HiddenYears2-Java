package net.team_occultus.hiddenyears.mixin;

import com.google.common.util.concurrent.AtomicDouble;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.job.HYJob;
import net.team_occultus.hiddenyears.registry.HYAttachments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Job ticking and damage handling for players. The job/coin state itself lives in the
 * {@link HYAttachments#PLAYER_DATA} attachment, this mixin only needs the per-tick and hurt hooks.
 */
@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
    @Unique
    private AtomicDouble hy$healthAccessor;

    @Unique
    private ServerPlayer hy$self() {
        return (ServerPlayer) (Object) this;
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    public void initPlayer(MinecraftServer server, ServerLevel level, GameProfile gameProfile, ClientInformation clientInformation, CallbackInfo ci) {
        this.hy$healthAccessor = new AtomicDouble();
    }

    @Unique
    private JobAttachment hy$data() {
        return JobAttachment.get(this.hy$self());
    }

    @Inject(method = "tick", at = @At("RETURN"))
    public void tickPlayer(CallbackInfo ci) {
        this.hy$data().tick(this.hy$self());
    }

    @ModifyVariable(method = "hurt", at = @At("HEAD"), index = 2, argsOnly = true)
    public float hurt2(float health, DamageSource source) {
        HYJob job = this.hy$data().getJob();
        if (job.getTalent() != null) {
            this.hy$healthAccessor.set(health);
            job.getTalent().hurt(this.hy$self(), source, this.hy$healthAccessor, job.getLevel(), job.skills);
            return (float) this.hy$healthAccessor.get();
        }
        job.hurtEvent(this.hy$self(), source, this.hy$healthAccessor, job.getLevel());
        return health;
    }
}
