package net.team_occultus.hiddenyears.entity.boss.kiny_ruby;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class KingRubyRender extends GeoEntityRenderer<KingRuby> {
    public KingRubyRender(EntityRendererProvider.Context context) {
        super(context, new KingRubyModel());
    }
}
