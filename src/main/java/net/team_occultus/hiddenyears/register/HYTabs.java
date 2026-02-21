package net.team_occultus.hiddenyears.register;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.util.StringIdConcat;

public class HYTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER =DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HiddenYears.MODID);

    private static final StringIdConcat quick  =new StringIdConcat("tab");

    public static final RegistryObject<CreativeModeTab> BlockTab = REGISTER.register(quick.getId("block"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("block")))
                    .displayItems((i1,i2)->{

                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> EquipmentTab = REGISTER.register(quick.getId("equipment"), ()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("equipment")))
                    .build());

    public static final RegistryObject<CreativeModeTab> FoodTab = REGISTER.register(quick.getId("food"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("food")))
                    .build());

    public static final RegistryObject<CreativeModeTab> ItemTab = REGISTER.register(quick.getId("item"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("item")))
                    .build());
}
