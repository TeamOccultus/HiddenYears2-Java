package net.team_occultus.hiddenyears.mixin;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.mixin_use.HYArrowControl;
import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractArrow.class)
@Implements(@Interface(iface = HYArrowControl.class, prefix = "hy$"))
public abstract class AbstractArrowMixin {
    @Unique
    private int[] hy$critDamage;
    @Unique
    private boolean hy$old1 = true;

    @Inject(method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;)V"
            , at = @At("RETURN"))
    public void initArrow(EntityType<? extends Entity> p_331098_, Level p_331626_, CallbackInfo ci) {
        this.hy$critDamage = new int[2];
    }

    public void hy$setCritScope(int min, int addMin) {
        this.hy$critDamage[0] = min;
        this.hy$critDamage[1] = addMin;
        this.hy$old1 = false;
    }

    public int[] hy$getValue() {
        return this.hy$critDamage;
    }

    @Redirect(method = "onHitEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"))
    public int arrowHit(RandomSource instance, int i) {
        if (this.hy$old1) {
            return i;
        } else return instance.nextInt(this.hy$critDamage[1]) + this.hy$critDamage[0];
    }

}
