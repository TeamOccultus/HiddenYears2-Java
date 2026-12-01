package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.util.StringIdConcat;

import java.util.function.Supplier;

@SuppressWarnings("unused")
public final class HYCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HiddenYears.MOD_ID);
    private static final StringIdConcat quick = new StringIdConcat("tab");

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BLOCKS = REGISTER.register(quick.getId("block"), () -> CreativeModeTab.builder()
            .title(Component.translatable(quick.getId("block")))
            .icon(HYBlocks.MAGIC_SMITHING_TABLE::toStack)
            .displayItems((parameters, output) -> HYBlocks.REGISTRY.getEntries().stream().map(Supplier::get).forEach(output::accept))
            .build());
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ITEMS = REGISTER.register(quick.getId("item"), () -> CreativeModeTab.builder()
            .title(Component.translatable(quick.getId("item")))
            .icon(HYItems.COAL_DUST::toStack)
            .displayItems((parameters, output) -> HYItems.REGISTRY.getEntries().stream().map(Supplier::get).filter(x -> !(x instanceof BlockItem)).forEach(output::accept))
            .build());
}
