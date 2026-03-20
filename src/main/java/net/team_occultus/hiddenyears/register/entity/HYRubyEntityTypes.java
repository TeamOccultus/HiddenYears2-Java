package net.team_occultus.hiddenyears.register.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.ruby.ruby_guardian.RubyGuardian;

@EventBusSubscriber(modid = HiddenYears.MODID,value = Dist.CLIENT)
public class HYRubyEntityTypes {
    public static final DeferredRegister<EntityType<?>> REGISTER=DeferredRegister.create(Registries.ENTITY_TYPE, HiddenYears.MODID);

    public static final DeferredHolder<EntityType<?>,EntityType<RubyGuardian>> RubyGuardianType = REGISTER.register("ruby_guardian",()->
            EntityType.Builder.of((EntityType.EntityFactory<RubyGuardian>) RubyGuardian::new, MobCategory.MISC)
                    .fireImmune()
                    .setTrackingRange(64)
                    .build("hiddenyears:ruby_guardian"));

    @SubscribeEvent
    public static void registerAtt(EntityAttributeCreationEvent event){
        event.put(RubyGuardianType.get(), RubyGuardian.createAttributes().build());
    }
}
