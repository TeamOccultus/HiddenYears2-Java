package net.team_occultus.hiddenyears.register;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.register.block.HYBlock;
import net.team_occultus.hiddenyears.register.block.HYOreBlock;
import net.team_occultus.hiddenyears.register.item.HYMaterialItems;
import net.team_occultus.hiddenyears.register.item.HYMedicinesItem;
import net.team_occultus.hiddenyears.register.item.HYToolItems;
import net.team_occultus.hiddenyears.register.item.HYTreasureItems;
import net.team_occultus.hiddenyears.util.StringIdConcat;

public class HYTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER =DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HiddenYears.MODID);

    private static final StringIdConcat quick  =new StringIdConcat("tab");

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> BlockTab = REGISTER.register(quick.getId("block"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("block")))
                    .icon(()->new ItemStack(HYBlock.MagicSmithingTableItem.get()))
                    .displayItems((i1,output)->{
                        for(DeferredHolder<Item,? extends Item> item: HYBlock.REGISTER2.getEntries()){
                            output.accept(item.get());
                        }
                        for (DeferredHolder<Item,? extends Item> item : HYOreBlock.REGISTER2.getEntries()) {
                            output.accept(item.get());
                        }
                    })
                    .build());

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> EquipmentTab = REGISTER.register(quick.getId("equipment"), ()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("equipment")))
                    .displayItems((i,output)->{
                        for(DeferredHolder<Item,? extends Item> equipment: HYToolItems.REGISTER.getEntries()){
                            output.accept(equipment.get());
                        }
                    })
                    .icon(()->new ItemStack(HYToolItems.OriginiteSword.get()))
                    .build());

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> FoodTab = REGISTER.register(quick.getId("food"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("food")))
                    .displayItems((i,output)->{

                    })
                    .build());

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> ItemTab = REGISTER.register(quick.getId("item"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("item")))
                    .icon(()->HYMaterialItems.CoalDust.get().getDefaultInstance())
                    .displayItems((i,output)->{
                       for(DeferredHolder<Item,? extends Item> item:HYMaterialItems.REGISTER.getEntries()){
                           output.accept(item.get());
                       }
                       for(DeferredHolder<Item,? extends Item> item:HYMedicinesItem.REGISTER.getEntries()){
                           output.accept(item.get());
                       }
                       for(DeferredHolder<Item,? extends Item> item: HYTreasureItems.REGISTER.getEntries()){
                           output.accept(item.get());
                       }
                    })
                    .build());
}
