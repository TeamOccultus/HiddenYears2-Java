package net.team_occultus.hiddenyears.block;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.team_occultus.hiddenyears.blockentity.DesertCasketB2BlockEntity;

import javax.annotation.Nullable;

public class DesertCasketB2Block extends  BaseEntityBlock {
        @Override
            protected MapCodec<? extends BaseEntityBlock> codec() {
            return  simpleCodec(DesertCasketB2Block::new);
        }
    
        public DesertCasketB2Block(Properties p_49224_) {
            super(p_49224_);
        }
        @Override
        public RenderShape getRenderShape(BlockState p_49232_) {
            return RenderShape.ENTITYBLOCK_ANIMATED;
        }
        @Override
        public @Nullable BlockEntity newBlockEntity(BlockPos p_153215_, BlockState p_153216_) {
            return new DesertCasketB2BlockEntity(p_153215_,p_153216_);
        }    }