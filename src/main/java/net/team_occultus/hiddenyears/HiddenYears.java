package net.team_occultus.hiddenyears;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.team_occultus.hiddenyears.bedrock_serializer.BedrockSerializer;
import net.team_occultus.hiddenyears.register.HYBlockEntity;
import net.team_occultus.hiddenyears.register.HYSoundEvents;
import net.team_occultus.hiddenyears.register.HYTabs;
import net.team_occultus.hiddenyears.register.block.HYBlock;
import net.team_occultus.hiddenyears.register.entity.HYEntityTypes;
import net.team_occultus.hiddenyears.register.item.HYItems;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeSerializer;
import net.team_occultus.hiddenyears.register.recipe.HYRecipeType;


@Mod(HiddenYears.MODID)
public class HiddenYears {

    public static final String MODID = "hiddenyears";

    public HiddenYears(IEventBus modEventBus) {
        BedrockSerializer.initBedrock();
        HYItems.register(modEventBus);
        HYSoundEvents.REGISTER.register(modEventBus);
        HYBlock.register(modEventBus);
        HYBlockEntity.REGISTER.register(modEventBus);
        HYTabs.REGISTER.register(modEventBus);
        HYRecipeSerializer.REGISTER.register(modEventBus);
        HYRecipeType.REGISTER.register(modEventBus);
        HYEntityTypes.register(modEventBus);
        modEventBus.addListener(this::registerCommon);
    }

    @SubscribeEvent
    public void registerCommon(FMLCommonSetupEvent event){
        event.enqueueWork(()->{
        });
    }
}
