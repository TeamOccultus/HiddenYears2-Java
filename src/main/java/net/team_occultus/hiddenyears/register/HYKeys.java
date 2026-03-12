package net.team_occultus.hiddenyears.register;

import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.team_occultus.hiddenyears.HiddenYears;
import org.lwjgl.glfw.GLFW;
@Mod.EventBusSubscriber(modid = HiddenYears.MODID,bus = Mod.EventBusSubscriber.Bus.MOD,value= Dist.CLIENT)
public class HYKeys {
    public static final KeyMapping mainMenuKey = new KeyMapping("key.hiddenyears.main_menu", GLFW.GLFW_KEY_V,"key.hiddenyears.categories.hy_key");
    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event){
        event.register(mainMenuKey);
    }

}
