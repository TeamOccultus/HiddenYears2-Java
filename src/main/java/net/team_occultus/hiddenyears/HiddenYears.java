package net.team_occultus.hiddenyears;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.team_occultus.hiddenyears.event.HYFirstPlayerLoginEvent;
import net.team_occultus.hiddenyears.register.HYBlockEntityType;
import net.team_occultus.hiddenyears.register.HYSoundEvents;
import net.team_occultus.hiddenyears.register.HYTabs;
import net.team_occultus.hiddenyears.register.block.HYBlock;
import net.team_occultus.hiddenyears.register.data_component_tag.HYComponentTagsItem;
import net.team_occultus.hiddenyears.register.entity.HYEntityTypes;
import net.team_occultus.hiddenyears.register.item.HYItems;
import net.team_occultus.hiddenyears.register.item.HYTreasureItems;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeSerializer;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;


@Mod(HiddenYears.MODID)
public class HiddenYears {

    public static final String MODID = "hiddenyears";

    public HiddenYears(ModContainer container) {
        IEventBus modEventBus=container.getEventBus();
        this.registerComponentTags(modEventBus);
        HYItems.register(modEventBus);
        HYRecipeSerializer.REGISTER.register(modEventBus);
        HYRecipeType.REGISTER.register(modEventBus);
        HYSoundEvents.REGISTER.register(modEventBus);
        HYBlockEntityType.REGISTER.register(modEventBus);
        HYBlock.register(modEventBus);
        HYTabs.REGISTER.register(modEventBus);
        HYEntityTypes.register(modEventBus);
        NeoForge.EVENT_BUS.addListener(HYTreasureItems::playerFirstLogin);
        NeoForge.EVENT_BUS.addListener(HiddenYears::playerLoadEvent);
        container.registerConfig(ModConfig.Type.CLIENT,HYConfig.SPEC);
    }
    public static void playerLoadEvent(PlayerEvent.PlayerLoggedInEvent event){
        Player player= event.getEntity();
        CompoundTag tag = player.getPersistentData();
        if(!tag.contains("not_first_login")){
            tag.putBoolean("not_first_login",true);
            NeoForge.EVENT_BUS.post(new HYFirstPlayerLoginEvent(event.getEntity()));
        }

    }
    private void registerComponentTags(IEventBus modEventBus){
        HYComponentTagsItem.REGISTER.register(modEventBus);

    }
}
