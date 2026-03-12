package net.team_occultus.hiddenyears.mixin.boss_event;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket.Handler;
import net.minecraft.resources.ResourceLocation;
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

    @Redirect(method = "drawBar(Lnet/minecraft/client/gui/GuiGraphics;IILnet/minecraft/world/BossEvent;II)V",
            at= @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIIIII)V",
                    ordinal = 0))
    private void drawBarNew(GuiGraphics instance, ResourceLocation texture, int x , int y, int p_283134_, int p_282778_, int p_281478_, int p
    , GuiGraphics graphics, int p_283675_, int p_282498_, BossEvent bossEvent, int p_283619_, int i){
        BossEventCustomRenderer renderer=(BossEventCustomRenderer)bossEvent;
        MixinTextureInfo info =renderer.getEmptyInfo$HY();
        MixinTextureInfo info2 =renderer.getEmptyInfo$HY();
        if(renderer.isUse$HY()){
            switch (i){
                case 0:
                    instance.blit(renderer.getEmpty$HY(), x + info.offestX, y + info.offestY
                            , info.offestU, info.offestV, info.uWidth, info.vHeight, info.uWidth, info.vHeight);
                    break;
                case 5:
                    instance.blit(renderer.getFilled$HY(), x + info2.offestX, y + info2.offestY
                            , info2.offestU, info2.offestV,(int)(bossEvent.getProgress()*info2.uWidth), info2.vHeight,info2.uWidth, info2.vHeight);
                    break;
            }
        }else{
            instance.blit(texture,x,y,p_283134_,p_282778_,p_281478_,i);

        }
    }
    @Redirect(method = "update",at= @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ClientboundBossEventPacket;dispatch(Lnet/minecraft/network/protocol/game/ClientboundBossEventPacket$Handler;)V"))
    public void update(ClientboundBossEventPacket instance, Handler handler){
        SimpleHandler handler1 = new SimpleHandler(handler);
        handler1.set(BossHealthOverlayMixin.this.events);
        instance.dispatch(handler1);
    }
}
