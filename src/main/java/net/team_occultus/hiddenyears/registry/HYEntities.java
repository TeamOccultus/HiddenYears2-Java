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
import net.team_occultus.hiddenyears.entity.DayLightArrow;
import net.team_occultus.hiddenyears.entity.KingRuby;
import net.team_occultus.hiddenyears.entity.RubyGuardian;
import net.team_occultus.hiddenyears.entity.desert.*;

@EventBusSubscriber
public final class HYEntities {
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, HiddenYears.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<DayLightArrow>> DAY_LIGHT_ARROW = register("daylight_arrow", EntityType.Builder.of(DayLightArrow::new, MobCategory.MISC).sized(0.25f, 0.25f));
    public static final DeferredHolder<EntityType<?>, EntityType<KingRuby>> KING_OF_RUBY = register("king_of_ruby", EntityType.Builder.of((EntityType.EntityFactory<KingRuby>) KingRuby::new, MobCategory.MONSTER).fireImmune().sized(1.5f, 1.9f).setTrackingRange(125));
    public static final DeferredHolder<EntityType<?>, EntityType<RubyGuardian>> RUBY_GUARDIAN = register("ruby_guardian", EntityType.Builder.of((EntityType.EntityFactory<RubyGuardian>) RubyGuardian::new, MobCategory.MISC).fireImmune().setTrackingRange(64));

    // entities/desert/*.json
    public static final DeferredHolder<EntityType<?>, EntityType<DriftSandSoldier>> DRIFT_SAND_SOLDIER = register("drift_sand_soldier", EntityType.Builder.<DriftSandSoldier>of(DriftSandSoldier::new, MobCategory.MONSTER).sized(0.6f, 1.9f));
    public static final DeferredHolder<EntityType<?>, EntityType<DriftSandBodyguard>> DRIFT_SAND_BODYGUARD = register("drift_sand_bodyguard", EntityType.Builder.<DriftSandBodyguard>of(DriftSandBodyguard::new, MobCategory.MONSTER).sized(0.6f, 1.9f));
    public static final DeferredHolder<EntityType<?>, EntityType<DriftSandSergeant>> DRIFT_SAND_SERGEANT = register("drift_sand_sergeant", EntityType.Builder.<DriftSandSergeant>of(DriftSandSergeant::new, MobCategory.MONSTER).sized(0.6f, 1.9f));
    public static final DeferredHolder<EntityType<?>, EntityType<DriftSandShooter>> DRIFT_SAND_SHOOTER = register("drift_sand_shooter", EntityType.Builder.<DriftSandShooter>of(DriftSandShooter::new, MobCategory.MONSTER).sized(0.6f, 1.9f));
    public static final DeferredHolder<EntityType<?>, EntityType<Mummy>> MUMMY = register("mummy", EntityType.Builder.<Mummy>of(Mummy::new, MobCategory.MONSTER).sized(0.6f, 1.9f));
    public static final DeferredHolder<EntityType<?>, EntityType<Scorpion>> SCORPION = register("scorpion", EntityType.Builder.<Scorpion>of(Scorpion::new, MobCategory.MONSTER).sized(1.0f, 0.5f));
    public static final DeferredHolder<EntityType<?>, EntityType<SandcaustCreeper>> SANDCAUST_CREEPER = register("sandcaust_creeper", EntityType.Builder.<SandcaustCreeper>of(SandcaustCreeper::new, MobCategory.MONSTER).sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<?>, EntityType<SandcaustSilverfish>> SANDCAUST_SILVERFISH = register("sandcaust_silverfish", EntityType.Builder.<SandcaustSilverfish>of(SandcaustSilverfish::new, MobCategory.MONSTER).sized(0.4f, 0.3f));
    public static final DeferredHolder<EntityType<?>, EntityType<SandcaustSkeleton>> SANDCAUST_SKELETON = register("sandcaust_skeleton", EntityType.Builder.<SandcaustSkeleton>of(SandcaustSkeleton::new, MobCategory.MONSTER).sized(0.6f, 1.9f));
    public static final DeferredHolder<EntityType<?>, EntityType<SandcaustSpider>> SANDCAUST_SPIDER = register("sandcaust_spider", EntityType.Builder.<SandcaustSpider>of(SandcaustSpider::new, MobCategory.MONSTER).sized(1.4f, 0.9f));
    public static final DeferredHolder<EntityType<?>, EntityType<RabbitKiller>> RABBIT_KILLER = register("rabbit_killer", EntityType.Builder.<RabbitKiller>of(RabbitKiller::new, MobCategory.CREATURE).sized(0.4f, 0.4f));

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String id, EntityType.Builder<T> builder) {
        return REGISTRY.register(id, () -> builder.build(id));
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(KING_OF_RUBY.get(), KingRuby.createAttributes().build());
        event.put(RUBY_GUARDIAN.get(), RubyGuardian.createAttributes().build());

        event.put(DRIFT_SAND_SOLDIER.get(), DriftSandSoldier.createAttributes().build());
        event.put(DRIFT_SAND_BODYGUARD.get(), DriftSandBodyguard.createAttributes().build());
        event.put(DRIFT_SAND_SERGEANT.get(), DriftSandSergeant.createAttributes().build());
        event.put(DRIFT_SAND_SHOOTER.get(), DriftSandShooter.createAttributes().build());
        event.put(MUMMY.get(), Mummy.createAttributes().build());
        event.put(SCORPION.get(), Scorpion.createAttributes().build());
        event.put(SANDCAUST_CREEPER.get(), SandcaustCreeper.createAttributes().build());
        event.put(SANDCAUST_SILVERFISH.get(), SandcaustSilverfish.createAttributes().build());
        event.put(SANDCAUST_SKELETON.get(), SandcaustSkeleton.createAttributes().build());
        event.put(SANDCAUST_SPIDER.get(), SandcaustSpider.createAttributes().build());
        event.put(RABBIT_KILLER.get(), RabbitKiller.createAttributes().build());
    }
}
