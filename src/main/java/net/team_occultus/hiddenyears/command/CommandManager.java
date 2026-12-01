package net.team_occultus.hiddenyears.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.team_occultus.hiddenyears.HiddenYears;

@EventBusSubscriber
public class CommandManager {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal(HiddenYears.MOD_ID)
                .then(CoinCommand.ROOT)
                .then(JobCommand.ROOT)
                .then(JobLevelCommand.ROOT)
        );
    }
}
