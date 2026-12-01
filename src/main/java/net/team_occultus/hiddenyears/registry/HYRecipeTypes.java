package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.recipe.complexPotion.ComplexPotionRecipe;
import net.team_occultus.hiddenyears.recipe.crowbar.CrowBarRecipe;
import net.team_occultus.hiddenyears.recipe.crusher.CrusherRecipe;
import net.team_occultus.hiddenyears.recipe.hammer.HammerRecipe;
import net.team_occultus.hiddenyears.recipe.magic_smithing_table.MagicSmithingTableRecipe;
import net.team_occultus.hiddenyears.recipe.saw.SawRecipe;

public final class HYRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> REGISTRY = DeferredRegister.create(Registries.RECIPE_TYPE, HiddenYears.MOD_ID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<ComplexPotionRecipe>> COMPLEX_POTION = register("complex_potion");
    public static final DeferredHolder<RecipeType<?>, RecipeType<CrowBarRecipe>> CROWBAR = register("crowbar");
    public static final DeferredHolder<RecipeType<?>, RecipeType<CrusherRecipe>> CRUSHER = register("crusher");
    public static final DeferredHolder<RecipeType<?>, RecipeType<HammerRecipe>> HAMMER = register("hammer");
    public static final DeferredHolder<RecipeType<?>, RecipeType<MagicSmithingTableRecipe>> MAGIC_SMITHING_TABLE = register("magic_smithing_table");
    public static final DeferredHolder<RecipeType<?>, RecipeType<SawRecipe>> SAW = register("saw");

    private static <T extends Recipe<?>> DeferredHolder<RecipeType<?>, RecipeType<T>> register(String id) {
        return REGISTRY.register(id, () -> RecipeType.simple(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, id)));
    }
}
