package net.team_occultus.hiddenyears;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.team_occultus.hiddenyears.register.HYTabs;
import net.team_occultus.hiddenyears.register.block.HYOreBlock;

@Mod(HiddenYears.MODID)
public class HiddenYears {

    public static final String MODID = "hiddenyears";

    public HiddenYears() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        HYOreBlock.register(modEventBus);

        HYTabs.REGISTER.register(modEventBus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

}
