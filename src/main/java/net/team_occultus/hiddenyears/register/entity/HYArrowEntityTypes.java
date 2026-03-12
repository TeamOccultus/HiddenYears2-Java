package net.team_occultus.hiddenyears.register.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.arrows.BreezeArrow;

public class HYArrowEntityTypes {
    public static final DeferredRegister<EntityType<?>> REGISTER=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, HiddenYears.MODID);

    public static final RegistryObject<EntityType<BreezeArrow>> BreezeArrow = REGISTER.register("breeze_arrow",()->
            EntityType.Builder.of(BreezeArrow::new, MobCategory.MISC)
                    .fireImmune()
                    .setTrackingRange(125)
                    .build("hiddenyears:breeze_arrow"));

}
