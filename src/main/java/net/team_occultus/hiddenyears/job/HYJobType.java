package net.team_occultus.hiddenyears.job;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.job.job.basic.archer.ArcherNeed;
import net.team_occultus.hiddenyears.job.job.basic.archer.ArcherSkill1;
import net.team_occultus.hiddenyears.job.job.basic.archer.ArcherSkill2;
import net.team_occultus.hiddenyears.job.job.basic.archer.ArcherTalent;
import net.team_occultus.hiddenyears.job.job.basic.pastor.PastorNeed;
import net.team_occultus.hiddenyears.job.job.basic.pastor.PastorSkill1;
import net.team_occultus.hiddenyears.job.job.basic.pastor.PastorSkill2;
import net.team_occultus.hiddenyears.job.job.basic.pastor.PastorTalent;
import net.team_occultus.hiddenyears.job.job.basic.warrior.WarriorNeed;
import net.team_occultus.hiddenyears.job.job.basic.warrior.WarriorSkill1;
import net.team_occultus.hiddenyears.job.job.basic.warrior.WarriorSkill2;
import net.team_occultus.hiddenyears.job.job.basic.warrior.WarriorTalent;
import net.team_occultus.hiddenyears.job.job.basic.wizard.WizardNeed;
import net.team_occultus.hiddenyears.job.job.basic.wizard.WizardSkill1;
import net.team_occultus.hiddenyears.job.job.basic.wizard.WizardSkill2;
import net.team_occultus.hiddenyears.job.job.basic.wizard.WizardTalent;
import net.team_occultus.hiddenyears.job.job.travller.HYTravelerUpgradeNeed;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class HYJobType {
    private final ResourceLocation id;
    private final HYSkillType[] skills;
    private final int skillCount;
    private static final HashMap<ResourceLocation, HYJobType> TYPES;
    public static final Codec<HYJobType> CODEC;
    public static final StreamCodec<FriendlyByteBuf, HYJobType> STREAM_CODEC;
    private final HYUpgradeNeed upgradeNeed;
    final HYTalentType talent;
    private final int maxLevel;
    private final List<HYJobType> willChangeTypes;

    public boolean hasTalent() {
        return this.talent != null;
    }

    public boolean hasWillChangeType(HYJobType type) {
        return this.willChangeTypes.contains(type);
    }

    private final Component name;

    public HYJobType(ResourceLocation id, HYSkillType[] skills, HYTalentType talent, int skillCount, int maxLevel, HYUpgradeNeed upgradeNeed, List<HYJobType> willChangeTypes) {
        this.id = id;
        this.maxLevel = maxLevel;
        this.name = Component.translatable("job." + id.getNamespace() + "." + id.getPath());
        this.skills = skills;
        this.upgradeNeed = upgradeNeed;
        this.skillCount = skillCount;
        this.talent = talent;
        this.willChangeTypes = willChangeTypes;
    }

    public Component getDisplayName() {
        return this.name;
    }

    public String getStringName() {
        return this.name.getString();
    }

    public List<HYJobType> willChangeTypes() {
        return this.willChangeTypes;
    }

    public HYJobType getWillJob(int index) {
        return this.willChangeTypes.get(index);
    }

    public final HYTalentType getTalent() {
        return this.talent;
    }

    public int getMaxLevel() {
        return this.maxLevel;
    }

    public HYUpgradeNeed getUpgradeNeed() {
        return this.upgradeNeed;
    }

    public static HYJobType getOType(ResourceLocation id) {
        return TYPES.get(id);
    }

    public static boolean has(ResourceLocation id) {
        return TYPES.containsKey(id);
    }

    public static Collection<HYJobType> types() {
        return TYPES.values();
    }

    public HYSkillType[] getSkillTypes() {
        return this.skills;
    }

    public HYSkillType getSkillType(int index) {
        return this.skills[index];
    }

    public int getSkillCount() {
        return this.skillCount;
    }

    public ResourceLocation getId() {
        return this.id;
    }

    public static class Builder {
        private final ResourceLocation id;
        private final HYSkillType[] skills;
        private int maxLevel = 10;
        private HYUpgradeNeed upgradeNeed;
        private HYTalentType talent;
        private final List<HYJobType> changeJobTypes;

        public Builder(ResourceLocation id, int skillCount) {
            this.skills = new HYSkillType[Math.min(skillCount, 2)];
            this.id = id;
            this.changeJobTypes = new ArrayList<>();
        }

        public Builder(ResourceLocation id) {
            this.skills = new HYSkillType[2];
            this.id = id;
            this.changeJobTypes = new ArrayList<>();
        }

        public Builder setTalent(HYTalentType talent) {
            this.talent = talent;
            return this;
        }

        public Builder setMaxLevel(int maxLevel) {
            this.maxLevel = maxLevel;
            return this;
        }

        public Builder setUpgradeNeed(HYUpgradeNeed need) {
            this.upgradeNeed = need;
            return this;
        }

        public HYJobType build() {
            HYJobType type = new HYJobType(this.id, this.skills, this.talent, this.skills.length, this.maxLevel, this.upgradeNeed, this.changeJobTypes);
            TYPES.put(this.id, type);
            return type;
        }

        public Builder willChooseJob(HYJobType type, int index) {
            this.changeJobTypes.add(index, type);
            return this;
        }

        public Builder setSkill(HYSkillType skill) {
            this.skills[skill.index] = skill;
            return this;
        }
    }

    static {
        TYPES = new HashMap<>(5);
        STREAM_CODEC = new StreamCodec<>() {
            @Override
            public @NotNull HYJobType decode(@NotNull FriendlyByteBuf buf) {
                return TYPES.get(buf.readResourceLocation());
            }

            @Override
            public void encode(@NotNull FriendlyByteBuf buf, @NotNull HYJobType hyJobType) {
                buf.writeResourceLocation(hyJobType.id);
            }
        };
        CODEC = new Codec<>() {
            @Override
            public <T> DataResult<Pair<HYJobType, T>> decode(DynamicOps<T> ops, T input) {
                HYJobType type = TYPES.get(ResourceLocation.parse(ops.getStringValue(input).getOrThrow()));
                Pair<HYJobType, T> pair = new Pair<>(type, ops.empty());
                return DataResult.success(pair);
            }

            @Override
            public <T> DataResult<T> encode(HYJobType input, DynamicOps<T> ops, T prefix) {
                return DataResult.success(ops.createString(input.id.toString()));
            }
        };
    }

    public static final HYJobType EMPTY_JOB = new Builder(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "empty"), 0)
            .setMaxLevel(0)
            .build();

    public static final HYJobType WARRIOR_JOB = new Builder(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "warrior"))
            .setSkill(new HYSkillType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "warrior1"), WarriorSkill1::new, 0))
            .setSkill(new HYSkillType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "warrior2"), WarriorSkill2::new, 1))
            .setTalent(new HYTalentType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "warrior_talent"), WarriorTalent::new))
            .setUpgradeNeed(new WarriorNeed())
            .setMaxLevel(10)
            .build();
    public static final HYJobType WIZARD_JOB = new Builder(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "wizard"))
            .setSkill(new HYSkillType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "wizard1"), WizardSkill1::new, 0))
            .setSkill(new HYSkillType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "wizard2"), WizardSkill2::new, 1))
            .setTalent(new HYTalentType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "wizard_talent"), WizardTalent::new))
            .setUpgradeNeed(new WizardNeed())
            .setMaxLevel(10)
            .build();
    public static final HYJobType ARCHER_JOB = new Builder(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "archer"))
            .setSkill(new HYSkillType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "archer1"), ArcherSkill1::new, 0))
            .setSkill(new HYSkillType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "archer2"), ArcherSkill2::new, 1))
            .setTalent(new HYTalentType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "archer_talent"), ArcherTalent::new))
            .setUpgradeNeed(new ArcherNeed())
            .setMaxLevel(10)
            .build();
    public static final HYJobType PASTOR_JOB = new Builder(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "pastor"))
            .setSkill(new HYSkillType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "pastor1"), PastorSkill1::new, 0))
            .setSkill(new HYSkillType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "pastor2"), PastorSkill2::new, 1))
            .setTalent(new HYTalentType(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "pastor_talent"), PastorTalent::new))
            .setUpgradeNeed(new PastorNeed())
            .setMaxLevel(10)
            .build();
    public static final HYJobType TRAVELER_JOB = new Builder(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "traveler"), 0)
            .setUpgradeNeed(new HYTravelerUpgradeNeed())
            .setMaxLevel(5)
            .willChooseJob(WARRIOR_JOB, 0)
            .willChooseJob(WIZARD_JOB, 1)
            .willChooseJob(PASTOR_JOB, 2)
            .willChooseJob(ARCHER_JOB, 3)
            .build();
}
