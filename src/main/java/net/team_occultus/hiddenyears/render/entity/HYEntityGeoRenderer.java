package net.team_occultus.hiddenyears.render.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

/**
 * Thin {@link GeoEntityRenderer} wrapper so every translated mob can be registered with a
 * lambda instead of its own renderer class.
 */
public class HYEntityGeoRenderer<T extends Entity & GeoAnimatable> extends GeoEntityRenderer<T> {
    public HYEntityGeoRenderer(EntityRendererProvider.Context context, GeoModel<T> model) {
        super(context, model);
    }
}
