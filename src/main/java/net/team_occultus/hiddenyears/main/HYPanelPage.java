package net.team_occultus.hiddenyears.main;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;

public class HYPanelPage {
    private final HYMainScreen screen;
    public int x, y, width, height;
    private final int p1,p2;
    public HYPanelPage(HYMainScreen screen, int x, int y, int width, int height,int p1,int p2) {
        this.screen =screen;
        this.p1 =p1;
        this.p2 =p2;
        this.pages =new ArrayList<>();
        this.x=x;
        this.y=y;
        this.width=width;
        this.height=height;
    }
    public record Page(ArrayList<Widget> widgets,HYMainScreen screen,int x,int y,int p1,int p2){
        public void addWidget(AbstractWidget widget,int x,int y){
            this.widgets.add(new Widget(widget,x,y));
            widget.setX(this.x+20+x*p1);
            widget.setY(this.y-20+y*p2);
            screen.addRenderableWidget(widget);
        }
    }
    private record Widget(AbstractWidget widget,int x,int y){ }
    private final ArrayList<Page> pages;
    public void addPage(Page page,int index){
        this.pages.add(index,page);
        for(Page page1:this.pages){
            for(Widget widget:page1.widgets){
                screen.addRenderableWidget(widget.widget);
                if(this.pageIndex!=index)widget.widget.active=false;
            }
        }
    }
    public int pageIndex=0;
    public void setPage(int index){
        for(Widget widget:this.pages.get(pageIndex).widgets){
            widget.widget.active=false;
        }
        this.pageIndex =index;
        for(Widget widget:this.pages.get(index).widgets){
            widget.widget.active=true;
        }
    }

}
