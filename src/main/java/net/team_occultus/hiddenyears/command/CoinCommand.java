package net.team_occultus.hiddenyears.command;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.attachment.JobAttachment;

public final class CoinCommand {
    public static final LiteralArgumentBuilder<CommandSourceStack> ROOT = Commands.literal("coin")
            .then(Commands.literal("get")
                    .executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        if (player != null) {
                            JobAttachment.get(player).sendCoinCountMessage(player);
                        }
                        return 1;
                    })
                    .then(Commands.argument("target", EntityArgument.player()).requires(source -> source.hasPermission(2)).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        int count = JobAttachment.get(player).getCoin();
                        player.sendSystemMessage(Component.translatable("message.hiddenyears.coin_get", player.getDisplayName(), count));
                        return 1;
                    }))
            )
            .then(Commands.literal("set").requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(context -> {
                                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                                        JobAttachment hyPlayer = JobAttachment.get(player);
                                        hyPlayer.setCoin(context.getArgument("count", Integer.class));
                                        return 1;
                                    }))))
            .then(Commands.literal("reduce").requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(context -> {
                                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                                        JobAttachment hyPlayer = JobAttachment.get(player);
                                        hyPlayer.reduceCoin(context.getArgument("count", Integer.class));
                                        return 1;
                                    }))))
            .then(Commands.literal("add").requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(context -> {
                                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                                        JobAttachment hyPlayer = JobAttachment.get(player);
                                        hyPlayer.addCoin(context.getArgument("count", Integer.class));
                                        return 1;
                                    }))));
}
