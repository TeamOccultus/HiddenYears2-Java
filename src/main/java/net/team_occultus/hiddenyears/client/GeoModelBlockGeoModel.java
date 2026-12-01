package net.team_occultus.hiddenyears.client;

import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.item.block.GeoModelBlock;
import net.team_occultus.hiddenyears.item.block.GeoModelBlockEntity;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.model.GeoModel;

public class GeoModelBlockGeoModel extends GeoModel<GeoModelBlockEntity> {
    @Override
    public @NotNull ResourceLocation getModelResource(@NotNull GeoModelBlockEntity animatable) {
        if (animatable.getBlockState().getBlock() instanceof GeoModelBlock block) {
            return block.geoModel(animatable.getBlockState());
        }
        return GeoModelBlock.modelPath(GeoModelBlock.idOf(animatable.getBlockState().getBlock()));
    }

    @Override
    public @NotNull ResourceLocation getTextureResource(@NotNull GeoModelBlockEntity animatable) {
        if (animatable.getBlockState().getBlock() instanceof GeoModelBlock block) {
            return block.geoTexture(animatable.getBlockState());
        }
        return GeoModelBlock.texturePath(GeoModelBlock.idOf(animatable.getBlockState().getBlock()));
    }

    @Override
    public @NotNull ResourceLocation getAnimationResource(@NotNull GeoModelBlockEntity animatable) {
        return GeoModelBlock.STATIC_ANIMATION;
    }
}
