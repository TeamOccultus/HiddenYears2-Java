package net.team_occultus.hiddenyears.register;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.register.block.HYBlock;
import net.team_occultus.hiddenyears.register.block.HYOreBlock;
import net.team_occultus.hiddenyears.register.item.HYMaterialItems;
import net.team_occultus.hiddenyears.register.item.HYTooItems;
import net.team_occultus.hiddenyears.util.StringIdConcat;

public class HYTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER =DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HiddenYears.MODID);

    private static final StringIdConcat quick  =new StringIdConcat("tab");

    public static final RegistryObject<CreativeModeTab> BlockTab = REGISTER.register(quick.getId("block"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("block")))
                    .displayItems((i1,output)->{
                        for(RegistryObject<Item> item: HYBlock.REGISTER2.getEntries()){
                            output.accept(item.get());
                        }
                        for (RegistryObject<Item> item : HYOreBlock.REGISTER2.getEntries()) {
                            output.accept(item.get());
                        }
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> EquipmentTab = REGISTER.register(quick.getId("equipment"), ()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("equipment")))
                    .displayItems((i,output)->{
                        for(RegistryObject<Item> equipment: HYTooItems.REGISTER.getEntries()){
                            output.accept(equipment.get());
                        }
                    })
                    .icon(()->new ItemStack(HYTooItems.OriginiteSword.get()))
                    .build());

    public static final RegistryObject<CreativeModeTab> FoodTab = REGISTER.register(quick.getId("food"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("food")))
                    .displayItems((i,output)->{

                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> ItemTab = REGISTER.register(quick.getId("item"),()->
            CreativeModeTab.builder()
                    .title(Component.translatable(quick.getId("item")))
                    .icon(()->HYMaterialItems.CoalDust.get().getDefaultInstance())
                    .displayItems((i,output)->{
                       for(RegistryObject<Item> item:HYMaterialItems.REGISTER.getEntries()){
                           output.accept(item.get());
                       }
                    })
                    .build());
}
