package net.team_occultus.hiddenyears;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = HiddenYears.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class HYConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    static final ForgeConfigSpec SPEC = BUILDER.build();
}
