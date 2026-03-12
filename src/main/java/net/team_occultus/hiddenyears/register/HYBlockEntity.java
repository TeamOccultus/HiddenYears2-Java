package net.team_occultus.hiddenyears.register;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.CrusherBlockEntity;

public class HYBlockEntity {
    public static final DeferredRegister<BlockEntityType<?>> REGISTER= DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, HiddenYears.MODID);

    public static final RegistryObject<BlockEntityType<CrusherBlockEntity>> CrusherBlockEntity = REGISTER.register("crusher",()->
           BlockEntityType.Builder.of(CrusherBlockEntity::new).build(null));
}
