package net.team_occultus.hiddenyears.entity.ruby.ruby_guardian;

import net.minecraft.client.model.IllagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.IllagerRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;

public class RubyGuardianRenderer extends IllagerRenderer<RubyGuardian> {
    private static final ResourceLocation RUBY_GUARDIAN = new ResourceLocation(HiddenYears.MODID
            ,"textures/entity/ruby_guardian.png");

    public RubyGuardianRenderer(EntityRendererProvider.Context p_174354_) {
        super(p_174354_, new IllagerModel<>(p_174354_.bakeLayer(ModelLayers.PILLAGER)), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this, p_174354_.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(RubyGuardian p_114482_) {
        return RUBY_GUARDIAN;
    }
}
