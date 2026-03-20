package net.team_occultus.hiddenyears.register.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.arrows.BreezeArrow;

public class HYArrowEntityTypes {
    public static final DeferredRegister<EntityType<?>> REGISTER=DeferredRegister.create(Registries.ENTITY_TYPE, HiddenYears.MODID);

    public static final DeferredHolder<EntityType<?>,EntityType<BreezeArrow>> BreezeArrowType = REGISTER.register("breeze_arrow",()->
            EntityType.Builder.of(BreezeArrow::new, MobCategory.MISC)
                    .fireImmune()
                    .build("hiddenyears:breeze_arrow"));

}
