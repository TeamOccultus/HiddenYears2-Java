package net.team_occultus.hiddenyears.blockentity.render;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.*;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class MagicSmithingTableBlockRenderer extends GeoBlockRenderer<MagicSmithingTableBlockEntity> {
    private static final GeoModel<MagicSmithingTableBlockEntity> model =new GeoModel<>() {
        @Override
        public ResourceLocation getModelResource(MagicSmithingTableBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"geo/blocks/magic_smithing_table.geo.json");
        }

        @Override
        public ResourceLocation getTextureResource(MagicSmithingTableBlockEntity crusherBlockEntity) {
            return new ResourceLocation(HiddenYears.MODID,"textures/block/magic_smithing_table.png");
        }

        @Override
        public ResourceLocation getAnimationResource(MagicSmithingTableBlockEntity crusherBlockEntity) {
            return null;
        }
    };
    public MagicSmithingTableBlockRenderer() {
        super(model);
    }
}