package net.team_occultus.hiddenyears.register.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.ruby.ruby_guardian.RubyGuardian;

public class HYRubyEntityTypes {
    public static final DeferredRegister<EntityType<?>> REGISTER=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, HiddenYears.MODID);

    public static final RegistryObject<EntityType<RubyGuardian>> RubyGuardian = REGISTER.register("ruby_guardian",()->
            EntityType.Builder.of((EntityType.EntityFactory<RubyGuardian>) RubyGuardian::new, MobCategory.MISC)
                    .fireImmune()
                    .setTrackingRange(64)
                    .build("hiddenyears:ruby_guardian"));
}
