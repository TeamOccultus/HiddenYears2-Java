package net.team_occultus.hiddenyears.item.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.team_occultus.hiddenyears.registry.HYItems;
import net.team_occultus.hiddenyears.registry.HYSoundEvents;
import org.jetbrains.annotations.NotNull;

import java.util.function.Predicate;

/**
 * Port of the Bedrock {@code hiddenyears:trap} block component
 * (scripts/main.js: TrapComponent). Traps hold 0..6 magic energy, are charged with
 * {@code hiddenyears:magic_fuel} and deal a random amount of magic damage per step,
 * consuming one energy each time.
 */
public class TrapBlock extends Block {
    public static final IntegerProperty ENERGY = IntegerProperty.create("energy", 0, 6);

    public enum Effect {
        NONE, SLOWNESS, FIRE, EXPLODE, SUMMON, SHEEP
    }

    public enum Target {
        ALL, PLAYER, LIVESTOCK, MONSTER
    }

    private final int minDamage;
    private final int maxDamage;
    private final int maxEnergy;
    private final int chargeStep;
    private final Effect effect;
    private final Predicate<LivingEntity> filter;

    public TrapBlock(int minDamage, int maxDamage, int maxEnergy, int chargeStep, Effect effect, Target target, Properties properties) {
        super(properties);
        this.minDamage = Math.min(minDamage, maxDamage);
        this.maxDamage = Math.max(minDamage, maxDamage);
        this.maxEnergy = maxEnergy;
        this.chargeStep = chargeStep;
        this.effect = effect;
        this.filter = targetPredicate(target);
        this.registerDefaultState(this.stateDefinition.any().setValue(ENERGY, 0));
    }

    private static Predicate<LivingEntity> targetPredicate(Target target) {
        return switch (target) {
            case PLAYER -> entity -> entity instanceof Player;
            case LIVESTOCK -> entity -> entity instanceof Animal animal
                    && (animal.getType() == EntityType.PIG || animal.getType() == EntityType.SHEEP || animal.getType() == EntityType.CHICKEN);
            case MONSTER -> entity -> entity instanceof Monster;
            case ALL -> entity -> true;
        };
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ENERGY);
    }

    @Override
    public BlockState getStateForPlacement(@NotNull BlockPlaceContext context) {
        return this.defaultBlockState();
    }

    @Override
    public void stepOn(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull Entity entity) {
        if (level.isClientSide() || !(entity instanceof LivingEntity living)) {
            return;
        }
        int energy = state.getValue(ENERGY);
        if (energy <= 0) {
            return;
        }
        if (living instanceof Player player && (player.isCreative() || player.isSpectator())) {
            return;
        }
        if (!this.filter.test(living)) {
            return;
        }
        int damage = this.minDamage + level.random.nextInt(this.maxDamage - this.minDamage + 1);
        if (damage <= 0) {
            return;
        }
        if (living instanceof Player) {
            level.playSound(null, pos, HYSoundEvents.TRAP_STEP.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
        }
        living.hurt(level.damageSources().magic(), damage);
        this.applyRuntimeEffect(level, pos, living);
        level.setBlock(pos, state.setValue(ENERGY, energy - 1), 3);
    }

    private void applyRuntimeEffect(Level level, BlockPos pos, LivingEntity living) {
        switch (this.effect) {
            case SLOWNESS -> living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 300, 0));
            case FIRE -> living.igniteForSeconds(5.0F);
            case EXPLODE ->
                    level.explode(null, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 5.0F, Level.ExplosionInteraction.NONE);
            case SUMMON -> {
                if (level instanceof ServerLevel serverLevel) {
                    spawn(serverLevel, pos.offset(2, 0, 0), EntityType.ZOMBIE);
                    spawn(serverLevel, pos.offset(-2, 0, 0), EntityType.ZOMBIE);
                    spawn(serverLevel, pos.offset(0, 0, 2), EntityType.SKELETON);
                    spawn(serverLevel, pos.offset(0, 0, -2), EntityType.SKELETON);
                }
            }
            case SHEEP -> {
                if (level instanceof ServerLevel serverLevel) {
                    spawn(serverLevel, pos.offset(2, 0, 0), EntityType.SHEEP);
                    spawn(serverLevel, pos.offset(-2, 0, 0), EntityType.SHEEP);
                    spawn(serverLevel, pos.offset(0, 0, 2), EntityType.SHEEP);
                    spawn(serverLevel, pos.offset(0, 0, -2), EntityType.SHEEP);
                }
            }
            case NONE -> {
            }
        }
    }

    private static void spawn(ServerLevel level, BlockPos pos, EntityType<?> type) {
        type.spawn(level, pos, MobSpawnType.TRIGGERED);
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(@NotNull ItemStack stack, @NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hit) {
        if (!stack.is(HYItems.MAGIC_FUEL.get())) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        int energy = state.getValue(ENERGY);
        if (energy >= this.maxEnergy) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!level.isClientSide()) {
            if (!player.isCreative()) {
                stack.shrink(1);
            }
            level.playSound(null, pos, HYSoundEvents.TRAP_CHARGE.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
            level.setBlock(pos, state.setValue(ENERGY, Math.min(6, energy + this.chargeStep)), 3);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide());
    }
}
