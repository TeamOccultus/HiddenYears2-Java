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
import net.team_occultus.hiddenyears.registry.HYItems;
import org.jetbrains.annotations.NotNull;

public class OblivionGemItem extends Item {
    public OblivionGemItem(Item.Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand result) {
        if (player instanceof ServerPlayer serverPlayer) {
            HYServerPlayer hyPlayer = (HYServerPlayer) serverPlayer;
            hyPlayer.setJobType(HYJobType.EMPTY_JOB, false);
            serverPlayer.addItem(new ItemStack(HYItems.TRAVEL_GEM_ITEM.get()));
        }
        return InteractionResultHolder.sidedSuccess(ItemStack.EMPTY, level.isClientSide);
    }
}
