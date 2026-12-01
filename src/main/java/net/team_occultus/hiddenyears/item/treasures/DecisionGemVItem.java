package net.team_occultus.hiddenyears.item.treasures;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.job_system.HYJobType;
import net.team_occultus.hiddenyears.mixin_use.HYServerPlayer;

public class DecisionGemVItem extends Item {
    private final HYJobType jobType;

    public DecisionGemVItem(Properties properties, HYJobType jobType) {
        super(properties.stacksTo(1));
        this.jobType = jobType;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand result) {
        if (player instanceof ServerPlayer serverPlayer) {
            HYServerPlayer hyPlayer = (HYServerPlayer) serverPlayer;
            hyPlayer.setJobType(this.jobType, true);
        }
        return InteractionResultHolder.sidedSuccess(ItemStack.EMPTY, level.isClientSide);
    }
}
