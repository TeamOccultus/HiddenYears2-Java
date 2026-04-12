package net.team_occultus.hiddenyears.event;

import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public class HYFirstPlayerLoginEvent extends PlayerEvent.PlayerLoggedInEvent {
    public HYFirstPlayerLoginEvent(Player player) {
        super(player);
    }

}
