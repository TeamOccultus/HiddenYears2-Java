package net.team_occultus.hiddenyears.render.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.team_occultus.hiddenyears.entity.KingRuby;
import net.team_occultus.hiddenyears.render.model.KingRubyModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class KingRubyRender extends GeoEntityRenderer<KingRuby> {
    public KingRubyRender(EntityRendererProvider.Context context) {
        super(context, new KingRubyModel());
    }
}
