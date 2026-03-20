package net.team_occultus.hiddenyears.register.recipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.recipe.complexPotion.ComplexPotionRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.crowbar.CrowBarRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.crusher.CrusherRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.hammer.HammerRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.magic_smithing_table.MagicSmithingTableRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.saw.SawRecipeSerializer;

public class HYRecipeSerializer {
    public static final DeferredRegister<RecipeSerializer<?>> REGISTER= DeferredRegister.create(Registries.RECIPE_SERIALIZER, HiddenYears.MODID);
    public static final DeferredHolder<RecipeSerializer<?>,ComplexPotionRecipeSerializer> ComplexPotionRecipeSerializer = REGISTER.register("complex_potion",ComplexPotionRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>,CrowBarRecipeSerializer> CrowBarRecipeSerializer = REGISTER.register("crowbar",CrowBarRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>,CrusherRecipeSerializer> CrusherRecipeSerializer = REGISTER.register("crusher",CrusherRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>,HammerRecipeSerializer> HammerRecipeSerializer = REGISTER.register("hammer",HammerRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>,MagicSmithingTableRecipeSerializer> MagicSmithingTableRecipeSerializer = REGISTER.register("magic_smithing_table", MagicSmithingTableRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>,SawRecipeSerializer> SawRecipeSerializer = REGISTER.register("saw", SawRecipeSerializer::new);
}
