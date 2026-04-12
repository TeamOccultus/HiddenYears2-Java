package net.team_occultus.hiddenyears.mixin_use;

import com.google.common.collect.Multimap;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;


public interface HYRMangerGet {
    Multimap<RecipeType<?>, RecipeHolder<?>> getByType();
}
