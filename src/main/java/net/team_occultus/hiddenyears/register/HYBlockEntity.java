package net.team_occultus.hiddenyears.register;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.blockentity.CrusherBlockEntity;
import net.team_occultus.hiddenyears.blockentity.*;

public class HYBlockEntity {
    public static final DeferredRegister<BlockEntityType<?>> REGISTER= DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, HiddenYears.MODID);

    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<CrusherBlockEntity>> CrusherBlockEntity = REGISTER.register("crusher",()->
           BlockEntityType.Builder.of(CrusherBlockEntity::new).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<BowyersBenchBlockEntity>>BowyersBenchType = REGISTER.register("bowyers_bench",()->
            BlockEntityType.Builder.of(BowyersBenchBlockEntity::new).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<CabinetBlockEntity>>CabinetType = REGISTER.register("cabinet",()->
            BlockEntityType.Builder.of(CabinetBlockEntity::new).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<DesertCasketABlockEntity>>DesertCasketAType = REGISTER.register("desert_casket_a",()->
            BlockEntityType.Builder.of(DesertCasketABlockEntity::new).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<DesertCasketBBlockEntity>>DesertCasketBType = REGISTER.register("desert_casket_b",()->
            BlockEntityType.Builder.of(DesertCasketBBlockEntity::new).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<DesertCasketB2BlockEntity>>DesertCasketB2Type = REGISTER.register("desert_casket_b2",()->
            BlockEntityType.Builder.of(DesertCasketB2BlockEntity::new).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<DesertCasketCBlockEntity>>DesertCasketCType = REGISTER.register("desert_casket_c",()->
            BlockEntityType.Builder.of(DesertCasketCBlockEntity::new).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<MagicSmithingTableBlockEntity>>MagicSmithingTableType = REGISTER.register("magic_smithing_table",()->
            BlockEntityType.Builder.of(MagicSmithingTableBlockEntity::new).build(null));
    public static final DeferredHolder<BlockEntityType<?>,BlockEntityType<WaystoneBlockEntity>>WaystoneType = REGISTER.register("waystone",()->
            BlockEntityType.Builder.of(WaystoneBlockEntity::new).build(null));



}
