package net.team_occultus.hiddenyears.register;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.CrusherBlockEntity;
import net.team_occultus.hiddenyears.blockentity.*;
import net.team_occultus.hiddenyears.register.block.HYBlock;

public class HYBlockEntityType {
    public static final DeferredRegister<BlockEntityType<?>> REGISTER= DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, HiddenYears.MODID);

    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<CrusherBlockEntity>> Crusher = REGISTER.register("crusher",()->
           BlockEntityType.Builder.of(CrusherBlockEntity::new, HYBlock.Crusher.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<MagicBrewingStandBlockEntity>> MagicBrewingStand = REGISTER.register("magic_brewing_stand",()->
            BlockEntityType.Builder.of(MagicBrewingStandBlockEntity::new, HYBlock.MagicBrewingStand.get()).build(null));



}
