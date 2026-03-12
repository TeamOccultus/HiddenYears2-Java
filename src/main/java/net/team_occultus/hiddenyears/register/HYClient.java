package net.team_occultus.hiddenyears.register;

import net.minecraft.client.renderer.entity.PillagerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRubyRender;
import net.team_occultus.hiddenyears.entity.ruby.ruby_guardian.RubyGuardianRenderer;
import net.team_occultus.hiddenyears.register.entity.HYBossEntityTypes;
import net.team_occultus.hiddenyears.register.entity.HYRubyEntityTypes;

@Mod.EventBusSubscriber(modid = HiddenYears.MODID,bus = Mod.EventBusSubscriber.Bus.MOD,value= Dist.CLIENT)
public class HYClient {
    @SubscribeEvent
    public static void register(FMLClientSetupEvent event){
        event.enqueueWork(()->{
        });
    }
    @SubscribeEvent
    public static void registerEntity(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(HYBossEntityTypes.KingOfRuby.get(), KingRubyRender::new);
        event.registerEntityRenderer(HYRubyEntityTypes.RubyGuardian.get(), RubyGuardianRenderer::new);
    }
}
