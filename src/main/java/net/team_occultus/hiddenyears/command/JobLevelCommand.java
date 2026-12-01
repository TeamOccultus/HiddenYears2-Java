package net.team_occultus.hiddenyears.command;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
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
                    .executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        if (player != null) {
                            int level = JobAttachment.get(player).getJob().getLevel();
                            player.sendSystemMessage(Component.translatable("message.hiddenyears.job_level_get", player.getDisplayName(), level));
                        }
                        return 1;
                    })
                    .then(Commands.argument("target", EntityArgument.player()).requires(source -> source.hasPermission(2)).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        int level = JobAttachment.get(player).getJob().getLevel();
                        player.sendSystemMessage(Component.translatable("message.hiddenyears.job_level_get", player.getDisplayName(), level));
                        return 1;
                    }))
            )
            .then(Commands.literal("upgrade")
                    .then(Commands.argument("count", IntegerArgumentType.integer()).executes((context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        JobAttachment hyPlayer = JobAttachment.get(player);
                        HYJob job = hyPlayer.getJob();
                        int countLevel = context.getArgument("count", Integer.class);
                        if (job.getCanUpgradeLevel(countLevel) == countLevel) {
                            int okLevel = 0;
                            int count = job.getCanUpgradeLevel(countLevel);
                            for (int i = 0; i < count; ++i) {
                                if (!job.upGrade(player)) {
                                    break;
                                } else {
                                    ++okLevel;
                                }
                            }
                            player.sendSystemMessage(Component.translatable("ui.job.upgrade.result", countLevel, okLevel));
                        } else throw ERROR_OVER_MAX_LEVEL.create();
                        return 1;
                    }))))
            .then(Commands.literal("set").then(Commands.argument("target", EntityArgument.player())
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.argument("level", IntegerArgumentType.integer()).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        JobAttachment hyPlayer = JobAttachment.get(player);
                        HYJob job = hyPlayer.getJob();
                        int level = context.getArgument("level", Integer.class);
                        if (level <= job.getType().getMaxLevel()) {
                            job.setLevel(level);
                        } else throw ERROR_OVER_MAX_LEVEL.create();
                        return 1;
                    }))));
}
