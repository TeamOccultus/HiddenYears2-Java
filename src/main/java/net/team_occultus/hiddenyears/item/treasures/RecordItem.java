package net.team_occultus.hiddenyears.item.treasures;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Music disc item. The item name is always "Music Disc"; the track title and
 * artist come from the gray description line stored under
 * {@code item.hiddenyears.<id>.desc}, mirroring the Bedrock display name
 * (record name followed by a gray desc line).
 */
public class RecordItem extends Item {
    public RecordItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltip, @NotNull TooltipFlag flag) {
        tooltip.add(Component.translatable(this.getDescriptionId() + ".desc").withStyle(ChatFormatting.GRAY));
    }
}
