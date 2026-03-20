package net.team_occultus.hiddenyears.entity.boss.kiny_ruby;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import software.bernie.geckolib.model.GeoModel;

public class KingRubyModel extends GeoModel<KingRuby> {
    @Override
    public ResourceLocation getModelResource(KingRuby kingRuby) {
        return new ResourceLocation(HiddenYears.MODID,"geo/entity/king_of_ruby.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(KingRuby kingRuby) {
        return new ResourceLocation(HiddenYears.MODID,"textures/entity/king_of_ruby.png");
    }
    @Override
    public ResourceLocation getAnimationResource(KingRuby kingRuby) {
        return new ResourceLocation(HiddenYears.MODID,"animations/entity/king_of_ruby.animation.json");
    }
}
