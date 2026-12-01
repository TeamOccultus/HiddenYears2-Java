package net.team_occultus.hiddenyears.entity.desert;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.registry.HYEntities;

/**
 * entities/desert/drift_sand_bodyguard.json - health 18..25, attack 6, movement 0.35,
 * no loot table (only the equipment table).
 */
public class DriftSandBodyguard extends DriftSandSoldier {
    public DriftSandBodyguard(EntityType<? extends DriftSandBodyguard> type, Level level) {
        super(type, level);
        this.xpReward = 25;
        this.healthRange(18, 25);
    }

    public DriftSandBodyguard(Level level) {
        this(HYEntities.DRIFT_SAND_BODYGUARD.get(), level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 25.0D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.FOLLOW_RANGE, 16.0D);
    }
}
