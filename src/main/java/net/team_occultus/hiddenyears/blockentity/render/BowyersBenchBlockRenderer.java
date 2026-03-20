package net.team_occultus.hiddenyears.blockentity.render;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.BowyersBenchBlockEntity;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class BowyersBenchBlockRenderer extends GeoBlockRenderer<BowyersBenchBlockEntity> {
    private static final GeoModel<BowyersBenchBlockEntity> model =new GeoModel<>() {
        @Override
        public ResourceLocation getModelResource(BowyersBenchBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"geo/blocks/bowyers_benc.geo.json");
        }

        @Override
        public ResourceLocation getTextureResource(BowyersBenchBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"textures/block/bowyers_bench.png");
        }

        @Override
        public ResourceLocation getAnimationResource(BowyersBenchBlockEntity crusherBlockEntity) {
            return null;
        }
    };
    public BowyersBenchBlockRenderer(){
        super(model);
    }
}