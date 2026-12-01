package net.team_occultus.hiddenyears.mixin.boss_event;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.BossEvent;
import net.team_occultus.hiddenyears.mixin_use.boss_event.BossEventCustomRenderer;
import net.team_occultus.hiddenyears.mixin_use.boss_event.MixinTextureInfo;
import net.team_occultus.hiddenyears.mixin_use.boss_event.SimpleCustomRenderer;
import net.team_occultus.hiddenyears.mixin_use.boss_event.SimpleHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;


@Mixin(targets = "net.minecraft.network.protocol.game.ClientboundBossEventPacket$AddOperation")
public abstract class AddOperationMixin {


    @Unique
    private BossEventCustomRenderer hy$renderer;

    @Inject(method = "<init>(Lnet/minecraft/world/BossEvent;)V", at = @At("RETURN"))
    public void initOperation(BossEvent event, CallbackInfo ci) {
        BossEventCustomRenderer renderer = (BossEventCustomRenderer) event;
        this.hy$renderer = new SimpleCustomRenderer();
        this.hy$renderer.setUse$HY(renderer.isUse$HY());
        if (this.hy$renderer.isUse$HY()) {
            this.hy$renderer.setEmpty$HY(renderer.getEmpty$HY());
            this.hy$renderer.setFilled$HY(renderer.getFilled$HY());
            this.hy$renderer.setEmptyInfo$HY(renderer.getEmptyInfo$HY());
            this.hy$renderer.setFilledInfo$HY(renderer.getFilledInfo$HY());
        }
    }

    @Inject(method = "<init>(Lnet/minecraft/network/RegistryFriendlyByteBuf;)V", at = @At("RETURN"))
    public void initOperation2(RegistryFriendlyByteBuf buf, CallbackInfo ci) {
        this.hy$renderer = new SimpleCustomRenderer();
        this.hy$renderer.setUse$HY(buf.readBoolean());
        if (this.hy$renderer.isUse$HY()) {
            this.hy$renderer.setEmpty$HY(readResourceLocation$HY(buf));
            this.hy$renderer.setFilled$HY(readResourceLocation$HY(buf));
            this.hy$renderer.setEmptyInfo$HY(MixinTextureInfo.read(buf));
            this.hy$renderer.setFilledInfo$HY(MixinTextureInfo.read(buf));
        }
    }

    @Inject(method = "dispatch", at = @At("RETURN"))
    public void dispatch(UUID uuid, ClientboundBossEventPacket.Handler handler, CallbackInfo ci) {
        ((SimpleHandler) handler).add2(this.hy$renderer, uuid);
    }

    @Unique
    private static void writeResourceLocation$HY(FriendlyByteBuf buf, ResourceLocation location) {
        buf.writeUtf(location.getNamespace());
        buf.writeUtf(location.getPath());
    }

    @Unique
    private static ResourceLocation readResourceLocation$HY(FriendlyByteBuf buf) {
        return ResourceLocation.fromNamespaceAndPath(buf.readUtf(), buf.readUtf());
    }

    @Inject(method = "write", at = @At("RETURN"))
    public void writeBuf(RegistryFriendlyByteBuf buf, CallbackInfo ci) {
        buf.writeBoolean(this.hy$renderer.isUse$HY());
        if (this.hy$renderer.isUse$HY()) {
            writeResourceLocation$HY(buf, this.hy$renderer.getEmpty$HY());
            writeResourceLocation$HY(buf, this.hy$renderer.getFilled$HY());
            this.hy$renderer.getEmptyInfo$HY().write(buf);
            this.hy$renderer.getFilledInfo$HY().write(buf);
        }
    }
}
