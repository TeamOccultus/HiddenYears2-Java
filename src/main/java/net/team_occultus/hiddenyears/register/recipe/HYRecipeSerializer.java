package net.team_occultus.hiddenyears.register.recipe;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.recipe.complexPotion.ComplexPotionRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.crowbar.CrowBarRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.crusher.CrusherRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.hammer.HammerRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.magic_smithing_table.MagicSmithingTableRecipeSerializer;
import net.team_occultus.hiddenyears.recipe.saw.SawRecipeSerializer;

public class HYRecipeSerializer {
    public static final DeferredRegister<RecipeSerializer<?>> REGISTER= DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, HiddenYears.MODID);

    public static final RegistryObject<ComplexPotionRecipeSerializer> ComplexPotionRecipeSerializer = REGISTER.register("complex_potion",ComplexPotionRecipeSerializer::new);
    public static final RegistryObject<CrowBarRecipeSerializer> CrowBarRecipeSerializer = REGISTER.register("crowbar",CrowBarRecipeSerializer::new);
    public static final RegistryObject<CrusherRecipeSerializer> CrusherRecipeSerializer = REGISTER.register("crusher",CrusherRecipeSerializer::new);
    public static final RegistryObject<HammerRecipeSerializer> HammerRecipeSerializer = REGISTER.register("hammer",HammerRecipeSerializer::new);
    public static final RegistryObject<MagicSmithingTableRecipeSerializer> MagicSmithingTableRecipeSerializer = REGISTER.register("magic_smithing_table", MagicSmithingTableRecipeSerializer::new);
    public static final RegistryObject<SawRecipeSerializer> SawRecipeSerializer = REGISTER.register("saw", SawRecipeSerializer::new);
}
