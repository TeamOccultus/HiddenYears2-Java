package net.team_occultus.hiddenyears.registry;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.team_occultus.hiddenyears.entity.arrows.DayLightArrow;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRubyRender;
import net.team_occultus.hiddenyears.entity.ruby.ruby_guardian.RubyGuardianRenderer;

@EventBusSubscriber(Dist.CLIENT)
public final class HYRenderers {
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(HYEntities.DAY_LIGHT_ARROW.get(), DayLightArrow.Renderer::new);
        event.registerEntityRenderer(HYEntities.KING_OF_RUBY.get(), KingRubyRender::new);
        event.registerEntityRenderer(HYEntities.RUBY_GUARDIAN.get(), RubyGuardianRenderer::new);
    }
}
