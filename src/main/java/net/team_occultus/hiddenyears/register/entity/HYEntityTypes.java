package net.team_occultus.hiddenyears.register.entity;


import net.neoforged.bus.api.IEventBus;

public class HYEntityTypes {
    public static void  register(IEventBus bus){
        HYArrowEntityTypes.REGISTER.register(bus);
        HYBossEntityTypes.REGISTER.register(bus);
        HYRubyEntityTypes.REGISTER.register(bus);
    }
}
