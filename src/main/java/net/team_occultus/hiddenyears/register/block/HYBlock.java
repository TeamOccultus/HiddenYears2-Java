package net.team_occultus.hiddenyears.register.block;

import net.minecraftforge.eventbus.api.IEventBus;

public class HYBlock {
    public static void register(IEventBus bus){
        HYOreBlock.register(bus);
    }
}
