package net.team_occultus.hiddenyears.job_system;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.util.SetGetter;

public class HYJob {
    private final ServerPlayer player;
    private final HYJobType type;
    public final HYJobSkill[] skills;
    private int nowLevel;
    public final HYJobTalent talent;

    public HYJob(HYJobType type, ServerPlayer player, int level) {
        this.type = type;
        this.player = player;
        this.talent = type.hasTalent() ? type.getTalent().getBuilder().buildTalent() : null;
        this.skills = new HYJobSkill[type.getSkillCount()];
        int i = 0;
        this.nowLevel = level;
        for (HYSkillType type1 : type.getSkillTypes()) {
            this.skills[i++] = type1.getBuilder().build();
        }
    }

    public HYJob(HYJobType type, ServerPlayer player) {
        this.type = type;
        this.player = player;
        this.talent = type.hasTalent() ? type.getTalent().getBuilder().buildTalent() : null;
        this.skills = new HYJobSkill[type.getSkillCount()];
        int i = 0;
        this.nowLevel = 0;
        for (HYSkillType type1 : type.getSkillTypes()) {
            this.skills[i++] = type1.getBuilder().build();
        }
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

    public boolean upGrade() {
        if (this.nowLevel < this.type.getMaxLevel()) {
            if (this.type.getUpgradeNeed().canUpgrade(this.player)) {
                this.nowLevel++;
                if (this.type.getMaxLevel() == this.nowLevel) {
                    this.type.getUpgradeNeed().maxLevelEvent(this.player);
                }
                return true;
            }
        }
        return false;
    }

    public int getLevel() {
        return this.nowLevel;
    }

    public void tick() {
        if (this.skills.length >= 1) this.skills[0].tick(this.player, this.nowLevel, this.talent);
        if (this.skills.length == 2) this.skills[1].tick(this.player, this.nowLevel, this.talent);
    }

    public HYJobTalent getTalent() {
        return this.talent;
    }

    public boolean useSkill(int index) {
        if (this.skills.length > index) {
            HYJobSkill skill = this.skills[index];
            if (skill.canUse()) {
                skill.useSkill(this.player, this.nowLevel);
                this.player.sendSystemMessage(skill.useMessage());
                return true;
            } else {
                if (skill.messageCannot()) {
                    this.player.sendSystemMessage(skill.cannotMessage());
                }
                return false;
            }
        } else {
            return false;
        }
    }

    public ServerPlayer getPlayer() {
        return this.player;
    }

    public HYJobType getType() {
        return this.type;
    }

}
