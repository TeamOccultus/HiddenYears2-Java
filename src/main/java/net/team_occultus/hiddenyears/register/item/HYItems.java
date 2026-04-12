package net.team_occultus.hiddenyears.register.item;


import net.neoforged.bus.api.IEventBus;

public class HYItems {
    public static void register(IEventBus bus){
        HYToolItems.REGISTER.register(bus);
        HYMaterialItems.REGISTER.register(bus);
        HYMedicinesItem.REGISTER.register(bus);
        HYWeaponItems.REGISTER.register(bus);
        HYTreasureItems.REGISTER.register(bus);
    }

}
