package net.team_occultus.hiddenyears;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.team_occultus.hiddenyears.network.HYNetwork;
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

    public HiddenYears() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        HYItems.register(modEventBus);
        HYSoundEvents.REGISTER.register(modEventBus);
        HYBlock.register(modEventBus);
        HYBlockEntity.REGISTER.register(modEventBus);
        HYTabs.REGISTER.register(modEventBus);
        HYRecipeSerializer.REGISTER.register(modEventBus);
        HYRecipeType.REGISTER.register(modEventBus);
        HYEntityTypes.register(modEventBus);
        modEventBus.addListener(this::registerCommon);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, HYConfig.SPEC);
    }
    @SubscribeEvent
    public void registerCommon(FMLCommonSetupEvent event){
        event.enqueueWork(()->{
            HYNetwork.channel= NetworkRegistry.newSimpleChannel(new ResourceLocation(MODID,"channel"),()->"3.0.0","3.0.0"::equals,"3.0.0"::equals);
        });

    }
}
