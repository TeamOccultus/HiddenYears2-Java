package net.team_occultus.hiddenyears.main;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.register.HYKeys;
import org.jetbrains.annotations.NotNull;


@Mod.EventBusSubscriber(modid = HiddenYears.MODID,value= Dist.CLIENT,bus= Mod.EventBusSubscriber.Bus.FORGE)
public final class HYMainScreen extends Screen {
    private static final ResourceLocation BACKGROUND =new ResourceLocation(HiddenYears.MODID,"assets/hiddenyears/textures/screen/main_menu.png");
    private final HYPanelPage panel;
    public HYMainScreen() {
        super(Component.translatable("screen.hiddenyears.main_menu"));
        this.panel=new HYPanelPage(this,0,0,menuW,menuH,150,20);
    }
    private static final int menuW=0,menuH=0;
    public void init(){
        int x=this.width-menuW/2, y=this.height-menuH/2;
        panel.x=x;
        panel.y=y;
    }
    @Override
    public void render(@NotNull GuiGraphics graphics, int x, int y, float a){
        this.renderBackground(graphics);
        super.render(graphics, x, y, a);
        graphics.blit(BACKGROUND,x,y,256,256,0,0,256,256);
    }
    @Override
    public <T extends GuiEventListener & Renderable & NarratableEntry> T addRenderableWidget(T widget) {
        return super.addRenderableWidget(widget);
    }
    @SubscribeEvent
    public static void keyPressEvent(final InputEvent.Key event){
        if(event.getKey()== HYKeys.mainMenuKey.getKey().getValue()){
            Minecraft minecraft =Minecraft.getInstance();
            if(minecraft.screen!=null)minecraft.setScreen(new HYMainScreen());
        }
    }

}
