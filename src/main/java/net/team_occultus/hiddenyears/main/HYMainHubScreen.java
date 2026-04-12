package net.team_occultus.hiddenyears.main;

import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class HYMainHubScreen extends Screen {
    public static final HYMainHubScreen instance = new HYMainHubScreen();
    private static int nowChoose =0;
    private final HYMainHubTab[] tabs;
    private HYMainHubScreen() {
        super(Component.empty());
        this.tabs = new HYMainHubTab[5];
    }
    public void cleanWidgets2(){
        this.clearWidgets();
    }
    private static final int imageWidth = 231;
    private static final int imageHeight = 243;
    @Override
    public void init(){

        int leftPos = (this.width-imageWidth)/2;
        int topPos =(this.height-imageHeight)/2;
        HYTabManager tabManager=new HYTabManager(leftPos,topPos+28,28,nowChoose);
        int i=0;
        for(HYMainHubTab tab:this.tabs){
            HYTabButton button =tabManager.createTab(tab.press,tab.empty,i++,button1 -> {
                HYMainHubScreen.nowChoose=((HYTabButton)button1).index;
                HYMainHubScreen screen=HYMainHubScreen.instance;
                screen.cleanWidgets2();
                screen.clearFocus();
                screen.init();
            });
            this.addRenderableWidget(button);
        }
        HYMainPage page =tabs[nowChoose].page;
        page.initWidgets(widget->{this.addRenderableWidget(widget); return 0;});
    }
}
