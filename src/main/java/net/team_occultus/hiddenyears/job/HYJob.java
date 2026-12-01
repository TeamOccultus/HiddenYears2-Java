package net.team_occultus.hiddenyears.job;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.util.SetGetter;

/**
 * A player's job (type, level, skills, talent). Holds no reference to the player: every method that
 * needs one takes it as a parameter, so an instance can live inside {@link JobAttachment} untouched.
 */
public class HYJob {
    private final HYJobType type;
    public final HYJobSkill[] skills;
    private int nowLevel;
    public final HYJobTalent talent;

    public HYJob(HYJobType type, int level) {
        this.type = type;
        this.talent = type.hasTalent() ? type.getTalent().getBuilder().buildTalent() : null;
        this.skills = new HYJobSkill[type.getSkillCount()];
        int i = 0;
        this.nowLevel = level;
        for (HYSkillType type1 : type.getSkillTypes()) {
            this.skills[i++] = type1.getBuilder().build();
        }
    }

    public HYJob(HYJobType type) {
        this(type, 0);
    }

    public void hurtEvent(ServerPlayer player, DamageSource source, SetGetter<Float> health, int level) {
        if (this.skills.length >= 1) this.skills[0].hurt(player, source, health, level);
        if (this.skills.length == 2) this.skills[1].hurt(player, source, health, level);
    }

    public void damageEvent(ServerPlayer player, LivingEntity entity, DamageSource source, SetGetter<Float> health, int level) {
        if (this.skills.length >= 1) this.skills[0].damage(player, entity, source, health, level);
        if (this.skills.length == 2) this.skills[1].damage(player, entity, source, health, level);
    }

    public int getCanUpgradeLevel(int level) {
        return this.nowLevel + level <= this.type.getMaxLevel() ? level : this.type.getMaxLevel() - this.nowLevel;
    }

    public void setLevel(int level) {
        this.nowLevel = level;
    }

    public boolean upGrade(ServerPlayer player) {
        if (this.nowLevel < this.type.getMaxLevel()) {
            if (this.type.getUpgradeNeed().canUpgrade(player)) {
                this.nowLevel++;
                if (this.type.getMaxLevel() == this.nowLevel)
                    this.type.getUpgradeNeed().maxLevelEvent(player);
                return true;
            }
        }
        return false;
    }

    public int getLevel() {
        return this.nowLevel;
    }

    public void tick(ServerPlayer player) {
        if (this.skills.length >= 1) this.skills[0].tick(player, this.nowLevel, this.talent);
        if (this.skills.length == 2) this.skills[1].tick(player, this.nowLevel, this.talent);
    }

    public HYJobTalent getTalent() {
        return this.talent;
    }

    public boolean useSkill(ServerPlayer player, int index) {
        if (this.skills.length > index) {
            HYJobSkill skill = this.skills[index];
            if (skill.canUse()) {
                skill.useSkill(player, this.nowLevel);
                player.sendSystemMessage(skill.useMessage());
                return true;
            } else {
                if (skill.messageCannot())
                    player.sendSystemMessage(skill.cannotMessage());
                return false;
            }
        } else return false;
    }

    public HYJobType getType() {
        return this.type;
    }
}
