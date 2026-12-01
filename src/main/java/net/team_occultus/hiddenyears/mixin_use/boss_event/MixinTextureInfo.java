package net.team_occultus.hiddenyears.mixin_use.boss_event;

import net.minecraft.network.FriendlyByteBuf;

public class MixinTextureInfo {
    public int offestX = 0;
    public int offestY = 0;
    public int offestU = 0;
    public int offestV = 0;
    public int uWidth;
    public int vHeight;

    public MixinTextureInfo(int width, int height) {
        this.uWidth = width;
        this.vHeight = height;
    }

    public MixinTextureInfo(int offestX, int offestY, int offestU, int offestV, int width, int height) {
        this.offestX = offestX;
        this.offestY = offestY;
        this.offestU = offestU;
        this.offestV = offestV;
        this.uWidth = width;
        this.vHeight = height;
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeInt(this.offestX);
        buf.writeInt(this.offestY);
        buf.writeInt(this.offestU);
        buf.writeInt(this.offestV);
        buf.writeInt(this.uWidth);
        buf.writeInt(this.vHeight);
    }

    public static MixinTextureInfo read(FriendlyByteBuf buf) {
        return new MixinTextureInfo(buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt());
    }
}
