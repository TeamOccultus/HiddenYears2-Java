package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.data.ComplexPotionData;

public final class HYDataComponents {
    public static final DeferredRegister<DataComponentType<?>> REGISTRY = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, HiddenYears.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<ComplexPotionData>> COMPLEX_POTION_DATA = REGISTRY.register("complex_potion", () -> DataComponentType.<ComplexPotionData>builder().persistent(ComplexPotionData.CODEC).networkSynchronized(ComplexPotionData.STREAM_CODEC).build());
}
