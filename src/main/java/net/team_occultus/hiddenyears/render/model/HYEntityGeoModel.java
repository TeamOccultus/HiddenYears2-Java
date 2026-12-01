package net.team_occultus.hiddenyears.render.model;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.team_occultus.hiddenyears.HiddenYears;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;

/**
 * Resolves the GeckoLib asset paths from a single name:
 * {@code geo/entity/<name>.geo.json}, {@code animations/entity/<name>.animation.json} and
 * {@code textures/entity/<name>.png}.
 *
 * <p>Both the geometry and the animation files are the untranslated Bedrock files.
 */
public class HYEntityGeoModel<T extends Entity & GeoAnimatable> extends GeoModel<T> {
    private final String name;

    public HYEntityGeoModel(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    protected ResourceLocation texture(T animatable) {
        return locate("textures/entity/" + this.name + ".png");
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return locate("geo/entity/" + this.name + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return this.texture(animatable);
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return locate("animations/entity/" + this.name + ".animation.json");
    }

    private static ResourceLocation locate(String path) {
        return ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, path);
    }
}
