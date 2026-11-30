package net.team_occultus.hiddenyears.mixin.boss_event;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket.Handler;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.BossEvent;
import net.team_occultus.hiddenyears.mixin_use.boss_event.BossEventCustomRenderer;
import net.team_occultus.hiddenyears.mixin_use.boss_event.MixinTextureInfo;
import net.team_occultus.hiddenyears.mixin_use.boss_event.SimpleHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Map;
import java.util.UUID;

@Mixin(BossHealthOverlay.class)
public abstract class BossHealthOverlayMixin {
    @Shadow
    @Final
    Map<UUID, LerpingBossEvent> events;
    @Shadow
    @Final
    private static ResourceLocation[] OVERLAY_PROGRESS_SPRITES;

    @Shadow
    @Final
    private static ResourceLocation[] OVERLAY_BACKGROUND_SPRITES;

    @Redirect(method = "drawBar(Lnet/minecraft/client/gui/GuiGraphics;IILnet/minecraft/world/BossEvent;I[Lnet/minecraft/resources/ResourceLocation;[Lnet/minecraft/resources/ResourceLocation;)V",
            at= @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIIIIIII)V",
                    ordinal = 0))
    private void drawBarNew(GuiGraphics instance, ResourceLocation texture, int p_283134_, int p_2827782_,int p_2831342_,int p_281478_, int p_282778_,int x , int y,  int i
    , GuiGraphics graphics, int x1, int y1, BossEvent bossEvent,int p_283619_,ResourceLocation[] p_296156_, ResourceLocation[] p_296292_){
        BossEventCustomRenderer renderer=(BossEventCustomRenderer)bossEvent;
        MixinTextureInfo info =renderer.getEmptyInfo$HY();
        MixinTextureInfo info2 =renderer.getFilledInfo$HY();
        if(renderer.isUse$HY()){
            if(p_296292_== OVERLAY_BACKGROUND_SPRITES)
                    instance.blit(renderer.getEmpty$HY(), x1 + info.offestX, y1 + info.offestY
                            , info.offestU, info.offestV, info.uWidth, info.vHeight, info.uWidth, info.vHeight);

               else if(p_296292_== OVERLAY_PROGRESS_SPRITES)
                    instance.blit(renderer.getFilled$HY(), x1 + info2.offestX, y1 + info2.offestY
                            , info2.offestU, info2.offestV,(int)(bossEvent.getProgress()*info2.uWidth), info2.vHeight,info2.uWidth, info2.vHeight);

        }else{
            instance.blit(texture,p_283134_,  p_2827782_, p_2831342_, p_281478_,  p_282778_,x ,  y,i);

        }
    }
    @Redirect(method = "update",at= @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ClientboundBossEventPacket;dispatch(Lnet/minecraft/network/protocol/game/ClientboundBossEventPacket$Handler;)V"))
    public void update(ClientboundBossEventPacket instance, Handler handler){
        SimpleHandler handler1 = new SimpleHandler(handler);
        handler1.set(BossHealthOverlayMixin.this.events);
        instance.dispatch(handler1);
    }
}
