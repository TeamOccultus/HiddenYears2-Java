package net.team_occultus.hiddenyears.mixin_use.boss_event;

import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.world.BossEvent;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.UUID;

public final class SimpleHandler implements ClientboundBossEventPacket.Handler {
    private final ClientboundBossEventPacket.Handler handler;

    public SimpleHandler(ClientboundBossEventPacket.Handler handler) {
        this.handler = handler;
    }

    @Override
    public void add(@NotNull UUID p_178689_, @NotNull Component p_178690_, float p_178691_, BossEvent.@NotNull BossBarColor p_178692_, BossEvent.@NotNull BossBarOverlay p_178693_, boolean p_178694_, boolean p_178695_, boolean p_178696_) {
        this.handler.add(p_178689_, p_178690_, p_178691_, p_178692_, p_178693_, p_178694_, p_178695_, p_178696_);
    }

    @Override
    public void remove(@NotNull UUID p_178681_) {
        this.handler.remove(p_178681_);
    }

    @Override
    public void updateProgress(@NotNull UUID p_178682_, float p_178683_) {
        this.handler.updateProgress(p_178682_, p_178683_);
    }

    @Override
    public void updateName(@NotNull UUID p_178687_, @NotNull Component p_178688_) {
        this.handler.updateName(p_178687_, p_178688_);
    }

    @Override
    public void updateStyle(@NotNull UUID p_178684_, BossEvent.@NotNull BossBarColor p_178685_, BossEvent.@NotNull BossBarOverlay p_178686_) {
        this.handler.updateStyle(p_178684_, p_178685_, p_178686_);
    }

    @Override
    public void updateProperties(@NotNull UUID p_178697_, boolean p_178698_, boolean p_178699_, boolean p_178700_) {
        this.handler.updateProperties(p_178697_, p_178698_, p_178699_, p_178700_);
    }

    public void add2(BossEventCustomRenderer renderer, UUID uuid) {
        BossEventCustomRenderer renderer2 = (BossEventCustomRenderer) this.events.get(uuid);
        renderer2.setUse$HY(renderer.isUse$HY());
        if (renderer2.isUse$HY()) {
            renderer2.setFilledInfo$HY(renderer.getFilledInfo$HY());
            renderer2.setEmptyInfo$HY(renderer.getEmptyInfo$HY());
            renderer2.setEmpty$HY(renderer.getEmpty$HY());
            renderer2.setFilled$HY(renderer.getFilled$HY());
        }
    }

    private Map<UUID, LerpingBossEvent> events;

    public void set(Map<UUID, LerpingBossEvent> bossEvent) {
        this.events = bossEvent;
    }
}
