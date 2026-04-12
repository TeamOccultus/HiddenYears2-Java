package net.team_occultus.hiddenyears.register.data_component_tag;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.data_component.item.ComplexPotionData;

public class HYComponentTagsItem {
    public static final DeferredRegister<DataComponentType<?>> REGISTER = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, HiddenYears.MODID);

    public static final DeferredHolder<DataComponentType<?>,DataComponentType<ComplexPotionData>> COMPLEX_POTION_DATA = REGISTER.register("complex_potion",()->
            DataComponentType.<ComplexPotionData>builder()
                    .persistent(ComplexPotionData.CODEC)
                    .networkSynchronized(ComplexPotionData.STREAM_CODEC)
                    .build());
}
