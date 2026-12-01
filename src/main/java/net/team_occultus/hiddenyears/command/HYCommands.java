package net.team_occultus.hiddenyears.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.job_system.HYJob;
import net.team_occultus.hiddenyears.job_system.HYJobType;
import net.team_occultus.hiddenyears.mixin_use.HYServerPlayer;

@EventBusSubscriber(modid = HiddenYears.MOD_ID)
public class HYCommands {


    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal(HiddenYears.MOD_ID)
                .then(JOB_COMMAND)
                .then(COIN_COMMAND)
                .then(JOB_LEVEL_COMMAND)
        );
    }

    public static final LiteralArgumentBuilder<CommandSourceStack> COIN_COMMAND = Commands.literal("coin")
            .then(Commands.literal("get")
                    .executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        if (player != null) {
                            ((HYServerPlayer) player).sendCoinCountMessage();
                        }
                        return 1;
                    })
                    .then(Commands.argument("target", EntityArgument.player()).requires(source -> source.hasPermission(2)).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        int count = ((HYServerPlayer) player).getCoin();
                        player.sendSystemMessage(Component.translatable("message.hiddenyears.coin_get", player.getDisplayName(), count));
                        return 1;
                    }))
            )
            .then(Commands.literal("set").requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(context -> {
                                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                                        HYServerPlayer hyPlayer = (HYServerPlayer) player;
                                        hyPlayer.setCoin(context.getArgument("count", Integer.class));
                                        return 1;
                                    }))))
            .then(Commands.literal("reduce").requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(context -> {
                                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                                        HYServerPlayer hyPlayer = (HYServerPlayer) player;
                                        hyPlayer.reduceCoin(context.getArgument("count", Integer.class));
                                        return 1;
                                    }))))
            .then(Commands.literal("add").requires(source -> source.hasPermission(2))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("count", IntegerArgumentType.integer())
                                    .executes(context -> {
                                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                                        HYServerPlayer hyPlayer = (HYServerPlayer) player;
                                        hyPlayer.addCoin(context.getArgument("count", Integer.class));
                                        return 1;
                                    }))));
    public static final DynamicCommandExceptionType ERROR_OVER_MAX_LEVEL = new DynamicCommandExceptionType((object) ->
            Component.translatable("message.hiddenyears.error_over_max_level"));
    public static final LiteralArgumentBuilder<CommandSourceStack> JOB_LEVEL_COMMAND = Commands.literal("job_level")
            .then(Commands.literal("get")
                    .executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        if (player != null) {
                            int level = ((HYServerPlayer) player).getJob().getLevel();
                            player.sendSystemMessage(Component.translatable("message.hiddenyears.job_level_get", player.getDisplayName(), level));
                        }
                        return 1;
                    })
                    .then(Commands.argument("target", EntityArgument.player()).requires(source -> source.hasPermission(2)).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        int level = ((HYServerPlayer) player).getJob().getLevel();
                        player.sendSystemMessage(Component.translatable("message.hiddenyears.job_level_get", player.getDisplayName(), level));
                        return 1;
                    }))
            )
            .then(Commands.literal("upgrade")
                    .then(Commands.argument("count", IntegerArgumentType.integer()).executes((context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        HYServerPlayer hyPlayer = (HYServerPlayer) player;
                        HYJob job = hyPlayer.getJob();
                        int countLevel = context.getArgument("count", Integer.class);
                        if (job.getCanUpgradeLevel(countLevel) == countLevel) {
                            int okLevel = 0;
                            int count = job.getCanUpgradeLevel(countLevel);
                            for (int i = 0; i < count; ++i) {
                                if (!job.upGrade()) {
                                    break;
                                } else {
                                    ++okLevel;
                                }
                            }
                            player.sendSystemMessage(Component.translatable("ui.job.upgrade.result", countLevel, okLevel));
                        } else throw ERROR_OVER_MAX_LEVEL.create(null);
                        return 1;
                    }))))
            .then(Commands.literal("set").then(Commands.argument("target", EntityArgument.player())
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.argument("level", IntegerArgumentType.integer()).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        HYServerPlayer hyPlayer = (HYServerPlayer) player;
                        HYJob job = hyPlayer.getJob();
                        int level = context.getArgument("level", Integer.class);
                        if (level <= job.getType().getMaxLevel()) {
                            job.setLevel(level);
                        } else throw ERROR_OVER_MAX_LEVEL.create(null);
                        return 1;
                    }))));
    public static final DynamicCommandExceptionType ERROR_CANNOT_CHANGE_JOB = new DynamicCommandExceptionType(object ->
            Component.translatable("message.hiddenyears.cannot_change_the_job"));
    public static final LiteralArgumentBuilder<CommandSourceStack> JOB_COMMAND = Commands.literal("job")
            .then(Commands.literal("get")
                    .executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        if (player != null) {
                            String name = ((HYServerPlayer) player).getJob().getType().getStringName();
                            player.sendSystemMessage(Component.translatable("message.hiddenyears.job_get1", name));
                        }
                        return 1;
                    })
                    .then(Commands.argument("target", EntityArgument.player()).requires(source -> source.hasPermission(2)).executes(context -> {
                        ServerPlayer player = EntityArgument.getPlayer(context, "target");
                        String name = ((HYServerPlayer) player).getJob().getType().getStringName();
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
                        HYServerPlayer hyPlayer = (HYServerPlayer) player;
                        hyPlayer.setJobType(HYJobType.getOType(ResourceLocation.parse(context.getArgument("job", String.class))), true);
                        return 1;
                    }))))
            .then(Commands.literal("change_job").then(Commands.argument("job", StringArgumentType.greedyString())
                    .suggests(((context, builder) ->
                    {
                        ServerPlayer player = context.getSource().getPlayer();
                        HYServerPlayer hyPlayer = (HYServerPlayer) player;
                        HYJobType type = hyPlayer.getJob().getType();
                        for (HYJobType type1 : type.willChangeTypes()) {
                            builder.suggest(type1.getId().toString());
                        }
                        return builder.buildFuture();
                    })).executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        HYServerPlayer hyPlayer = (HYServerPlayer) player;
                        HYJobType chooseType = HYJobType.getOType(ResourceLocation.parse(context.getArgument("job", String.class)));
                        if (hyPlayer.getJob().getType().hasWillChangeType(chooseType) && hyPlayer.getJob().getLevel() == hyPlayer.getJob().getType().getMaxLevel()) {
                            hyPlayer.setJobType(chooseType, false);
                            player.sendSystemMessage(Component.translatable("message.hiddenyears.change_job_tip", chooseType.getStringName()));
                        } else throw ERROR_CANNOT_CHANGE_JOB.create(null);
                        return 1;
                    })));
}
