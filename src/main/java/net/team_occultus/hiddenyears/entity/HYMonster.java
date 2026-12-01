package net.team_occultus.hiddenyears.entity;

import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.team_occultus.hiddenyears.effect.HYEffects;
import net.team_occultus.hiddenyears.registry.HYMobEffects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Base class for the mobs translated from the Bedrock entity behaviours.
 *
 * <p>Two things of the Bedrock entity JSON are handled centrally here:
 * the {@code range_min}/{@code range_max} health roll of {@code minecraft:health},
 * and the {@code desert_monster} family hook of src/server/events/DesertEntityEvent.ts,
 * which applies {@code hiddenyears:drought} (200 ticks, amplifier 1) on every melee hit.
 */
public abstract class HYMonster extends Monster {
    private final boolean desertMonster;
    private boolean fangLimao;

    protected HYMonster(EntityType<? extends HYMonster> type, Level level, boolean desertMonster) {
        super(type, level);
        this.desertMonster = desertMonster;
    }

    public boolean isDesertMonster() {
        return this.desertMonster;
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && this.desertMonster && target instanceof LivingEntity living) {
            HYEffects.apply(living, HYMobEffects.DROUGHT, 200, 1);
        }
        return hurt;
    }

    /**
     * Bedrock {@code name_actions} of the drift sand mobs: naming the mob "FangLimao"
     * fires {@code minecraft:start_flm}, which retargets onto everything that is not an
     * illager (entity JSON component group {@code hiddenyears:ds_soldier_flm}).
     */
    @Override
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        if (!this.fangLimao && this.supportsFangLimao() && name != null && "FangLimao".equals(name.getString())) {
            this.fangLimao = true;
            this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, true, false,
                    entity -> entity != this && !(entity instanceof AbstractIllager)));
        }
    }

    protected boolean supportsFangLimao() {
        return false;
    }

    /**
     * Bedrock {@code minecraft:health: {value: {range_min, range_max}}} is rolled once when
     * the entity spawns, so it has to be applied after the attributes are attached.
     */
    protected void healthRange(int min, int max) {
        this.minHealth = min;
        this.maxHealth = max;
    }

    private int minHealth;
    private int maxHealth;

    private void rollHealth() {
        if (this.maxHealth <= 0) {
            return;
        }
        RandomSource random = this.getRandom();
        int roll = this.maxHealth > this.minHealth ? this.minHealth + random.nextInt(this.maxHealth - this.minHealth + 1) : this.maxHealth;
        AttributeInstance attribute = this.getAttribute(Attributes.MAX_HEALTH);
        if (attribute != null) {
            attribute.setBaseValue(roll);
        }
        this.setHealth(roll);
    }

    /**
     * 1.21 no longer populates the default equipment from {@link Monster#finalizeSpawn},
     * so every mob that carries gear has to do it here.
     */
    @Override
    public SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        SpawnGroupData data = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
        this.populateDefaultEquipmentSlots(this.getRandom(), difficulty);
        this.rollHealth();
        return data;
    }

    /**
     * Bedrock {@code minecraft:equipment}: the slot drop chance defaults to 8.5%.
     */
    protected void equipMainHand(Item item) {
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(item));
        this.setDropChance(EquipmentSlot.MAINHAND, 0.085F);
    }

    /**
     * Bedrock {@code minecraft:shooter} + {@code minecraft:behavior.ranged_attack}.
     */
    protected void shootArrow(LivingEntity target, float velocity) {
        AbstractArrow arrow = ProjectileUtil.getMobArrow(this, new ItemStack(Items.ARROW), velocity, this.getMainHandItem());
        double dx = target.getX() - this.getX();
        double dy = target.getY(0.3333333333333333D) - arrow.getY();
        double dz = target.getZ() - this.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        arrow.shoot(dx, dy + horizontal * 0.2D, dz, 1.6F, 14 - this.level().getDifficulty().getId() * 4);
        this.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
        this.level().addFreshEntity(arrow);
    }
}
