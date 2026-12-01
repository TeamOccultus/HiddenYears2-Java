package net.team_occultus.hiddenyears;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.team_occultus.hiddenyears.registry.*;

@Mod(HiddenYears.MOD_ID)
@EventBusSubscriber
public class HiddenYears {
    public static final String MOD_ID = "hiddenyears";

    public HiddenYears(ModContainer container, IEventBus bus) {
        HYArmorMaterials.REGISTRY.register(bus);
        HYAttachments.REGISTRY.register(bus);
        HYBlockEntities.REGISTRY.register(bus);
        HYBlocks.REGISTRY.register(bus);
        HYCreativeModeTabs.REGISTER.register(bus);
        HYDataComponents.REGISTRY.register(bus);
        HYEntities.REGISTRY.register(bus);
        HYItems.REGISTRY.register(bus);
        HYMobEffects.REGISTRY.register(bus);
        HYRecipeSerializers.REGISTRY.register(bus);
        HYRecipeTypes.REGISTRY.register(bus);
        HYSoundEvents.REGISTRY.register(bus);

        container.registerConfig(ModConfig.Type.CLIENT, HYConfig.SPEC);
    }

    @SubscribeEvent
    public static void playerLoadEvent(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        CompoundTag tag = player.getPersistentData();
        if (!tag.contains("not_first_login")) {
            tag.putBoolean("not_first_login", true);
            player.addItem(HYItems.TRAVEL_GEM_ITEM.toStack());
        }
    }
}
