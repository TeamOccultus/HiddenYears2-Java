package net.team_occultus.hiddenyears.mixin.boss_event;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.BossEvent;
import net.team_occultus.hiddenyears.mixin_use.boss_event.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;


@Mixin(targets="net.minecraft.network.protocol.game.ClientboundBossEventPacket$AddOperation")
public abstract class AddOperationMixin {


    @Unique
    private BossEventCustomRenderer hy$renderer;

    @Inject(method = "<init>(Lnet/minecraft/world/BossEvent;)V",at=@At("RETURN"))
    public void initOperation(BossEvent event,CallbackInfo ci){
        BossEventCustomRenderer renderer =(BossEventCustomRenderer) event;
        this.hy$renderer = new SimpleCustomRenderer();
        hy$renderer.setUse$HY(renderer.isUse$HY());
        if(hy$renderer.isUse$HY()){
            hy$renderer.setEmpty$HY(renderer.getEmpty$HY());
            hy$renderer.setFilled$HY(renderer.getFilled$HY());
            hy$renderer.setEmptyInfo$HY(renderer.getEmptyInfo$HY());
            hy$renderer.setFilledInfo$HY(renderer.getFilledInfo$HY());
        }
    }

    @Inject(method = "<init>(Lnet/minecraft/network/RegistryFriendlyByteBuf;)V",at=@At("RETURN"))
    public void initOperation2(RegistryFriendlyByteBuf buf, CallbackInfo ci){
        this.hy$renderer = new SimpleCustomRenderer();
        hy$renderer.setUse$HY(buf.readBoolean());
        if(hy$renderer.isUse$HY()){
            hy$renderer.setEmpty$HY(readResourceLocation$HY(buf));
            hy$renderer.setFilled$HY(readResourceLocation$HY(buf));
            hy$renderer.setEmptyInfo$HY(MixinTextureInfo.read(buf));
            hy$renderer.setFilledInfo$HY(MixinTextureInfo.read(buf));
        }
    }
    @Inject(method = "dispatch",at=@At("RETURN"))
    public void dispatch(UUID uuid, ClientboundBossEventPacket.Handler handler,CallbackInfo ci){
        ((SimpleHandler)handler).add2(this.hy$renderer,uuid);
    }
    @Unique
    private static void writeResourceLocation$HY(FriendlyByteBuf buf,ResourceLocation location){
        buf.writeUtf(location.getNamespace());
        buf.writeUtf(location.getPath());
    }
    @Unique
    private static ResourceLocation readResourceLocation$HY(FriendlyByteBuf buf){
        return ResourceLocation.fromNamespaceAndPath(buf.readUtf(),buf.readUtf());
    }

    @Inject(method = "write",at= @At("RETURN"))
    public void writeBuf(RegistryFriendlyByteBuf buf, CallbackInfo ci) {
        buf.writeBoolean(hy$renderer.isUse$HY());
        if(hy$renderer.isUse$HY()){
            writeResourceLocation$HY(buf, hy$renderer.getEmpty$HY());
            writeResourceLocation$HY(buf, hy$renderer.getFilled$HY());
            hy$renderer.getEmptyInfo$HY().write(buf);
            hy$renderer.getFilledInfo$HY().write(buf);
        }
    }
}
