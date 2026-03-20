package net.team_occultus.hiddenyears.register.item;


import net.neoforged.bus.api.IEventBus;

public class HYItems {
    public static void register(IEventBus bus){
        HYTooItems.REGISTER.register(bus);
        HYMaterialItems.REGISTER.register(bus);
    }
}
