package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.entity.arrows.DayLightArrow;
import net.team_occultus.hiddenyears.entity.boss.kiny_ruby.KingRuby;
import net.team_occultus.hiddenyears.entity.ruby.ruby_guardian.RubyGuardian;

@EventBusSubscriber
public final class HYEntities {
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, HiddenYears.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<DayLightArrow>> DAY_LIGHT_ARROW = register("daylight_arrow", EntityType.Builder.of(DayLightArrow::new, MobCategory.MISC).sized(0.25f, 0.25f));
    public static final DeferredHolder<EntityType<?>, EntityType<KingRuby>> KING_OF_RUBY = register("king_of_ruby", EntityType.Builder.of((EntityType.EntityFactory<KingRuby>) KingRuby::new, MobCategory.MONSTER).fireImmune().sized(1.5f, 1.9f).setTrackingRange(125));
    public static final DeferredHolder<EntityType<?>, EntityType<RubyGuardian>> RUBY_GUARDIAN = register("ruby_guardian", EntityType.Builder.of((EntityType.EntityFactory<RubyGuardian>) RubyGuardian::new, MobCategory.MISC).fireImmune().setTrackingRange(64));

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String id, EntityType.Builder<T> builder) {
        return REGISTRY.register(id, () -> builder.build(id));
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(KING_OF_RUBY.get(), KingRuby.createAttributes().build());
        event.put(RUBY_GUARDIAN.get(), RubyGuardian.createAttributes().build());
    }
}
