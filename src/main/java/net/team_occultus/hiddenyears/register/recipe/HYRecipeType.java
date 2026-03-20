package net.team_occultus.hiddenyears.register.recipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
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

public class HYRecipeType {
    public static final DeferredRegister<RecipeType<?>> REGISTER = DeferredRegister.create(Registries.RECIPE_TYPE, HiddenYears.MODID);

    public static final DeferredHolder<RecipeType<?>,RecipeType<ComplexPotionRecipe>> ComplexPotionRecipeType = REGISTER.register("complex_potion",()->
            RecipeType.simple(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID,"complex_potion")));
    public static final DeferredHolder<RecipeType<?>,RecipeType<CrowBarRecipe>> CrowBarRecipeTYPE = REGISTER.register("crowbar",()->
            RecipeType.simple(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID,"crowbar")));
    public static final DeferredHolder<RecipeType<?>,RecipeType<CrusherRecipe>> CrusherRecipeType = REGISTER.register("crusher",()->
            RecipeType.simple(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID,"crusher")));
    public static final DeferredHolder<RecipeType<?>,RecipeType<HammerRecipe>> HammerRecipeType = REGISTER.register("hammer",()->
            RecipeType.simple(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID,"hammer")));
    public static final DeferredHolder<RecipeType<?>,RecipeType<MagicSmithingTableRecipe>> MagicSmithingTableRecipeType = REGISTER.register("magic_smithing_table",()->
            RecipeType.simple(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID,"magic_smithing_table")));
    public static final DeferredHolder<RecipeType<?>,RecipeType<SawRecipe>> SawRecipeType = REGISTER.register("saw",()->
            RecipeType.simple(ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID,"saw")));
}
