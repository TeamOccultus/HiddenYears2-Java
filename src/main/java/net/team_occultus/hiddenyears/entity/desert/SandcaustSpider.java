package net.team_occultus.hiddenyears.entity.desert;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.SnowGolem;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.team_occultus.hiddenyears.entity.HYMonster;
import net.team_occultus.hiddenyears.registry.HYEntities;
import org.jetbrains.annotations.Nullable;

/**
 * entities/desert/sandcaust_spider.json - health 25, attack 2, movement 0.3. Neutral while
 * the light level is 0.49 or above, hostile below it; 1% of them spawn with a skeleton
 * jockey; leaps at its target once it is angry.
 */
public class SandcaustSpider extends HYMonster {
    public SandcaustSpider(EntityType<? extends SandcaustSpider> type, Level level) {
        super(type, level, true);
        this.xpReward = 5;
    }

    public SandcaustSpider(Level level) {
        this(HYEntities.SANDCAUST_SPIDER.get(), level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(4, new LeapAtTargetGoal(this, 0.4F));
        this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F, 0.02F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new HostileTargetGoal<>(this, Player.class));
        this.targetSelector.addGoal(2, new HostileTargetGoal<>(this, SnowGolem.class));
        this.targetSelector.addGoal(2, new HostileTargetGoal<>(this, IronGolem.class));
    }

    /**
     * Bedrock {@code environment_sensor}: {@code is_brightness < 0.49} means hostile.
     */
    public boolean isHostile() {
        return this.level().getMaxLocalRawBrightness(this.blockPosition()) < 8;
    }

    private static final class HostileTargetGoal<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
        private HostileTargetGoal(SandcaustSpider spider, Class<T> targetType) {
            super(spider, targetType, true);
        }

        @Override
        public boolean canUse() {
            return this.mob instanceof SandcaustSpider spider && spider.isHostile() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.mob instanceof SandcaustSpider spider && spider.isHostile() && super.canContinueToUse();
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        SpawnGroupData data = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
        if (level.getRandom().nextInt(100) < 1) {
            this.spawnSkeletonJockey(level.getLevel());
        }
        return data;
    }

    private void spawnSkeletonJockey(ServerLevel level) {
        Skeleton skeleton = EntityType.SKELETON.create(level);
        if (skeleton != null) {
            skeleton.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
            level.addFreshEntity(skeleton);
            skeleton.startRiding(this, true);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 25.0D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 16.0D);
    }
}
