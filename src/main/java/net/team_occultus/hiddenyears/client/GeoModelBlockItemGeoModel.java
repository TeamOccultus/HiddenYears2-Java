package net.team_occultus.hiddenyears.client;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.item.GeoModelBlockItem;
import net.team_occultus.hiddenyears.item.block.GeoModelBlock;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.model.GeoModel;

public class GeoModelBlockItemGeoModel extends GeoModel<GeoModelBlockItem> {
    @Override
    public @NotNull ResourceLocation getModelResource(@NotNull GeoModelBlockItem animatable) {
        return GeoModelBlock.modelPath(GeoModelBlock.idOf(animatable.geoBlock()));
    }

    @Override
    public @NotNull ResourceLocation getTextureResource(@NotNull GeoModelBlockItem animatable) {
        return GeoModelBlock.texturePath(GeoModelBlock.idOf(animatable.geoBlock()));
    }

    @Override
    public @NotNull ResourceLocation getAnimationResource(@NotNull GeoModelBlockItem animatable) {
        return GeoModelBlock.STATIC_ANIMATION;
    }
}
