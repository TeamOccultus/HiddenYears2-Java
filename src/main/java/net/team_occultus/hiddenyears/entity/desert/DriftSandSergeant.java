package net.team_occultus.hiddenyears.entity.desert;

import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.registry.HYEntities;

/**
 * entities/desert/drift_sand_sergeant.json - health 30..45, attack 4 with poison for
 * 30 ticks, movement 0.35, iron axe.
 */
public class DriftSandSergeant extends DriftSandSoldier {
    public DriftSandSergeant(EntityType<? extends DriftSandSergeant> type, Level level) {
        super(type, level);
        this.xpReward = 15;
        this.healthRange(30, 45);
    }

    public DriftSandSergeant(Level level) {
        this(HYEntities.DRIFT_SAND_SERGEANT.get(), level);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.POISON, 30));
        }
        return hurt;
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        this.equipMainHand(Items.IRON_AXE);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 45.0D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.FOLLOW_RANGE, 16.0D);
    }
}
