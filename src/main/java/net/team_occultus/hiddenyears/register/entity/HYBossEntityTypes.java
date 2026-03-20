package net.team_occultus.hiddenyears.register.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRuby;

@EventBusSubscriber(modid = HiddenYears.MODID)
public class HYBossEntityTypes {
    public static final DeferredRegister<EntityType<?>> REGISTER = DeferredRegister.create(Registries.ENTITY_TYPE, HiddenYears.MODID);

    public static final DeferredHolder<EntityType<?>,EntityType<KingRuby>> KingOfRubyType = REGISTER.register("king_of_ruby",()->
            EntityType.Builder.of((EntityType.EntityFactory<KingRuby>)KingRuby::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(1.5f,1.9f)
                    .setTrackingRange(125)
                    .build(HiddenYears.MODID.concat(":king_of_ruby")));
    @SubscribeEvent
    public static void registerAtt(EntityAttributeCreationEvent event){
        event.put(KingOfRubyType.get(),KingRuby.createAttributes().build());
    }
}
