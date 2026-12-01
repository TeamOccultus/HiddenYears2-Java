package net.team_occultus.hiddenyears.recipe;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.brewing.BrewingRecipe;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.team_occultus.hiddenyears.data.ComplexPotionData;
import net.team_occultus.hiddenyears.registry.HYDataComponents;
import net.team_occultus.hiddenyears.registry.HYItems;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Bedrock {@code minecraft:recipe_brewing_container} entries that run in a normal brewing stand.
 * The desert herbpot chain is a plain item chain; the complex potion entry carries over the
 * source potion's effects into {@link ComplexPotionData}.
 */
@EventBusSubscriber
public final class HYBrewingRecipes {

    @SubscribeEvent
    public static void register(RegisterBrewingRecipesEvent event) {
        PotionBrewing.Builder builder = event.getBuilder();

        builder.addRecipe(new BrewingRecipe(Ingredient.of(Items.POTION), Ingredient.of(Items.GOLD_NUGGET), new ItemStack(HYItems.DESERT_HERBPOT.get())));
        builder.addRecipe(new BrewingRecipe(Ingredient.of(Items.POTION), Ingredient.of(Items.SNOWBALL), new ItemStack(HYItems.COOLING_HERBTEA.get())));
        builder.addRecipe(new BrewingRecipe(Ingredient.of(HYItems.DESERT_HERBPOT.get()), Ingredient.of(HYItems.SAND_FISH.get()), new ItemStack(HYItems.DESERT_HERBPOT_CONDUIT.get())));
        builder.addRecipe(new BrewingRecipe(Ingredient.of(HYItems.DESERT_HERBPOT.get()), Ingredient.of(HYItems.SAND_SPIDER_EYE.get()), new ItemStack(HYItems.DESERT_HERBPOT_DROUGHT.get())));
        builder.addRecipe(new BrewingRecipe(Ingredient.of(HYItems.DESERT_HERBPOT.get()), Ingredient.of(HYItems.BLESSING_OF_ISIS_ITEM.get()), new ItemStack(HYItems.DESERT_HERBPOT_RAIN.get())));
        builder.addRecipe(new BrewingRecipe(Ingredient.of(HYItems.DESERT_HERBPOT.get()), Ingredient.of(HYItems.SAND_BONE.get()), new ItemStack(HYItems.DESERT_HERBPOT_RESISTANCE.get())));
        builder.addRecipe(new BrewingRecipe(Ingredient.of(HYItems.DESERT_HERBPOT.get()), Ingredient.of(HYItems.SCORCHED_MEAT.get()), new ItemStack(HYItems.DESERT_HERBPOT_SATURATION.get())));
        builder.addRecipe(new BrewingRecipe(Ingredient.of(HYItems.DESERT_HERBPOT.get()), Ingredient.of(HYItems.SCORPION_PINCERS.get()), new ItemStack(HYItems.DESERT_HERBPOT_SCORPION.get())));
        builder.addRecipe(new BrewingRecipe(Ingredient.of(HYItems.DESERT_HERBPOT.get()), Ingredient.of(HYItems.RABBIT_PAW.get()), new ItemStack(HYItems.DESERT_HERBPOT_STRENGTH.get())));

        builder.addRecipe(COMPLEX_POTION);
    }

    /**
     * {@code potion + magic_origin -> complex_potion}, preserving the source potion effects.
     */
    private static final IBrewingRecipe COMPLEX_POTION = new IBrewingRecipe() {
        @Override
        public boolean isInput(ItemStack input) {
            return input.is(Items.POTION);
        }

        @Override
        public boolean isIngredient(ItemStack ingredient) {
            return ingredient.is(HYItems.MAGIC_ORIGIN.get());
        }

        @Override
        public @NotNull ItemStack getOutput(@NotNull ItemStack input, @NotNull ItemStack ingredient) {
            if (!this.isInput(input) || !this.isIngredient(ingredient)) {
                return ItemStack.EMPTY;
            }
            PotionContents contents = input.get(DataComponents.POTION_CONTENTS);
            if (contents == null) {
                return ItemStack.EMPTY;
            }
            List<MobEffectInstance> effects = new ArrayList<>();
            for (MobEffectInstance instance : contents.getAllEffects()) {
                effects.add(instance);
            }
            ItemStack output = new ItemStack(HYItems.COMPLEX_POTION.get());
            output.set(HYDataComponents.COMPLEX_POTION_DATA.get(), new ComplexPotionData(effects));
            return output;
        }
    };
}
