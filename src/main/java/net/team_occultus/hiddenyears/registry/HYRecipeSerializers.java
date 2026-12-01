package net.team_occultus.hiddenyears.registry;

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

public final class HYRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> REGISTRY = DeferredRegister.create(Registries.RECIPE_SERIALIZER, HiddenYears.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, ComplexPotionRecipeSerializer> COMPLEX_POTION = REGISTRY.register("complex_potion", ComplexPotionRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>, CrowBarRecipeSerializer> CROWBAR = REGISTRY.register("crowbar", CrowBarRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>, CrusherRecipeSerializer> CRUSHER = REGISTRY.register("crusher", CrusherRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>, HammerRecipeSerializer> HAMMER = REGISTRY.register("hammer", HammerRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>, MagicSmithingTableRecipeSerializer> MAGIC_SMITHING_TABLE = REGISTRY.register("magic_smithing_table", MagicSmithingTableRecipeSerializer::new);
    public static final DeferredHolder<RecipeSerializer<?>, SawRecipeSerializer> SAW = REGISTRY.register("saw", SawRecipeSerializer::new);
}
