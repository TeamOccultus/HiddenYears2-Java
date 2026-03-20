package net.team_occultus.hiddenyears.register;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYSoundEvents {
    public static final DeferredRegister<SoundEvent> REGISTER= DeferredRegister.create(Registries.SOUND_EVENT, HiddenYears.MODID);

    // 声音事件注册 - 变量名每个单词大写
    public static final DeferredHolder<SoundEvent,SoundEvent> MusicBossRuby = REGISTER.register("music.boss.ruby", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "music.boss.ruby")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MusicBossPharaohsGhost = REGISTER.register("music.boss.pharaohs_ghost", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "music.boss.pharaohs_ghost")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MusicBossCommon = REGISTER.register("music.boss.common", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "music.boss.common")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MusicBiomeCherryPlains = REGISTER.register("music.biome.cherry_plains", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "music.biome.cherry_plains")));

    public static final DeferredHolder<SoundEvent,SoundEvent> UseCoin = REGISTER.register("use.coin", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "use.coin")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MobMutasWrathDeath = REGISTER.register("mob.mutas_wrath.death", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "mob.mutas_wrath.death")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MobMutasWrathHurt = REGISTER.register("mob.mutas_wrath.hurt", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "mob.mutas_wrath.hurt")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MobMutasWrathSay = REGISTER.register("mob.mutas_wrath.say", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "mob.mutas_wrath.say")));

    public static final DeferredHolder<SoundEvent,SoundEvent> UiChallengeComplete = REGISTER.register("ui.challenge_complete", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "ui.challenge_complete")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MusicBiomeDesertSong = REGISTER.register("music.biome.desert_song", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "music.biome.desert_song")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MobLunamutatioDeath = REGISTER.register("mob.lunamutatio.death", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "mob.lunamutatio.death")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MobLunamutatioHurt = REGISTER.register("mob.lunamutatio.hurt", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "mob.lunamutatio.hurt")));

    public static final DeferredHolder<SoundEvent,SoundEvent> MobLunamutatioSay = REGISTER.register("mob.lunamutatio.say", () ->
            SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID, "mob.lunamutatio.say")));

}
