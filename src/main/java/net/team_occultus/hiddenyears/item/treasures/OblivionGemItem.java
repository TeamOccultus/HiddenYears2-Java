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
import net.team_occultus.hiddenyears.register.item.HYTreasureItems;

public class OblivionGemItem extends Item{
    public OblivionGemItem(Item.Properties properties) {
        super(properties.stacksTo(1));
    }
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand result){
        if(player instanceof ServerPlayer serverPlayer){
            HYServerPlayer hyPlayer = (HYServerPlayer) serverPlayer;
            hyPlayer.setJobType(HYJobType.EMPTY_JOB,false);
            serverPlayer.addItem(new ItemStack(HYTreasureItems.TravelGemItem.get()));
        }
        return InteractionResultHolder.sidedSuccess(ItemStack.EMPTY,level.isClientSide);
    }
}
