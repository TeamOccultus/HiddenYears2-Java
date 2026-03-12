package net.team_occultus.hiddenyears.register.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRuby;

@Mod.EventBusSubscriber(modid = HiddenYears.MODID,bus= Mod.EventBusSubscriber.Bus.MOD)
public class HYBossEntityTypes {
    public static final DeferredRegister<EntityType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, HiddenYears.MODID);

    public static final RegistryObject<EntityType<KingRuby>> KingOfRuby = REGISTER.register("king_of_ruby",()->
            EntityType.Builder.of((EntityType.EntityFactory<KingRuby>)KingRuby::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(1.5f,1.9f)
                    .build(HiddenYears.MODID.concat(":king_of_ruby")));
    @SubscribeEvent
    public static void registerAtt(EntityAttributeCreationEvent event){
        event.put(KingOfRuby.get(),KingRuby.createAttributes().build());
    }
}
