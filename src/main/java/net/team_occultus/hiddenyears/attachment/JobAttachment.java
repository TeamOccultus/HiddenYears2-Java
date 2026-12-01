package net.team_occultus.hiddenyears.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.job.HYJob;
import net.team_occultus.hiddenyears.job.HYJobType;
import net.team_occultus.hiddenyears.registry.HYAttachments;

/**
 * Per-player mod state (job + coin), stored as a NeoForge data attachment on {@link ServerPlayer}.
 * <p>
 * This is pure data: it never stores the player, any operation that needs one takes it as a parameter.
 */
public final class JobAttachment {
    public static final Codec<JobAttachment> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            HYJobType.CODEC.fieldOf("job").forGetter(data -> data.getJob().getType()),
            Codec.INT.optionalFieldOf("level", 0).forGetter(data -> data.getJob().getLevel()),
            Codec.INT.optionalFieldOf("coin", 0).forGetter(JobAttachment::getCoin)
    ).apply(instance, (type, level, coin) -> new JobAttachment(type == null ? HYJobType.EMPTY_JOB : type, level, coin)));
    private HYJob job;
    private int coin;

    public JobAttachment() {
        this(HYJobType.EMPTY_JOB, 0, 0);
    }

    public JobAttachment(HYJobType jobType, int level, int coin) {
        this.job = new HYJob(jobType, level);
        this.coin = coin;
    }

    public static JobAttachment get(ServerPlayer player) {
        return player.getData(HYAttachments.PLAYER_DATA);
    }

    public HYJob getJob() {
        return this.job;
    }

    public void setJobType(ServerPlayer player, HYJobType type, boolean message) {
        this.job = new HYJob(type);
        if (message)
            player.sendSystemMessage(Component.translatable("message.hiddenyears.job_set1", type.getStringName()));
    }

    public void useSkill(ServerPlayer player, int index) {
        this.job.useSkill(player, index);
    }

    public void tick(ServerPlayer player) {
        this.job.tick(player);
    }

    public int getCoin() {
        return this.coin;
    }

    public void setCoin(int count) {
        this.coin = count;
    }

    public void addCoin(int count) {
        this.coin += count;
    }

    public void reduceCoin(int count) {
        this.coin -= count;
    }

    public void sendCoinCountMessage(ServerPlayer player) {
        player.sendSystemMessage(Component.translatable("message.hiddenyears.coin_tip1", this.coin));
    }
}
