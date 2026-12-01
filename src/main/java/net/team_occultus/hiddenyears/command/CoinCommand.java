package net.team_occultus.hiddenyears.command;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.attachment.JobAttachment;

import java.util.function.ObjIntConsumer;

public final class CoinCommand {
    public static final LiteralArgumentBuilder<CommandSourceStack> ROOT = Commands.literal("coin")
            .then(Commands.literal("get")
                    .executes(CoinCommand::querySelf)
                    .then(Commands.argument("target", EntityArgument.player())
                            .requires(source -> source.hasPermission(2))
                            .executes(CoinCommand::queryTarget)))
            .then(Commands.literal("set")
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(CoinCommand::set))))
            .then(Commands.literal("reduce")
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(CoinCommand::reduce))))
            .then(Commands.literal("add")
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(CoinCommand::add))));

    private static int querySelf(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        JobAttachment.get(player).sendCoinCountMessage(player);
        return 1;
    }

    private static int queryTarget(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = EntityArgument.getPlayer(context, "target");
        int count = JobAttachment.get(player).getCoin();
        player.sendSystemMessage(Component.translatable("message.hiddenyears.coin_get", player.getDisplayName(), count));
        return 1;
    }

    private static int set(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        return modify(context, JobAttachment::setCoin);
    }

    private static int reduce(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        return modify(context, JobAttachment::reduceCoin);
    }

    private static int add(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        return modify(context, JobAttachment::addCoin);
    }

    /**
     * set / reduce / add only differ in the operation applied: resolving the target and reading the
     * amount is shared.
     */
    private static int modify(CommandContext<CommandSourceStack> context, ObjIntConsumer<JobAttachment> action) throws CommandSyntaxException {
        ServerPlayer player = EntityArgument.getPlayer(context, "target");
        action.accept(JobAttachment.get(player), context.getArgument("count", Integer.class));
        return 1;
    }
}
