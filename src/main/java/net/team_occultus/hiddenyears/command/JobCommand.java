package net.team_occultus.hiddenyears.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.job.HYJobType;

import java.util.concurrent.CompletableFuture;

public final class JobCommand {
    public static final SimpleCommandExceptionType ERROR_CANNOT_CHANGE_JOB = new SimpleCommandExceptionType(Component.translatable("message.hiddenyears.cannot_change_the_job"));
    public static final LiteralArgumentBuilder<CommandSourceStack> ROOT = Commands.literal("job")
            .then(Commands.literal("get")
                    .executes(JobCommand::querySelf)
                    .then(Commands.argument("target", EntityArgument.player())
                            .requires(source -> source.hasPermission(2))
                            .executes(JobCommand::queryTarget)))
            .then(Commands.literal("set").then(Commands.argument("target", EntityArgument.player())
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.argument("job", StringArgumentType.greedyString())
                            .suggests(JobCommand::suggestJob)
                            .executes(JobCommand::set))))
            .then(Commands.literal("change_job")
                    .then(Commands.argument("job", StringArgumentType.greedyString())
                            .suggests(JobCommand::suggestPlayerJob)
                            .executes(JobCommand::changeJob)));

    private static CompletableFuture<Suggestions> suggestJob(CommandContext<CommandSourceStack> context, SuggestionsBuilder builder) {
        for (HYJobType type : HYJobType.types()) builder.suggest(type.getId().toString());
        return builder.buildFuture();
    }

    private static CompletableFuture<Suggestions> suggestPlayerJob(CommandContext<CommandSourceStack> context, SuggestionsBuilder builder) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        JobAttachment hyPlayer = JobAttachment.get(player);
        for (HYJobType type : hyPlayer.getJob().getType().willChangeTypes()) builder.suggest(type.getId().toString());
        return builder.buildFuture();
    }

    private static int querySelf(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        player.sendSystemMessage(Component.translatable("message.hiddenyears.job_get1", jobName(player)));
        return 1;
    }

    private static int queryTarget(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = EntityArgument.getPlayer(context, "target");
        player.sendSystemMessage(Component.translatable("message.hiddenyears.job_get", player.getDisplayName(), jobName(player)));
        return 1;
    }

    private static int set(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = EntityArgument.getPlayer(context, "target");
        JobAttachment.get(player).setJobType(player, jobTypeArgument(context), true);
        return 1;
    }

    private static int changeJob(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        JobAttachment hyPlayer = JobAttachment.get(player);
        HYJobType chooseType = jobTypeArgument(context);
        if (hyPlayer.getJob().getType().hasWillChangeType(chooseType) && hyPlayer.getJob().getLevel() == hyPlayer.getJob().getType().getMaxLevel()) {
            hyPlayer.setJobType(player, chooseType, false);
            player.sendSystemMessage(Component.translatable("message.hiddenyears.change_job_tip", chooseType.getStringName()));
        } else throw ERROR_CANNOT_CHANGE_JOB.create();
        return 1;
    }

    private static String jobName(ServerPlayer player) {
        return JobAttachment.get(player).getJob().getType().getStringName();
    }

    private static HYJobType jobTypeArgument(CommandContext<CommandSourceStack> context) {
        return HYJobType.getOType(ResourceLocation.parse(context.getArgument("job", String.class)));
    }
}
