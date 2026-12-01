package net.team_occultus.hiddenyears.item;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.job.HYJobType;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import org.jetbrains.annotations.NotNull;

public class DecisionGemVItem extends Item {
    private final HYJobType jobType;

    public DecisionGemVItem(Properties properties, HYJobType jobType) {
        super(properties.stacksTo(1));
        this.jobType = jobType;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand result) {
        if (player instanceof ServerPlayer serverPlayer) {
            JobAttachment hyPlayer = JobAttachment.get(serverPlayer);
            hyPlayer.setJobType(serverPlayer, this.jobType, true);
        }
        return InteractionResultHolder.sidedSuccess(ItemStack.EMPTY, level.isClientSide);
    }
}
