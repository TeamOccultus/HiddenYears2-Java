package net.team_occultus.hiddenyears.blockentity.render;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.blockentity.*;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;
import net.team_occultus.hiddenyears.HiddenYears;

public class DesertCasketBBlockRenderer extends GeoBlockRenderer<DesertCasketBBlockEntity> {
    private static final GeoModel<DesertCasketBBlockEntity> model =new GeoModel<>() {
        @Override
        public ResourceLocation getModelResource(DesertCasketBBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"geo/blocks/desert_casket_b.geo.json");
        }

        @Override
        public ResourceLocation getTextureResource(DesertCasketBBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"textures/block/desert_casket.png");
        }

        @Override
        public ResourceLocation getAnimationResource(DesertCasketBBlockEntity crusherBlockEntity) {
            return null;
        }
    };
    public DesertCasketBBlockRenderer() {
        super(model);
    }
}