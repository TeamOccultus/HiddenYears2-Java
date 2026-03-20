package net.team_occultus.hiddenyears.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.team_occultus.hiddenyears.register.HYBlockEntity;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

public class MagicSmithingTableBlockEntity extends BlockEntity implements GeoBlockEntity{
    public MagicSmithingTableBlockEntity(BlockPos p_155229_, BlockState p_155230_) {
        super(HYBlockEntity.MagicSmithingTableType.get(), p_155229_, p_155230_);
    }
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {

    }
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }}