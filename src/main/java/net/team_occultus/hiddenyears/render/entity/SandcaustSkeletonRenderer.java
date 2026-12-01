package net.team_occultus.hiddenyears.render.entity;

import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.desert.SandcaustSkeleton;
import org.jetbrains.annotations.NotNull;

public class SandcaustSkeletonRenderer extends MobRenderer<SandcaustSkeleton, SkeletonModel<SandcaustSkeleton>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/sandcaust_skeleton.png");

    public SandcaustSkeletonRenderer(EntityRendererProvider.Context context) {
        super(context, new SkeletonModel<>(context.bakeLayer(ModelLayers.SKELETON)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull SandcaustSkeleton entity) {
        return TEXTURE;
    }
}
