package net.team_occultus.hiddenyears.entity.desert;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.entity.HYGeoMonster;
import net.team_occultus.hiddenyears.registry.HYEntities;
import org.jetbrains.annotations.NotNull;

/**
 * entities/desert/sandcaust_creeper.json - health 25..30, movement 0.2, explodes with
 * power 5 (8 when charged) after a 1.5 s fuse as soon as the target comes within 2.5
 * blocks; flint and steel and lightning force the fuse.
 */
public class SandcaustCreeper extends HYGeoMonster {
    private static final int MAX_SWELL = 30;

    private int swell;
    private int oldSwell;
    private boolean forced;
    private boolean charged;

    public SandcaustCreeper(EntityType<? extends SandcaustCreeper> type, Level level) {
        super(type, level, true, "animation.sandcaust_creeper.idle", "animation.sandcaust_creeper.walk");
        this.xpReward = 5;
        this.healthRange(25, 30);
    }

    public SandcaustCreeper(Level level) {
        this(HYEntities.SANDCAUST_CREEPER.get(), level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
    }

    public boolean isCharged() {
        return this.charged;
    }

    public float getSwelling(float partialTick) {
        return (this.oldSwell + (this.swell - this.oldSwell) * partialTick) / (float) (MAX_SWELL - 2);
    }

    @Override
    public void tick() {
        if (this.isAlive()) {
            this.oldSwell = this.swell;
            if (this.shouldSwell()) {
                this.swell++;
            } else if (this.swell > 0) {
                this.swell--;
            }
            if (this.swell >= MAX_SWELL) {
                this.swell = MAX_SWELL;
                this.explode();
            }
        }
        super.tick();
    }

    /**
     * Bedrock {@code target_nearby_sensor}: inside_range 2.5, outside_range 6.
     */
    private boolean shouldSwell() {
        if (this.forced) {
            return true;
        }
        LivingEntity target = this.getTarget();
        if (target == null || !this.hasLineOfSight(target)) {
            return false;
        }
        double distance = this.distanceToSqr(target);
        return distance < 2.5D * 2.5D;
    }

    private void explode() {
        if (!this.level().isClientSide()) {
            this.level().explode(this, this.getX(), this.getY(0.0625D), this.getZ(), this.charged ? 8.0F : 5.0F, Level.ExplosionInteraction.MOB);
            this.discard();
        }
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.FLINT_AND_STEEL) && !this.forced) {
            this.level().playSound(player, this.getX(), this.getY(), this.getZ(), SoundEvents.CREEPER_PRIMED, this.getSoundSource(), 1.0F, 0.5F);
            this.forced = true;
            if (!player.getAbilities().instabuild) {
                stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide());
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public void thunderHit(@NotNull ServerLevel level, @NotNull LightningBolt lightning) {
        super.thunderHit(level, lightning);
        this.charged = true;
        this.forced = true;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 30.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.2D)
                .add(Attributes.FOLLOW_RANGE, 16.0D);
    }
}
