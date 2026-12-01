package net.team_occultus.hiddenyears.registry;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.team_occultus.hiddenyears.main.HYMainHubScreen;
import net.team_occultus.hiddenyears.network.packet.SkillUseClientboundPacket;
import org.lwjgl.glfw.GLFW;


@EventBusSubscriber(Dist.CLIENT)
public final class HYKeyMappings {
    private static final String CATEGORIES = "key.hiddenyears.categories.hy_key";
    public static final KeyMapping MAIN_MENU_KEY = new KeyMapping("key.hiddenyears.main_menu", GLFW.GLFW_KEY_BACKSPACE, CATEGORIES);
    public static final KeyMapping SKILL_1 = new KeyMapping("key.hiddenyears.skill1", GLFW.GLFW_KEY_LEFT_BRACKET, CATEGORIES);
    public static final KeyMapping SKILL_2 = new KeyMapping("key.hiddenyears.skill2", GLFW.GLFW_KEY_RIGHT_BRACKET, CATEGORIES);

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(MAIN_MENU_KEY);
        event.register(SKILL_1);
        event.register(SKILL_2);
    }

    @SubscribeEvent
    public static void skillPress(InputEvent.Key event) {
        if (event.getKey() == SKILL_1.getKey().getValue()) {
            if (Minecraft.getInstance().screen == null) {
                PacketDistributor.sendToServer(new SkillUseClientboundPacket(0));
            }
        } else if (event.getKey() == SKILL_2.getKey().getValue()) {
            if (Minecraft.getInstance().screen == null) {
                PacketDistributor.sendToServer(new SkillUseClientboundPacket(1));
            }
        } else if (event.getKey() == MAIN_MENU_KEY.getKey().getValue()) {
            if (Minecraft.getInstance().screen == null) {
                Minecraft.getInstance().setScreen(HYMainHubScreen.instance);
            }
        }
    }
}
