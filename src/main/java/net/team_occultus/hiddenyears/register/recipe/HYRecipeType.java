package net.team_occultus.hiddenyears.register.recipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.recipe.complexPotion.ComplexPotionRecipe;
import net.team_occultus.hiddenyears.recipe.crowbar.CrowBarRecipe;
import net.team_occultus.hiddenyears.recipe.crusher.CrusherRecipe;
import net.team_occultus.hiddenyears.recipe.hammer.HammerRecipe;
import net.team_occultus.hiddenyears.recipe.magic_smithing_table.MagicSmithingTableRecipe;
import net.team_occultus.hiddenyears.recipe.saw.SawRecipe;

public class HYRecipeType {
    public static final DeferredRegister<RecipeType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, HiddenYears.MODID);

    public static final RegistryObject<RecipeType<ComplexPotionRecipe>> ComplexPotionRecipeType = REGISTER.register("complex_potion",()->
            RecipeType.simple(new ResourceLocation(HiddenYears.MODID,"complex_potion")));
    public static final RegistryObject<RecipeType<CrowBarRecipe>> CrowBarRecipeTYPE = REGISTER.register("crowbar",()->
            RecipeType.simple(new ResourceLocation(HiddenYears.MODID,"crowbar")));
    public static final RegistryObject<RecipeType<CrusherRecipe>> CrusherRecipeType = REGISTER.register("crusher",()->
            RecipeType.simple(new ResourceLocation(HiddenYears.MODID,"crusher")));
    public static final RegistryObject<RecipeType<HammerRecipe>> HammerRecipeType = REGISTER.register("hammer",()->
            RecipeType.simple(new ResourceLocation(HiddenYears.MODID,"hammer")));
    public static final RegistryObject<RecipeType<MagicSmithingTableRecipe>> MagicSmithingTableRecipeType = REGISTER.register("magic_smithing_table",()->
            RecipeType.simple(new ResourceLocation(HiddenYears.MODID,"magic_smithing_table")));
    public static final RegistryObject<RecipeType<SawRecipe>> SawRecipeType = REGISTER.register("saw",()->
            RecipeType.simple(new ResourceLocation(HiddenYears.MODID,"saw")));
}
