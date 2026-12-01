package net.team_occultus.hiddenyears.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.job.HYJobType;

public final class JobCommand {
    public static final SimpleCommandExceptionType ERROR_CANNOT_CHANGE_JOB = new SimpleCommandExceptionType(Component.translatable("message.hiddenyears.cannot_change_the_job"));
    public static final LiteralArgumentBuilder<CommandSourceStack> ROOT = Commands.literal("job")
            .then(Commands.literal("get")
                    .executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        if (player != null) {
                            String name = JobAttachment.get(player).getJob().getType().getStringName();
                            player.sendSystemMessage(Component.translatable("message.hiddenyears.job_get1", name));
                        }
                        return 1;
                    })
                    .then(Commands.argument("target", EntityArgument.player()).requires(source -> source.hasPermission(2)).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        String name = JobAttachment.get(player).getJob().getType().getStringName();
                        player.sendSystemMessage(Component.translatable("message.hiddenyears.job_get", player.getDisplayName(), name));
                        return 1;
                    }))
            )
            .then(Commands.literal("set").then(Commands.argument("target", EntityArgument.player())
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.argument("job", StringArgumentType.greedyString()).suggests((context, builder) -> {
                        for (HYJobType type : HYJobType.types()) {
                            builder.suggest(type.getId().toString());
                        }
                        return builder.buildFuture();
                    }).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        JobAttachment hyPlayer = JobAttachment.get(player);
                        hyPlayer.setJobType(player, HYJobType.getOType(ResourceLocation.parse(context.getArgument("job", String.class))), true);
                        return 1;
                    }))))
            .then(Commands.literal("change_job").then(Commands.argument("job", StringArgumentType.greedyString())
                    .suggests(((context, builder) -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        JobAttachment hyPlayer = JobAttachment.get(player);
                        HYJobType type = hyPlayer.getJob().getType();
                        for (HYJobType type1 : type.willChangeTypes()) {
                            builder.suggest(type1.getId().toString());
                        }
                        return builder.buildFuture();
                    })).executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        JobAttachment hyPlayer = JobAttachment.get(player);
                        HYJobType chooseType = HYJobType.getOType(ResourceLocation.parse(context.getArgument("job", String.class)));
                        if (hyPlayer.getJob().getType().hasWillChangeType(chooseType) && hyPlayer.getJob().getLevel() == hyPlayer.getJob().getType().getMaxLevel()) {
                            hyPlayer.setJobType(player, chooseType, false);
                            player.sendSystemMessage(Component.translatable("message.hiddenyears.change_job_tip", chooseType.getStringName()));
                        } else throw ERROR_CANNOT_CHANGE_JOB.create();
                        return 1;
                    })));
}
