package net.team_occultus.hiddenyears.register;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRubyRender;
import net.team_occultus.hiddenyears.entity.ruby.ruby_guardian.RubyGuardianRenderer;
import net.team_occultus.hiddenyears.register.entity.HYArrowEntityTypes;
import net.team_occultus.hiddenyears.register.entity.HYBossEntityTypes;
import net.team_occultus.hiddenyears.register.entity.HYRubyEntityTypes;

import javax.swing.*;

@EventBusSubscriber(modid = HiddenYears.MODID,value= Dist.CLIENT)
public class HYClient {
    @SubscribeEvent
    public static void register(FMLClientSetupEvent event){
        event.enqueueWork(()->{
        });
    }
    @SubscribeEvent
    public static void registerEntity(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(HYBossEntityTypes.KingOfRubyType.get(), KingRubyRender::new);
        event.registerEntityRenderer(HYRubyEntityTypes.RubyGuardianType.get(), RubyGuardianRenderer::new);
        HYArrowEntityTypes.registerClient(event);
    }
    @SubscribeEvent
    public static void registerBlockEntityRenderer(EntityRenderersEvent.RegisterRenderers event){

    }

}
