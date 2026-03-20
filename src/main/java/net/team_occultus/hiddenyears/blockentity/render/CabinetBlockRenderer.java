package net.team_occultus.hiddenyears.blockentity.render;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.CabinetBlockEntity;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CabinetBlockRenderer extends GeoBlockRenderer<CabinetBlockEntity> {
    private static final GeoModel<CabinetBlockEntity> model = new GeoModel<>() {
        @Override
        public ResourceLocation getModelResource(CabinetBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"geo/blocks/cabinet.geo.json");
        }

        @Override
        public ResourceLocation getTextureResource(CabinetBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"textures/block/simple_cabinet.png");
        }

        @Override
        public ResourceLocation getAnimationResource(CabinetBlockEntity crusherBlockEntity) {
            return null;
        }
    };
    public CabinetBlockRenderer() {
        super(model);
    }
}