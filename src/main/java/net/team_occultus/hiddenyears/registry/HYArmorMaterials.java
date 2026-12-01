package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Armor materials. Stats come from Bedrock 3.1.0-alpha.4 {@code minecraft:wearable.protection} and
 * {@code minecraft:enchantable.value}. Layer textures use {@code textures/models/armor/<name>_layer_1/2.png}.
 * Bedrock has no toughness / knockback resistance, so both stay 0 instead of inventing values.
 */
@SuppressWarnings("unused")
public final class HYArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> REGISTRY =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, HiddenYears.MOD_ID);

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> BONE =
            register("bone", 3, 5, 4, 2, 14, () -> Ingredient.of(Items.BONE));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> CRYSTAL =
            register("crystal", 3, 7, 6, 3, 50, () -> Ingredient.of(HYItems.CRYSTAL_INGOT));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> DRIFT_SAND =
            register("drift_sand", 4, 0, 0, 0, 35, () -> Ingredient.of(Items.SANDSTONE));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> FRIGID_STEEL =
            register("frigid_steel", 3, 9, 7, 3, 14, () -> Ingredient.of(HYItems.FRIGID_STEEL_INGOT));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ISIS_CROWN =
            register("isis_crown", 4, 0, 0, 0, 35, () -> Ingredient.of(Items.SANDSTONE));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ORIGINITE =
            register("originite", 3, 8, 6, 3, 14, () -> Ingredient.of(HYItems.ORIGINITE_INGOT));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> REFINED_ROCK =
            register("refined_rock", 3, 5, 4, 3, 14, () -> Ingredient.of(HYItems.REFINED_ROCK_INGOT));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> RUBY =
            register("ruby", 3, 3, 5, 3, 10, () -> Ingredient.of(HYItems.RUBY_ITEM));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> RUBY_CROWN =
            register("ruby_crown", 10, 0, 0, 0, 10, () -> Ingredient.of(HYItems.RUBY_ITEM));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SILVER =
            register("silver", 3, 6, 5, 3, 14, () -> Ingredient.of(HYItems.SILVER_INGOT));
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> SPARKLING_GOLD =
            register("sparkling_gold", 3, 9, 7, 3, 14, () -> Ingredient.of(HYItems.SPARKLING_GOLD_INGOT));

    private static DeferredHolder<ArmorMaterial, ArmorMaterial> register(String name, int helmet, int chestplate, int leggings, int boots, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        defense.put(ArmorItem.Type.HELMET, helmet);
        defense.put(ArmorItem.Type.CHESTPLATE, chestplate);
        defense.put(ArmorItem.Type.LEGGINGS, leggings);
        defense.put(ArmorItem.Type.BOOTS, boots);
        List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, name)));
        return REGISTRY.register(name, () -> new ArmorMaterial(defense, enchantmentValue, SoundEvents.ARMOR_EQUIP_GENERIC, repairIngredient, layers, 0.0F, 0.0F));
    }
}
