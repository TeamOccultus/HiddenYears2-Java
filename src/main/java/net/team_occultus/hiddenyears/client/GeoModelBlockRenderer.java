package net.team_occultus.hiddenyears.client;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.team_occultus.hiddenyears.item.block.GeoModelBlockEntity;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class GeoModelBlockRenderer extends GeoBlockRenderer<GeoModelBlockEntity> {
    public GeoModelBlockRenderer(BlockEntityRendererProvider.Context context) {
        super(new GeoModelBlockGeoModel());
    }
}
