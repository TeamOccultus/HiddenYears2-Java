package net.team_occultus.hiddenyears.blockentity.render;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.DesertCasketCBlockEntity;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class DesertCasketCBlockRenderer extends GeoBlockRenderer<DesertCasketCBlockEntity> {
    private static final GeoModel<DesertCasketCBlockEntity> model =new GeoModel<>() {
        @Override
        public ResourceLocation getModelResource(DesertCasketCBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"geo/blocks/desert_casket_c.geo.json");
        }

        @Override
        public ResourceLocation getTextureResource(DesertCasketCBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"textures/block/desert_casket.png");
        }

        @Override
        public ResourceLocation getAnimationResource(DesertCasketCBlockEntity crusherBlockEntity) {
            return null;
        }
    };

    public DesertCasketCBlockRenderer() {
        super(model);
    }
}