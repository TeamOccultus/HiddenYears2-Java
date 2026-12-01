package net.team_occultus.hiddenyears.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * GeckoLib backed variant of {@link HYMonster}.
 *
 * <p>The Bedrock client entity files name their animations per mob, so the idle/walk
 * animation ids are passed in by the subclass. Mobs whose Bedrock animations come from the
 * built-in humanoid set (the drift sand family) get {@code null} and are rendered in the
 * static pose of their geometry.
 */
public abstract class HYGeoMonster extends HYMonster implements GeoEntity {
    @Nullable
    private final String idleAnimation;
    @Nullable
    private final String walkAnimation;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    protected HYGeoMonster(EntityType<? extends HYGeoMonster> type, Level level, boolean desertMonster,
                           @Nullable String idleAnimation, @Nullable String walkAnimation) {
        super(type, level, desertMonster);
        this.idleAnimation = idleAnimation;
        this.walkAnimation = walkAnimation;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        if (this.idleAnimation == null && this.walkAnimation == null) {
            return;
        }
        controllers.add(new AnimationController<>(this, "control", 5, state -> {
            if (state.isMoving() && this.walkAnimation != null) {
                return state.setAndContinue(RawAnimation.begin().thenLoop(this.walkAnimation));
            }
            if (this.idleAnimation != null) {
                return state.setAndContinue(RawAnimation.begin().thenLoop(this.idleAnimation));
            }
            return state.setAndContinue(RawAnimation.begin());
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
