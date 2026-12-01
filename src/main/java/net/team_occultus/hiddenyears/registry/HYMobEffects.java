package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.effect.HYEffects;

/**
 * The six script driven effects of the Bedrock pack (src/server/registry/effects.ts).
 */
public final class HYMobEffects {
    public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, HiddenYears.MOD_ID);

    public static final DeferredHolder<MobEffect, MobEffect> BLEED = REGISTRY.register("bleed", HYEffects.Bleed::new);
    public static final DeferredHolder<MobEffect, MobEffect> DROUGHT = REGISTRY.register("drought", HYEffects.Drought::new);
    public static final DeferredHolder<MobEffect, MobEffect> DEHYDRATION = REGISTRY.register("dehydration", HYEffects.Dehydration::new);
    public static final DeferredHolder<MobEffect, MobEffect> TETANUS = REGISTRY.register("tetanus", HYEffects.Tetanus::new);
    public static final DeferredHolder<MobEffect, MobEffect> DISORIENTED = REGISTRY.register("disoriented", HYEffects.Disoriented::new);
    public static final DeferredHolder<MobEffect, MobEffect> EROSION = REGISTRY.register("erosion", HYEffects.Erosion::new);
}
