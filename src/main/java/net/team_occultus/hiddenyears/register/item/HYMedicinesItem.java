package net.team_occultus.hiddenyears.register.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.item.medicines.ComplexPotionItem;

public class HYMedicinesItem {
    public static final DeferredRegister<Item> REGISTER = DeferredRegister.createItems(HiddenYears.MODID);
    //complex_potion
    public static final DeferredHolder<Item, ComplexPotionItem> ComplexPotion = REGISTER.register("complex_potion",()->
            new ComplexPotionItem(new Item.Properties()
                    .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE,true)
                    .stacksTo(1)
                    .food(ComplexPotionItem.FOOD_PROPERTIES)
            ));

}
