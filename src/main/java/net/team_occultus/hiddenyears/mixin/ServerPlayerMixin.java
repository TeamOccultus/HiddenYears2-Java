package net.team_occultus.hiddenyears.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.job_system.HYJob;
import net.team_occultus.hiddenyears.job_system.HYJobType;
import net.team_occultus.hiddenyears.mixin_use.HYServerPlayer;
import net.team_occultus.hiddenyears.util.SafeTag;
import net.team_occultus.hiddenyears.util.SafeTagUtil;
import net.team_occultus.hiddenyears.util.setter_getter.FloatSetGetter;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
@Implements(@Interface(prefix = "hy$", iface = HYServerPlayer.class))
public abstract class ServerPlayerMixin extends LivingEntityMixin {
    @Shadow
    public abstract void sendSystemMessage(Component mesage);

    @Override
    @Shadow
    public abstract boolean hurt(DamageSource p_9037_, float p_9038_);

    @Unique
    private FloatSetGetter hy$healthAccessor;
    @Unique
    private int hy$coin = 0;

    @Inject(method = "<init>", at = @At("RETURN"))
    public void initPlayer(MinecraftServer server, ServerLevel level, GameProfile gameProfile, ClientInformation clientInformation, CallbackInfo ci) {
        this.hy$healthAccessor = new FloatSetGetter();
    }

    public void hy$setJobType(HYJobType type, boolean message) {
        this.hy$job = new HYJob(type, (ServerPlayer) (Object) this);
        if (message) {
            this.sendSystemMessage(Component.translatable("message.hiddenyears.job_set1", type.getStringName()));
        }
    }

    public HYJob hy$getJob() {
        return this.hy$job;
    }

    public void hy$useSkill(int index) {
        this.hy$job.useSkill(index);
    }

    public int hy$getCoin() {
        return this.hy$coin;
    }

    public void hy$sendCoinCountMessage() {
        this.sendSystemMessage(Component.translatable("message.hiddenyears.coin_tip1", this.hy$coin));
    }

    @Inject(method = "tick", at = @At("RETURN"))
    public void tickPlayer(CallbackInfo ci) {
        this.hy$job.tick();
    }

    public void hy$reduceCoin(int count) {
        this.hy$coin -= count;
    }

    public void hy$addCoin(int count) {
        this.hy$coin += count;
    }

    public void hy$setCoin(int count) {
        this.hy$coin = count;
    }

    @Override
    @ModifyVariable(method = "hurt", at = @At("HEAD"), index = 2, argsOnly = true)
    public float hurt2(float health, DamageSource source) {
        if (this.hy$job.getTalent() != null) {
            this.hy$healthAccessor.set(health);
            this.hy$job.getTalent().hurt((ServerPlayer) (Object) this, source, this.hy$healthAccessor, this.hy$job.getLevel(), this.hy$job.skills);
            return this.hy$healthAccessor.get();
        }
        this.hy$job.hurtEvent((ServerPlayer) (Object) this, source, this.hy$healthAccessor, this.hy$job.getLevel());
        return health;
    }

    @Unique
    private HYJob hy$job = new HYJob(HYJobType.EMPTY_JOB, (ServerPlayer) (Object) this);

    @Inject(method = "addAdditionalSaveData", at = @At("RETURN"))
    public void save(CompoundTag tag, CallbackInfo ci) {
        CompoundTag hyTag = SafeTagUtil.getCompound(SafeTagUtil.getCompound(tag, "NeoForgeData"), HiddenYears.MOD_ID);
        hyTag.putString("job", this.hy$job.getType().getId().toString());
        hyTag.putInt("level", this.hy$job.getLevel());
        hyTag.putInt("coin", this.hy$coin);
    }

    @Unique
    private final SafeTag hy$tagPool = new SafeTag();

    @Inject(method = "readAdditionalSaveData", at = @At("RETURN"))
    public void read(CompoundTag tag, CallbackInfo ci) {
        CompoundTag hyTag = SafeTagUtil.getCompound(SafeTagUtil.getCompound(tag, "NeoForgeData"), HiddenYears.MOD_ID);
        this.hy$tagPool.setCompoundTag(hyTag);
        ResourceLocation id = ResourceLocation.parse(this.hy$tagPool.getString("job", HYJobType.EMPTY_JOB.getId().toString()));
        this.hy$job = new HYJob(HYJobType.getOType(id), (ServerPlayer) (Object) this, this.hy$tagPool.getInt("level"));
        this.hy$coin = this.hy$tagPool.getInt("coin");
    }
}
