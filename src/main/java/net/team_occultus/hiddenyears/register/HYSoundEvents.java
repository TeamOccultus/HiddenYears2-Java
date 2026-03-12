package net.team_occultus.hiddenyears.register;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYSoundEvents {
    public static final DeferredRegister<SoundEvent> REGISTER= DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, HiddenYears.MODID);

    // 声音事件注册 - 变量名每个单词大写
    public static final RegistryObject<SoundEvent> MusicBossRuby = REGISTER.register("music.boss.ruby", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "music.boss.ruby")));

    public static final RegistryObject<SoundEvent> MusicBossPharaohsGhost = REGISTER.register("music.boss.pharaohs_ghost", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "music.boss.pharaohs_ghost")));

    public static final RegistryObject<SoundEvent> MusicBossCommon = REGISTER.register("music.boss.common", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "music.boss.common")));

    public static final RegistryObject<SoundEvent> MusicBiomeCherryPlains = REGISTER.register("music.biome.cherry_plains", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "music.biome.cherry_plains")));

    public static final RegistryObject<SoundEvent> UseCoin = REGISTER.register("use.coin", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "use.coin")));

    public static final RegistryObject<SoundEvent> MobMutasWrathDeath = REGISTER.register("mob.mutas_wrath.death", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "mob.mutas_wrath.death")));

    public static final RegistryObject<SoundEvent> MobMutasWrathHurt = REGISTER.register("mob.mutas_wrath.hurt", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "mob.mutas_wrath.hurt")));

    public static final RegistryObject<SoundEvent> MobMutasWrathSay = REGISTER.register("mob.mutas_wrath.say", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "mob.mutas_wrath.say")));

    public static final RegistryObject<SoundEvent> UiChallengeComplete = REGISTER.register("ui.challenge_complete", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "ui.challenge_complete")));

    public static final RegistryObject<SoundEvent> MusicBiomeDesertSong = REGISTER.register("music.biome.desert_song", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "music.biome.desert_song")));

    public static final RegistryObject<SoundEvent> MobLunamutatioDeath = REGISTER.register("mob.lunamutatio.death", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "mob.lunamutatio.death")));

    public static final RegistryObject<SoundEvent> MobLunamutatioHurt = REGISTER.register("mob.lunamutatio.hurt", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "mob.lunamutatio.hurt")));

    public static final RegistryObject<SoundEvent> MobLunamutatioSay = REGISTER.register("mob.lunamutatio.say", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(HiddenYears.MODID, "mob.lunamutatio.say")));

}
