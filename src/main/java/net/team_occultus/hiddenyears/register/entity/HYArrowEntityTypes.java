package net.team_occultus.hiddenyears.register.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.arrows.DayLightArrow;

public class HYArrowEntityTypes {
    public static final DeferredRegister<EntityType<?>> REGISTER=DeferredRegister.create(Registries.ENTITY_TYPE, HiddenYears.MODID);
    public static final DeferredHolder<EntityType<?>,EntityType<DayLightArrow>> DayLightArrowType = REGISTER.register("daylight_arrow",()->
            EntityType.Builder.of(DayLightArrow::new,MobCategory.MISC)
                    .sized(0.25f,0.25f)
                    .build("hiddenyears:daylight_arrow"));
    public static void registerClient(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(DayLightArrowType.get(),DayLightArrow.Renderer::new);
    }

}
