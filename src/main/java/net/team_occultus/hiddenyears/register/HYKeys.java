package net.team_occultus.hiddenyears.register;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.main.HYMainHubScreen;
import net.team_occultus.hiddenyears.network.packet.SkillUseClientboundPacket;
import org.lwjgl.glfw.GLFW;



@EventBusSubscriber(modid = HiddenYears.MODID,value= Dist.CLIENT)
public class HYKeys {
    private static final  String CATEGORIES="key.hiddenyears.categories.hy_key";
    public static final KeyMapping mainMenuKey = new KeyMapping("key.hiddenyears.main_menu", GLFW.GLFW_KEY_BACKSPACE,CATEGORIES);
    public static final KeyMapping skill1 = new KeyMapping("key.hiddenyears.skill1",GLFW.GLFW_KEY_LEFT_BRACKET,CATEGORIES);
    public static final KeyMapping skill2 = new KeyMapping("key.hiddenyears.skill2",GLFW.GLFW_KEY_RIGHT_BRACKET,CATEGORIES);
    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event){
        event.register(mainMenuKey);
        event.register(skill1);
        event.register(skill2);
    }
    @SubscribeEvent
    public static void skillPress(InputEvent.Key event){
        if(event.getKey()==skill1.getKey().getValue()){
            if(Minecraft.getInstance().screen==null){
                PacketDistributor.sendToServer(new SkillUseClientboundPacket(0));
            }
        }else if(event.getKey()==skill2.getKey().getValue()){
            if(Minecraft.getInstance().screen==null){
                PacketDistributor.sendToServer(new SkillUseClientboundPacket(1));
            }
        } else if (event.getKey()==mainMenuKey.getKey().getValue()) {
            if(Minecraft.getInstance().screen==null){
                Minecraft.getInstance().setScreen(HYMainHubScreen.instance);
            }
        }

    }
}
