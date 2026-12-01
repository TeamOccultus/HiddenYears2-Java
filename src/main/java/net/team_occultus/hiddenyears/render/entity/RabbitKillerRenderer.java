package net.team_occultus.hiddenyears.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.RabbitModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.desert.RabbitKiller;
import org.jetbrains.annotations.NotNull;

public class RabbitKillerRenderer extends MobRenderer<RabbitKiller, RabbitModel<RabbitKiller>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/rabbit_killer.png");

    public RabbitKillerRenderer(EntityRendererProvider.Context context) {
        super(context, new RabbitModel<>(context.bakeLayer(ModelLayers.RABBIT)), 0.3F);
    }

    @Override
    protected void scale(@NotNull RabbitKiller entity, @NotNull PoseStack poseStack, float partialTick) {
        poseStack.scale(0.6F, 0.6F, 0.6F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull RabbitKiller entity) {
        return TEXTURE;
    }
}
