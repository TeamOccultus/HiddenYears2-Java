package net.team_occultus.hiddenyears.item.treasures;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.job_system.HYJobType;
import net.team_occultus.hiddenyears.mixin_use.job.HYJobOcc;

public class TravelGemItem extends Item {
    public TravelGemItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player1, InteractionHand hand) {
        if (!level.isClientSide) {

            HYJobOcc player = (HYJobOcc) player1;
            player.setJobType(HYJobType.TRAVELER_JOB, true);

            return InteractionResultHolder.success(ItemStack.EMPTY);
        }
        return InteractionResultHolder.consume(ItemStack.EMPTY);
    }
}