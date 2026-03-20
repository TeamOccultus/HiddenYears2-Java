package net.team_occultus.hiddenyears.blockentity.render;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.blockentity.*;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;
import net.team_occultus.hiddenyears.HiddenYears;

public class DesertCasketB2BlockRenderer extends GeoBlockRenderer<DesertCasketB2BlockEntity> {
    private static final GeoModel<DesertCasketB2BlockEntity> model =new GeoModel<DesertCasketB2BlockEntity>() {
        @Override
        public ResourceLocation getModelResource(DesertCasketB2BlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"geo/blocks/desert_casket_b2.geo.json");
        }

        @Override
        public ResourceLocation getTextureResource(DesertCasketB2BlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"textures/block/desert_casket.png");
        }

        @Override
        public ResourceLocation getAnimationResource(DesertCasketB2BlockEntity crusherBlockEntity) {
            return null;
        }
    };
    public DesertCasketB2BlockRenderer() {
        super(model);
    }
}