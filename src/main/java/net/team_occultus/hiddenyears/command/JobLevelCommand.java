package net.team_occultus.hiddenyears.command;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.job.HYJob;

public final class JobLevelCommand {
    public static final SimpleCommandExceptionType ERROR_OVER_MAX_LEVEL = new SimpleCommandExceptionType(Component.translatable("message.hiddenyears.error_over_max_level"));
    public static final LiteralArgumentBuilder<CommandSourceStack> ROOT = Commands.literal("job_level")
            .then(Commands.literal("get")
                    .executes(JobLevelCommand::querySelf)
                    .then(Commands.argument("target", EntityArgument.player())
                            .requires(source -> source.hasPermission(2))
                            .executes(JobLevelCommand::queryTarget)))
            .then(Commands.literal("upgrade")
                    .then(Commands.argument("count", IntegerArgumentType.integer())
                            .executes(JobLevelCommand::upgrade)))
            .then(Commands.literal("set").then(Commands.argument("target", EntityArgument.player())
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.argument("level", IntegerArgumentType.integer())
                            .executes(JobLevelCommand::set))));

    private static int querySelf(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        return showLevel(context.getSource().getPlayerOrException());
    }

    private static int queryTarget(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        return showLevel(EntityArgument.getPlayer(context, "target"));
    }

    /**
     * {@code job_level get} prints the same line for yourself and for a target, so both share this.
     */
    private static int showLevel(ServerPlayer player) {
        int level = JobAttachment.get(player).getJob().getLevel();
        player.sendSystemMessage(Component.translatable("message.hiddenyears.job_level_get", player.getDisplayName(), level));
        return 1;
    }

    private static int upgrade(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        JobAttachment hyPlayer = JobAttachment.get(player);
        HYJob job = hyPlayer.getJob();
        int countLevel = context.getArgument("count", Integer.class);
        int canUpgrade = job.getCanUpgradeLevel(countLevel);
        if (canUpgrade != countLevel) {
            throw ERROR_OVER_MAX_LEVEL.create();
        }
        int okLevel = 0;
        for (int i = 0; i < canUpgrade; ++i) {
            if (!job.upGrade(player)) break;
            else ++okLevel;
        }
        player.sendSystemMessage(Component.translatable("ui.job.upgrade.result", countLevel, okLevel));
        return 1;
    }

    private static int set(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = EntityArgument.getPlayer(context, "target");
        JobAttachment hyPlayer = JobAttachment.get(player);
        HYJob job = hyPlayer.getJob();
        int level = context.getArgument("level", Integer.class);
        if (level <= job.getType().getMaxLevel()) job.setLevel(level);
        else throw ERROR_OVER_MAX_LEVEL.create();
        return 1;
    }
}
