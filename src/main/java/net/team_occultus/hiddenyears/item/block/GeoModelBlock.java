package net.team_occultus.hiddenyears.item.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.team_occultus.hiddenyears.HiddenYears;
import org.jetbrains.annotations.NotNull;

/**
 * Static block rendered by GeckoLib from the Bedrock {@code .geo.json} model carrying the same registry id.
 * <p>
 * Expected assets:
 * <ul>
 *   <li>{@code geo/block/<id>.geo.json}</li>
 *   <li>{@code textures/block/<id>.png}</li>
 *   <li>{@code animations/block/static.animation.json}</li>
 * </ul>
 */
public class GeoModelBlock extends BaseEntityBlock {
    public static final ResourceLocation STATIC_ANIMATION =
            ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "block/static");
    public static final MapCodec<GeoModelBlock> CODEC = simpleCodec(GeoModelBlock::new);

    public GeoModelBlock(Properties properties) {
        super(properties);
    }

    public static ResourceLocation modelPath(ResourceLocation blockId) {
        return blockId.withPath("geo/block/" + blockId.getPath() + ".geo.json");
    }

    public static ResourceLocation texturePath(ResourceLocation blockId) {
        return blockId.withPath("textures/block/" + blockId.getPath() + ".png");
    }

    public static ResourceLocation idOf(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }

    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected @NotNull RenderShape getRenderShape(@NotNull BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new GeoModelBlockEntity(pos, state);
    }

    /**
     * Geo model used for this block state; the client renderer resolves it from the block id.
     */
    public ResourceLocation geoModel(@NotNull BlockState state) {
        return modelPath(idOf(state.getBlock()));
    }

    /**
     * Texture used for this block state. Overridable for state-dependent textures.
     */
    public ResourceLocation geoTexture(@NotNull BlockState state) {
        return texturePath(idOf(state.getBlock()));
    }
}
