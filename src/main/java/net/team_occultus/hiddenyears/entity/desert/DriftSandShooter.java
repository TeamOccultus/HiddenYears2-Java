package net.team_occultus.hiddenyears.entity.desert;

import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.entity.HYGeoMonster;
import net.team_occultus.hiddenyears.registry.HYEntities;
import org.jetbrains.annotations.NotNull;

/**
 * entities/desert/drift_sand_shooter.json - health 12..18, movement 0.35, crossbow with
 * {@code attack_interval 1s / attack_radius 8 / attack_radius_min 4}, follow_range 64.
 *
 * <p>Its Bedrock animations ({@code animation.drift_sand_shooter.crossbow.*}) only cover the
 * crossbow pose; the humanoid body animations are built-in and not shipped, so the mob
 * renders in the static geometry pose.
 */
public class DriftSandShooter extends HYGeoMonster implements RangedAttackMob {
    public DriftSandShooter(EntityType<? extends DriftSandShooter> type, Level level) {
        super(type, level, true, null, null);
        this.xpReward = 5;
        this.healthRange(12, 18);
        this.setCanPickUpLoot(true);
    }

    public DriftSandShooter(Level level) {
        this(HYEntities.DRIFT_SAND_SHOOTER.get(), level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new RangedAttackGoal(this, 1.0D, 20, 8.0F));
        this.goalSelector.addGoal(8, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, WanderingTrader.class, true));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
    }

    @Override
    protected void populateDefaultEquipmentSlots(@NotNull RandomSource random, @NotNull DifficultyInstance difficulty) {
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.CROSSBOW));
        this.setDropChance(EquipmentSlot.MAINHAND, 0.085F);
    }

    @Override
    public void performRangedAttack(@NotNull LivingEntity target, float velocity) {
        this.shootArrow(target, velocity);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 18.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }
}
