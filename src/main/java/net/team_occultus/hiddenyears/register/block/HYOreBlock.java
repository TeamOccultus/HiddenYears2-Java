package net.team_occultus.hiddenyears.register.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYOreBlock {
    public static final DeferredRegister<Block> REGISTRY =DeferredRegister.create(ForgeRegistries.BLOCKS, HiddenYears.MODID);
    public static final DeferredRegister<Item> REGISTRY2 =DeferredRegister.create(ForgeRegistries.ITEMS, HiddenYears.MODID);
    private static RegistryObject<BlockItem> quickItem(RegistryObject<Block> block){
        return REGISTRY2.register(block.getId().getPath(),()->new BlockItem(block.get(),new Item.Properties()));
    }
    //default
    public static final RegistryObject<Block> AncientSuspiciousSand=REGISTRY.register("ancient_suspicious_sand",
            ()->new Block(BlockBehaviour.Properties.of()));
    public static final RegistryObject<BlockItem> AncientSuspiciousSandItem=quickItem(AncientSuspiciousSand);

    public static void register(IEventBus bus){
        REGISTRY.register(bus);
        REGISTRY2.register(bus);
    }
}