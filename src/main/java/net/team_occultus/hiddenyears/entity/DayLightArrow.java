package net.team_occultus.hiddenyears.entity;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.mixin_use.HYArrowControl;
import net.team_occultus.hiddenyears.registry.HYItems;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

public class DayLightArrow extends AbstractArrow {
    private static final Random randomBaseDamage = new Random();

    public DayLightArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
        this.setBaseDamage(randomBaseDamage.nextDouble(3) + 3);
        HYArrowControl control = ((HYArrowControl) this);
        control.setCritScope(11, 2);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isInLava()) this.discard();
    }

    @Override
    protected void doPostHurtEffects(@NotNull LivingEntity entity) {
        super.doPostHurtEffects(entity);
        if (!entity.fireImmune()) entity.igniteForSeconds(5f);
    }

    @Override
    protected @NotNull ItemStack getDefaultPickupItem() {
        return HYItems.DAY_LIGHT_ARROW.get().getDefaultInstance();
    }

    public static class Renderer extends ArrowRenderer<DayLightArrow> {
        public Renderer(EntityRendererProvider.Context context) {
            super(context);
        }

        private static final ResourceLocation TEXTURE_LOCATION = ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/entity/daylight_arrow.png");

        @Override
        public @NotNull ResourceLocation getTextureLocation(@NotNull DayLightArrow dayLightArrow) {
            return TEXTURE_LOCATION;
        }
    }
}
