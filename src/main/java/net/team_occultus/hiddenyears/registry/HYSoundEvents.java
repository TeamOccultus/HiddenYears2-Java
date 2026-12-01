package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;

@SuppressWarnings("unused")
public final class HYSoundEvents {
    public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, HiddenYears.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> MUSIC_BOSS_RUBY = register("music.boss.ruby");
    public static final DeferredHolder<SoundEvent, SoundEvent> MUSIC_BOSS_PHARAOHS_GHOST = register("music.boss.pharaohs_ghost");
    public static final DeferredHolder<SoundEvent, SoundEvent> MUSIC_BOSS_COMMON = register("music.boss.common");
    public static final DeferredHolder<SoundEvent, SoundEvent> MUSIC_BIOME_CHERRY_PLAINS = register("music.biome.cherry_plains");
    public static final DeferredHolder<SoundEvent, SoundEvent> USE_COIN = register("use.coin");
    public static final DeferredHolder<SoundEvent, SoundEvent> MOB_MUTAS_WRATH_DEATH = register("mob.mutas_wrath.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> MOB_MUTAS_WRATH_HURT = register("mob.mutas_wrath.hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> MOB_MUTAS_WRATH_SAY = register("mob.mutas_wrath.say");
    public static final DeferredHolder<SoundEvent, SoundEvent> UI_CHALLENGE_COMPLETE = register("ui.challenge_complete");
    public static final DeferredHolder<SoundEvent, SoundEvent> MUSIC_BIOME_DESERT_SONG = register("music.biome.desert_song");
    public static final DeferredHolder<SoundEvent, SoundEvent> MOB_LUNAMUTATIO_DEATH = register("mob.lunamutatio.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> MOB_LUNAMUTATIO_HURT = register("mob.lunamutatio.hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> MOB_LUNAMUTATIO_SAY = register("mob.lunamutatio.say");
    public static final DeferredHolder<SoundEvent, SoundEvent> TRAP_STEP = register("trap.step");
    public static final DeferredHolder<SoundEvent, SoundEvent> TRAP_CHARGE = register("trap.charge");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String id) {
        return REGISTRY.register(id, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, id)));
    }
}
