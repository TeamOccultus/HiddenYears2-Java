package net.team_occultus.hiddenyears.register.recipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.recipe.complexPotion.ComplexPotionRecipe;

public class HYRecipeType {
    public static final DeferredRegister<RecipeType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, HiddenYears.MODID);

    public static final RegistryObject<RecipeType<ComplexPotionRecipe>> ComplexPotionRecipeType = REGISTER.register("complex_potion",()->
            RecipeType.simple(new ResourceLocation(HiddenYears.MODID,"complex_potion")));
}
