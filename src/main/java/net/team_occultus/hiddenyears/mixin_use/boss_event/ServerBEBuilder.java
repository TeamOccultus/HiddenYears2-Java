package net.team_occultus.hiddenyears.mixin_use.boss_event;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.BossEvent;

public class ServerBEBuilder {
    public static ServerBEBuilder of(Component component) {
        return new ServerBEBuilder(component);
    }

    private Component component;

    private ServerBEBuilder(Component component) {
        this.component = component;
    }

    public ServerBEBuilder setComponent(Component component) {
        this.component = component;
        return this;
    }

    private ResourceLocation empty = null, filled = null;

    public ServerBEBuilder setTexture(ResourceLocation empty, ResourceLocation filled) {
        this.empty = empty;
        this.filled = filled;
        return this;
    }

    private int offestX = 0, offestY = 0;
    private int width = 19, height = 268;
    private int offestU = 0, offestV = 0;
    private int offestX1 = 0, offestY1 = 0;
    private int width1, height1;
    private int offestU1 = 0, offestV1 = 0;

    public enum Type {
        EMPTY, FILLED
    }

    public ServerBEBuilder setOffestXY(int x, int y, Type type) {
        switch (type) {
            case EMPTY:
                this.offestX = x;
                this.offestY = y;
                break;
            case FILLED:
                this.offestX1 = x;
                this.offestY1 = y;
                break;
        }
        return this;
    }

    public ServerBEBuilder setOffestUV(int u, int v, Type type) {
        switch (type) {
            case EMPTY:
                this.offestU = u;
                this.offestV = v;
                break;
            case FILLED:
                this.offestU1 = u;
                this.offestV1 = v;
                break;
        }
        return this;
    }

    public ServerBEBuilder offestAuto() {
        this.setOffestXY(-this.width / 2 + 91, 0, Type.EMPTY);
        this.setOffestXY(-this.width1 / 2 + 91, 0, Type.FILLED);
        return this;
    }

    public ServerBEBuilder setSizeUV(int width, int height, Type type) {
        switch (type) {
            case EMPTY:
                this.width = width;
                this.height = height;
                break;
            case FILLED:
                this.width1 = width;
                this.height1 = height;
        }
        return this;
    }

    public ServerBossEvent build() {
        ServerBossEvent event = new ServerBossEvent(this.component, BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.PROGRESS);
        BossEventCustomRenderer renderer = (BossEventCustomRenderer) event;
        renderer.setEmpty$HY(this.empty);
        renderer.setFilled$HY(this.filled);
        renderer.setEmptyInfo$HY(new MixinTextureInfo(this.offestX, this.offestY, this.offestU, this.offestV, this.width, this.height));
        renderer.setFilledInfo$HY(new MixinTextureInfo(this.offestX1, this.offestY1, this.offestU1, this.offestV1, this.width1, this.height1));
        renderer.setUse$HY(true);
        return event;
    }
}
