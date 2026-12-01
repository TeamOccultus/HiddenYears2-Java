package net.team_occultus.hiddenyears.item;

import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;

/**
 * Marker for Bedrock's {@code hiddenyears:tool_type = "hammer"} tools: mining a block always applies
 * Weakness + Slowness to the miner, and hammer-recipe blocks additionally drop bonus material.
 */
public class HammerItem extends PickaxeItem {
    public HammerItem(Tier tier, Properties properties) {
        super(tier, properties);
    }
}
