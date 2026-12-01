package net.team_occultus.hiddenyears.mixin;

import com.google.common.collect.Multimap;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.team_occultus.hiddenyears.mixin_use.HYRMangerGet;
import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(RecipeManager.class)
@Implements(value = @Interface(iface = HYRMangerGet.class, prefix = "hy$"))
public abstract class RecipeManagerMixin {
    @Shadow
    private Multimap<RecipeType<?>, RecipeHolder<?>> byType;

    public Multimap<RecipeType<?>, RecipeHolder<?>> hy$getByType() {
        return this.byType;
    }
}
