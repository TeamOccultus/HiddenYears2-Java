package net.team_occultus.hiddenyears.mixin_use.boss_event;


import net.minecraft.resources.ResourceLocation;


public interface BossEventCustomRenderer {
    ResourceLocation getEmpty$HY();

    ResourceLocation getFilled$HY();

    void setEmpty$HY(ResourceLocation texture);

    void setFilled$HY(ResourceLocation texture);

    void setUse$HY(boolean isUse);

    boolean isUse$HY();

    MixinTextureInfo getEmptyInfo$HY();

    void setEmptyInfo$HY(MixinTextureInfo info);

    MixinTextureInfo getFilledInfo$HY();

    void setFilledInfo$HY(MixinTextureInfo info);

}
