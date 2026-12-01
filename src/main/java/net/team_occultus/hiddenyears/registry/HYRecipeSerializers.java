package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.recipe.ComplexPotionRecipe;
import net.team_occultus.hiddenyears.recipe.CrowBarRecipe;
import net.team_occultus.hiddenyears.recipe.CrusherRecipe;
import net.team_occultus.hiddenyears.recipe.HammerRecipe;
import net.team_occultus.hiddenyears.recipe.MagicSmithingTableRecipe;
import net.team_occultus.hiddenyears.recipe.SawRecipe;

public final class HYRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> REGISTRY = DeferredRegister.create(Registries.RECIPE_SERIALIZER, HiddenYears.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, ComplexPotionRecipe.ComplexPotionRecipeSerializer> COMPLEX_POTION = REGISTRY.register("complex_potion", () -> ComplexPotionRecipe.ComplexPotionRecipeSerializer.INSTANCE);
    public static final DeferredHolder<RecipeSerializer<?>, CrowBarRecipe.CrowBarRecipeSerializer> CROWBAR = REGISTRY.register("crowbar", () -> CrowBarRecipe.CrowBarRecipeSerializer.INSTANCE);
    public static final DeferredHolder<RecipeSerializer<?>, CrusherRecipe.CrusherRecipeSerializer> CRUSHER = REGISTRY.register("crusher", () -> CrusherRecipe.CrusherRecipeSerializer.INSTANCE);
    public static final DeferredHolder<RecipeSerializer<?>, HammerRecipe.HammerRecipeSerializer> HAMMER = REGISTRY.register("hammer", () -> HammerRecipe.HammerRecipeSerializer.INSTANCE);
    public static final DeferredHolder<RecipeSerializer<?>, MagicSmithingTableRecipe.MagicSmithingTableRecipeSerializer> MAGIC_SMITHING_TABLE = REGISTRY.register("magic_smithing_table", () -> MagicSmithingTableRecipe.MagicSmithingTableRecipeSerializer.INSTANCE);
    public static final DeferredHolder<RecipeSerializer<?>, SawRecipe.SawRecipeSerializer> SAW = REGISTRY.register("saw", () -> SawRecipe.SawRecipeSerializer.INSTANCE);
}
