package net.team_occultus.hiddenyears.register;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.render.*;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRubyRender;
import net.team_occultus.hiddenyears.entity.ruby.ruby_guardian.RubyGuardianRenderer;
import net.team_occultus.hiddenyears.register.entity.HYBossEntityTypes;
import net.team_occultus.hiddenyears.register.entity.HYRubyEntityTypes;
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
    }
    @SubscribeEvent
    public static void registerBlockEntityRenderer(EntityRenderersEvent.RegisterRenderers event){
        event.registerBlockEntityRenderer(HYBlockEntity.CabinetType.get(), content->new CabinetBlockRenderer());
        event.registerBlockEntityRenderer(HYBlockEntity.BowyersBenchType.get(), content->new BowyersBenchBlockRenderer());
        event.registerBlockEntityRenderer(HYBlockEntity.DesertCasketAType.get(), content->new DesertCasketABlockRenderer());
        event.registerBlockEntityRenderer(HYBlockEntity.DesertCasketBType.get(), content->new DesertCasketBBlockRenderer());
        event.registerBlockEntityRenderer(HYBlockEntity.DesertCasketB2Type.get(), content->new DesertCasketB2BlockRenderer());
        event.registerBlockEntityRenderer(HYBlockEntity.DesertCasketCType.get(), content->new DesertCasketCBlockRenderer());
        event.registerBlockEntityRenderer(HYBlockEntity.MagicSmithingTableType.get(), content->new MagicSmithingTableBlockRenderer());
        event.registerBlockEntityRenderer(HYBlockEntity.WaystoneType.get(), content->new WaystoneBlockRenderer());
    }

}
