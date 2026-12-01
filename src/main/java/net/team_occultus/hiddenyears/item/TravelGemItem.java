package net.team_occultus.hiddenyears.item;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.attachment.JobAttachment;
import net.team_occultus.hiddenyears.job.HYJobType;
import org.jetbrains.annotations.NotNull;

public class TravelGemItem extends Item {
    public TravelGemItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            JobAttachment.get(serverPlayer).setJobType(serverPlayer, HYJobType.TRAVELER_JOB, true);
            return InteractionResultHolder.success(ItemStack.EMPTY);
        }
        return InteractionResultHolder.consume(ItemStack.EMPTY);
    }
}
