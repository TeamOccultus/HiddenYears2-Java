package net.team_occultus.hiddenyears.item.treasures;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.mixin_use.HYServerPlayer;
import net.team_occultus.hiddenyears.register.HYSoundEvents;
import org.jetbrains.annotations.NotNull;

public class CoinItem extends Item {
    public final int coinCount;
    public CoinItem(int coinCount) {
        super(new Properties());
        this.coinCount=coinCount;
    }
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
            if(player instanceof ServerPlayer serverPlayer) {
                HYServerPlayer hyPlayer = (HYServerPlayer) serverPlayer;
                hyPlayer.addCoin(this.coinCount);
                serverPlayer.sendSystemMessage(Component.translatable("message.hiddenyears.coin_tip", this.coinCount, hyPlayer.getCoin()));
            }
                itemstack.shrink(1);
                player.playSound(HYSoundEvents.UseCoin.get(),1f,1f);
                return InteractionResultHolder.sidedSuccess(itemstack,level.isClientSide);

    }
}
