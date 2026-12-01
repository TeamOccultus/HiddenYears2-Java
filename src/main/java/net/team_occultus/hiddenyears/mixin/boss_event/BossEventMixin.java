package net.team_occultus.hiddenyears.mixin.boss_event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.BossEvent;
import net.team_occultus.hiddenyears.mixin_use.boss_event.BossEventCustomRenderer;
import net.team_occultus.hiddenyears.mixin_use.boss_event.MixinTextureInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BossEvent.class)
public abstract class BossEventMixin implements BossEventCustomRenderer {
    @Unique
    private ResourceLocation empty$HY = null, filled$HY = null;

    @Override
    public ResourceLocation getEmpty$HY() {
        return this.empty$HY;
    }

    @Unique
    private MixinTextureInfo empty1$HY = null, filled1$HY = null;
    @Unique
    private boolean isUse$HY = false;

    @Override
    public void setUse$HY(boolean isUse) {
        this.isUse$HY = isUse;
    }

    @Override
    public boolean isUse$HY() {
        return this.isUse$HY;
    }

    @Override
    public MixinTextureInfo getEmptyInfo$HY() {
        return this.empty1$HY;
    }

    @Override
    public void setEmptyInfo$HY(MixinTextureInfo info) {
        this.empty1$HY = info;
    }

    @Override
    public MixinTextureInfo getFilledInfo$HY() {
        return this.filled1$HY;
    }

    @Override
    public void setFilledInfo$HY(MixinTextureInfo info) {
        this.filled1$HY = info;
    }


    @Override
    public ResourceLocation getFilled$HY() {
        return this.filled$HY;
    }

    @Override
    public void setEmpty$HY(ResourceLocation texture) {
        this.empty$HY = texture;
    }

    @Override
    public void setFilled$HY(ResourceLocation texture) {
        this.filled$HY = texture;
    }
}
