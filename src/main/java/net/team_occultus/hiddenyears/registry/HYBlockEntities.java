package net.team_occultus.hiddenyears.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.item.block.entity.CrusherBlockEntity;
import net.team_occultus.hiddenyears.item.block.entity.MagicBrewingStandBlockEntity;

import java.util.Arrays;
import java.util.function.Supplier;

public final class HYBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, HiddenYears.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrusherBlockEntity>> CRUSHER = register("crusher", CrusherBlockEntity::new, HYBlocks.CRUSHER);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MagicBrewingStandBlockEntity>> MAGIC_BREWING_STAND = register("magic_brewing_stand", MagicBrewingStandBlockEntity::new, HYBlocks.MAGIC_BREWING_STAND);

    @SuppressWarnings("DataFlowIssue")
    @SafeVarargs
    private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String id, BlockEntityType.BlockEntitySupplier<T> factory, Supplier<Block>... validBlocks) {
        return REGISTRY.register(id, () -> BlockEntityType.Builder.of(factory, Arrays.stream(validBlocks).map(Supplier::get).toArray(Block[]::new)).build(null));
    }
}
