package net.team_occultus.hiddenyears.util.recipe;

import net.minecraft.core.RegistryAccess;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public interface QuickRecipe<T extends Container> extends net.minecraft.world.item.crafting.Recipe<T> {

    default boolean matches(Container p_44002_, Level p_44003_) {
        return false;
    }
    default ItemStack assemble(Container p_44001_, RegistryAccess p_267165_) {
        return null;
    }

    default boolean canCraftInDimensions(int p_43999_, int p_44000_) {
        return false;
    }

    default @NotNull ItemStack getResultItem(RegistryAccess p_267052_) {
        return null;
    }
}
