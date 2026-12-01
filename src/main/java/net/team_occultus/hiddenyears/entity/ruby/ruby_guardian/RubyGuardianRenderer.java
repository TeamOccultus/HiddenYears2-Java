package net.team_occultus.hiddenyears.entity.ruby.ruby_guardian;

import net.minecraft.client.model.IllagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import org.jetbrains.annotations.NotNull;

public class RubyGuardianRenderer extends MobRenderer<RubyGuardian, IllagerModel<RubyGuardian>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/ruby_guardian.png");

    public RubyGuardianRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new IllagerModel<>(pContext.bakeLayer(ModelLayers.PILLAGER)), 0.5f);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull RubyGuardian pEntity) {
        return TEXTURE;
    }
}
