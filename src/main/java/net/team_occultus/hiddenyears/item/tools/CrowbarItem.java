package net.team_occultus.hiddenyears.item.tools;

import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Tier;
import net.minecraftforge.common.Tags;

public class CrowbarItem extends DiggerItem {
    public CrowbarItem(Tier tier, int p_42962_, float p_42963_, Properties properties) {
        super((float)p_42962_, p_42963_, tier, Tags.Blocks.STORAGE_BLOCKS, properties);
    }

}
