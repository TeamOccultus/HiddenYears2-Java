package net.team_occultus.hiddenyears.blockentity.render;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.WaystoneBlockEntity;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class WaystoneBlockRenderer extends GeoBlockRenderer<WaystoneBlockEntity> {
    private static final GeoModel<WaystoneBlockEntity> model =new GeoModel<>() {
        @Override
        public ResourceLocation getModelResource(WaystoneBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"geo/blocks/waystone.geo.json");
        }

        @Override
        public ResourceLocation getTextureResource(WaystoneBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"textures/block/waystone.png");
        }

        @Override
        public ResourceLocation getAnimationResource(WaystoneBlockEntity crusherBlockEntity) {
            return null;
        }
    };

    public WaystoneBlockRenderer() {
        super(model);
    }
}