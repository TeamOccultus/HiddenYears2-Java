package net.team_occultus.hiddenyears.register.recipe;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.recipe.complexPotion.ComplexPotionRecipeSerializer;

public class HYRecipeSerializer {
    public static final DeferredRegister<RecipeSerializer<?>> REGISTER= DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, HiddenYears.MODID);

    public static final RegistryObject<ComplexPotionRecipeSerializer> ComplexPotionRecipeSerializer = REGISTER.register("complex_potion",ComplexPotionRecipeSerializer::new);
}
