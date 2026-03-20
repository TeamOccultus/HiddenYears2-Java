package net.team_occultus.hiddenyears.register;

import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.team_occultus.hiddenyears.HiddenYears;
import org.lwjgl.glfw.GLFW;
@EventBusSubscriber(modid = HiddenYears.MODID,value= Dist.CLIENT)
public class HYKeys {
    public static final KeyMapping mainMenuKey = new KeyMapping("key.hiddenyears.main_menu", GLFW.GLFW_KEY_V,"key.hiddenyears.categories.hy_key");
    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event){
        event.register(mainMenuKey);
    }

}
