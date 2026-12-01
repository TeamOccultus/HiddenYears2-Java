package net.team_occultus.hiddenyears.render.model;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.KingRuby;
import software.bernie.geckolib.model.GeoModel;

public class KingRubyModel extends GeoModel<KingRuby> {
    @Override
    public ResourceLocation getModelResource(KingRuby kingRuby) {
        return ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "geo/entity/king_of_ruby.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(KingRuby kingRuby) {
        return ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/king_of_ruby.png");
    }

    @Override
    public ResourceLocation getAnimationResource(KingRuby kingRuby) {
        return ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "animations/entity/king_of_ruby.animation.json");
    }
}
