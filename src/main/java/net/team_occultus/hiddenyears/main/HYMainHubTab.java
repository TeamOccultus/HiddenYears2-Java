package net.team_occultus.hiddenyears.main;

import net.minecraft.resources.ResourceLocation;

public class HYMainHubTab {
    public final ResourceLocation press,empty;
    public final HYMainPage page;
    public HYMainHubTab(ResourceLocation press,ResourceLocation empty,HYMainPage page){
        this.press=press;
        this.empty=empty;
        this.page=page;
    }
}
