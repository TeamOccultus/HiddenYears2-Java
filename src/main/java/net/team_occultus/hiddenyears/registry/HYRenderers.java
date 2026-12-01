package net.team_occultus.hiddenyears.registry;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.client.GeoModelBlockRenderer;
import net.team_occultus.hiddenyears.entity.DayLightArrow;
import net.team_occultus.hiddenyears.entity.RubyGuardianRenderer;
import net.team_occultus.hiddenyears.entity.desert.Mummy;
import net.team_occultus.hiddenyears.entity.desert.SandcaustSilverfish;
import net.team_occultus.hiddenyears.render.entity.*;
import net.team_occultus.hiddenyears.render.model.HYEntityGeoModel;

@EventBusSubscriber(Dist.CLIENT)
public final class HYRenderers {
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(HYEntities.DAY_LIGHT_ARROW.get(), DayLightArrow.Renderer::new);
        event.registerEntityRenderer(HYEntities.KING_OF_RUBY.get(), KingRubyRender::new);
        event.registerEntityRenderer(HYEntities.RUBY_GUARDIAN.get(), RubyGuardianRenderer::new);

        event.registerEntityRenderer(HYEntities.DRIFT_SAND_SOLDIER.get(), context -> new HYEntityGeoRenderer<>(context, new HYEntityGeoModel<>("drift_sand_soldier")));
        event.registerEntityRenderer(HYEntities.DRIFT_SAND_BODYGUARD.get(), context -> new HYEntityGeoRenderer<>(context, new HYEntityGeoModel<>("drift_sand_bodyguard")));
        event.registerEntityRenderer(HYEntities.DRIFT_SAND_SERGEANT.get(), context -> new HYEntityGeoRenderer<>(context, new HYEntityGeoModel<>("drift_sand_sergeant")));
        event.registerEntityRenderer(HYEntities.DRIFT_SAND_SHOOTER.get(), context -> new HYEntityGeoRenderer<>(context, new HYEntityGeoModel<>("drift_sand_shooter")));
        event.registerEntityRenderer(HYEntities.SCORPION.get(), context -> new HYEntityGeoRenderer<>(context, new HYEntityGeoModel<>("scorpion")));
        event.registerEntityRenderer(HYEntities.SANDCAUST_CREEPER.get(), context -> new HYEntityGeoRenderer<>(context, new HYEntityGeoModel<>("sandcaust_creeper")));
        event.registerEntityRenderer(HYEntities.MUMMY.get(), context -> new HYEntityGeoRenderer<>(context, new HYEntityGeoModel<Mummy>("mummy") {
            @Override
            protected ResourceLocation texture(Mummy mummy) {
                return switch (mummy.getVariant()) {
                    case 1 ->
                            ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/mummy_female.png");
                    case 2 ->
                            ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/mummy_intact.png");
                    default -> super.texture(mummy);
                };
            }
        }));
        event.registerEntityRenderer(HYEntities.SANDCAUST_SILVERFISH.get(), context -> new HYEntityGeoRenderer<>(context, new HYEntityGeoModel<SandcaustSilverfish>("sandcaust_silverfish") {
            @Override
            protected ResourceLocation texture(SandcaustSilverfish silverfish) {
                return silverfish.getVariant() == 0
                        ? super.texture(silverfish)
                        : ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/fancy_sandcaust_silverfish.png");
            }
        }));

        event.registerEntityRenderer(HYEntities.SANDCAUST_SKELETON.get(), SandcaustSkeletonRenderer::new);
        event.registerEntityRenderer(HYEntities.SANDCAUST_SPIDER.get(), SandcaustSpiderRenderer::new);
        event.registerEntityRenderer(HYEntities.RABBIT_KILLER.get(), RabbitKillerRenderer::new);

        event.registerBlockEntityRenderer(HYBlockEntities.GEO_MODEL_BLOCK.get(), GeoModelBlockRenderer::new);
    }

    @SubscribeEvent
    public static void registerBlockRenderTypes(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.DARKISH_RED_FLOWER.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.BLUE_HYACINTH.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.BLUE_HYDRANGEA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.CAMELLIA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.DAYLIGHT_ROSE.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.ENDLESS_SUMMER.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.FLOWER_OF_LUNAMUTATIO.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.IRIS.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.PINK_HYDRANGEA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.PURPLE_HYACINTH.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.SNOW_LILY_OF_THE_VALLEY.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.THISTLE.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.WHITE_HYACINTH.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(HYBlocks.WHITE_HYDRANGEA.get(), RenderType.cutout());
        });
    }
}
