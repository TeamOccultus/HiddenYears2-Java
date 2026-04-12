package net.team_occultus.hiddenyears.data;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYTags {
    public static final TagKey<Item> CrowBarItem = TagKey.create(Registries.ITEM,ResourceLocation.fromNamespaceAndPath(HiddenYears.MODID,"crowbars"));
}