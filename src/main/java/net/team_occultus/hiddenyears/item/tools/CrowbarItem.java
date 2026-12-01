package net.team_occultus.hiddenyears.item.tools;

import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Tier;
import net.neoforged.neoforge.common.Tags;

public class CrowbarItem extends DiggerItem {
    public CrowbarItem(Tier tier, Properties properties) {
        super(tier, Tags.Blocks.STORAGE_BLOCKS, properties);
    }

}
