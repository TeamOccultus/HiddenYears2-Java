package net.team_occultus.hiddenyears.entity.desert;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.entity.HYMonster;
import net.team_occultus.hiddenyears.registry.HYEntities;
import org.jetbrains.annotations.NotNull;

/**
 * entities/desert/sandcaust_skeleton.json - health 35, movement 0.25, bows with
 * {@code attack_interval 1..3s / attack_radius 15}, switches to melee (attack 3) while
 * underwater, burns in daylight and flees the sun.
 */
public class SandcaustSkeleton extends HYMonster implements RangedAttackMob {
    private boolean meleeMode;

    public SandcaustSkeleton(EntityType<? extends SandcaustSkeleton> type, Level level) {
        super(type, level, true);
        this.xpReward = 5;
    }

    public SandcaustSkeleton(Level level) {
        this(HYEntities.SANDCAUST_SKELETON.get(), level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new RangedModeGoal());
        this.goalSelector.addGoal(2, new RestrictSunGoal(this));
        this.goalSelector.addGoal(2, new FleeSunGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new MeleeModeGoal());
        this.goalSelector.addGoal(4, new AvoidEntityGoal<>(this, Wolf.class, 6.0F, 1.2D, 1.2D));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, true, false,
                entity -> !(entity instanceof SandcaustSkeleton) && !(entity instanceof SandcaustSilverfish)));
    }

    /**
     * Bedrock {@code minecraft:shooter} + {@code minecraft:behavior.ranged_attack}, which
     * the {@code minecraft:environment_sensor} swaps for melee while submerged.
     */
    private final class RangedModeGoal extends RangedAttackGoal {
        private RangedModeGoal() {
            super(SandcaustSkeleton.this, 1.0D, 30, 15.0F);
        }

        @Override
        public boolean canUse() {
            return !SandcaustSkeleton.this.meleeMode && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return !SandcaustSkeleton.this.meleeMode && super.canContinueToUse();
        }
    }

    private final class MeleeModeGoal extends MeleeAttackGoal {
        private MeleeModeGoal() {
            super(SandcaustSkeleton.this, 1.25D, true);
        }

        @Override
        public boolean canUse() {
            return SandcaustSkeleton.this.meleeMode && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return SandcaustSkeleton.this.meleeMode && super.canContinueToUse();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            this.meleeMode = this.isInWater();
        }
    }

    @Override
    public void aiStep() {
        if (this.isAlive() && this.isSunBurnTick()) {
            this.igniteForSeconds(8.0F);
        }
        super.aiStep();
    }

    @Override
    public void performRangedAttack(@NotNull LivingEntity target, float velocity) {
        this.shootArrow(target, velocity);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 35.0D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.FOLLOW_RANGE, 16.0D);
    }
}
