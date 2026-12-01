package net.team_occultus.hiddenyears.effect;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.team_occultus.hiddenyears.registry.HYItems;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Port of the Bedrock "virtual effects" (src/server/effects/*.ts).
 *
 * <p>Bedrock implements these as a script timer: a runner fires every {@code updateTick}
 * ticks (always 20 for these effects) and the effect does not stack - {@code add()}
 * returns false while a runner already exists. The vanilla effect instances the script
 * applies inside the runner last 40 ticks, so they are re-applied every 20 ticks.
 */
public final class HYEffects {
    private HYEffects() {
    }

    /**
     * Bedrock {@code VirtualEffect.add(entity, duration, amplifier)}: refuses to run while
     * the same virtual effect is already active on the entity.
     */
    public static void apply(LivingEntity target, Holder<MobEffect> effect, int duration, int amplifier) {
        if (target.level().isClientSide()) {
            return;
        }
        if (target.hasEffect(effect)) {
            return;
        }
        target.addEffect(new MobEffectInstance(effect, duration, amplifier));
    }

    /**
     * src/server/effects/drought.ts#isAffectByDroughtEffect and
     * src/server/effects/dehydration.ts#isAffectByDehydrationEffect: the
     * {@code immune_desert_debuff} family/tag and the drift sand coronet block them.
     */
    public static boolean isDesertDebuffAffected(LivingEntity entity) {
        if (entity instanceof DesertImmune) {
            return false;
        }
        if (entity.getTags().contains("hiddenyears:immune_desert_debuff")) {
            return false;
        }
        return !entity.getItemBySlot(EquipmentSlot.HEAD).is(HYItems.DRIFT_SAND_CORONET.get());
    }

    /**
     * src/server/effects/tetanus.ts#isAffectByTetanusEffect.
     */
    public static boolean isTetanusAffected(LivingEntity entity) {
        return !entity.getTags().contains("hiddenyears:tetanus_attacker");
    }

    /**
     * Marker for entities of the Bedrock family {@code immune_desert_debuff}.
     */
    public interface DesertImmune {
    }

    private abstract static class ScriptedEffect extends MobEffect {
        @Nullable
        private final String messageKey;

        private ScriptedEffect(int color, @Nullable String messageKey) {
            super(MobEffectCategory.HARMFUL, color);
            this.messageKey = messageKey;
        }

        @Override
        public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
            return duration % 20 == 0;
        }

        @Override
        public void onEffectAdded(@NotNull LivingEntity entity, int amplifier) {
            if (this.messageKey != null && entity instanceof ServerPlayer player) {
                player.sendSystemMessage(Component.translatable(this.messageKey));
            }
        }

        protected static void add(LivingEntity entity, Holder<MobEffect> effect, int duration, int amplifier) {
            entity.addEffect(new MobEffectInstance(effect, duration, amplifier));
        }
    }

    public static final class Bleed extends ScriptedEffect {
        public Bleed() {
            super(0x8A0303, "message.hiddenyears.bleed");
        }

        @Override
        public boolean applyEffectTick(LivingEntity entity, int amplifier) {
            entity.hurt(entity.damageSources().magic(), 1.0F + amplifier);
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, amplifier, false, false));
            return true;
        }
    }

    public static final class Drought extends ScriptedEffect {
        public Drought() {
            super(0xE0C060, "message.hiddenyears.drought");
        }

        @Override
        public boolean applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
            if (isDesertDebuffAffected(entity)) {
                add(entity, MobEffects.WEAKNESS, 40, 2);
                add(entity, MobEffects.CONFUSION, 40, 2);
                add(entity, MobEffects.DARKNESS, 40, 0);
                add(entity, MobEffects.POISON, 40, 0);
            }
            return true;
        }
    }

    public static final class Dehydration extends ScriptedEffect {
        public Dehydration() {
            super(0x3FA9F5, "message.hiddenyears.dehydration");
        }

        @Override
        public boolean applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
            if (isDesertDebuffAffected(entity)) {
                entity.hurt(entity.damageSources().freeze(), 1.0F);
                add(entity, MobEffects.WEAKNESS, 40, 2);
                add(entity, MobEffects.CONFUSION, 40, 2);
                add(entity, MobEffects.DIG_SLOWDOWN, 40, 2);
                add(entity, MobEffects.POISON, 40, 2);
            }
            return true;
        }
    }

    public static final class Tetanus extends ScriptedEffect {
        public Tetanus() {
            super(0x6B5B3E, "message.hiddenyears.tetanus");
        }

        @Override
        public boolean applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
            if (isTetanusAffected(entity)) {
                add(entity, MobEffects.POISON, 40, 2);
                add(entity, MobEffects.CONFUSION, 40, 2);
                add(entity, MobEffects.WITHER, 40, 0);
            }
            return true;
        }
    }

    public static final class Disoriented extends ScriptedEffect {
        public Disoriented() {
            super(0x9B59B6, null);
        }

        @Override
        public boolean applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
            add(entity, MobEffects.WEAKNESS, 40, amplifier + 2);
            add(entity, MobEffects.MOVEMENT_SLOWDOWN, 40, amplifier + 1);
            return true;
        }
    }

    public static final class Erosion extends ScriptedEffect {
        public Erosion() {
            super(0x4E5D2A, null);
        }

        @Override
        public boolean applyEffectTick(LivingEntity entity, int amplifier) {
            entity.hurt(entity.damageSources().magic(), 2.0F + amplifier * 2.0F);
            add(entity, MobEffects.WEAKNESS, 40, amplifier + 3);
            add(entity, MobEffects.MOVEMENT_SLOWDOWN, 40, amplifier + 2);
            return true;
        }
    }
}
