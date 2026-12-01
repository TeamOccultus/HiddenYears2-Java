package net.team_occultus.hiddenyears.render.entity;

import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.desert.SandcaustSpider;
import org.jetbrains.annotations.NotNull;

public class SandcaustSpiderRenderer extends MobRenderer<SandcaustSpider, SpiderModel<SandcaustSpider>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/sandcaust_spider.png");

    public SandcaustSpiderRenderer(EntityRendererProvider.Context context) {
        super(context, new SpiderModel<>(context.bakeLayer(ModelLayers.SPIDER)), 0.8F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull SandcaustSpider entity) {
        return TEXTURE;
    }
}
