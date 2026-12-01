package net.team_occultus.hiddenyears.command;

import net.minecraft.commands.Commands;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.team_occultus.hiddenyears.HiddenYears;

@EventBusSubscriber
public class CommandManager {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal(HiddenYears.MOD_ID)
                .then(CoinCommand.ROOT)
                .then(JobCommand.ROOT)
                .then(JobLevelCommand.ROOT)
        );
    }
}
