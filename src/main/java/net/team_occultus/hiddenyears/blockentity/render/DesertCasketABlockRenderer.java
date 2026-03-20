package net.team_occultus.hiddenyears.blockentity.render;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.DesertCasketABlockEntity;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class DesertCasketABlockRenderer extends GeoBlockRenderer<DesertCasketABlockEntity> {
    private static final GeoModel<DesertCasketABlockEntity> model=new GeoModel<>() {
        @Override
        public ResourceLocation getModelResource(DesertCasketABlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID, "geo/blocks/desert_casket_a.geo.json");
        }

        @Override
        public ResourceLocation getTextureResource(DesertCasketABlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID, "textures/block/desert_casket.png");
        }

        @Override
        public ResourceLocation getAnimationResource(DesertCasketABlockEntity crusherBlockEntity) {
            return null;
        }


    };
        public DesertCasketABlockRenderer() {
        super(model);
    }
}