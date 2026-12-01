package net.team_occultus.hiddenyears.mixin.entity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.level.Level;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.mixin_use.boss_event.ServerBEBuilder;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WitherBoss.class)
public abstract class WitherBossMixin {


    @Mutable
    @Shadow
    @Final
    private ServerBossEvent bossEvent;
    @Unique
    private static final ResourceLocation EMPTY_PROGRESS = ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/ui/wither_bar_empty.png");
    @Unique
    private static final ResourceLocation FILLED_PROGRESS = ResourceLocation.fromNamespaceAndPath(HiddenYears.MOD_ID, "textures/ui/wither_bar_filled.png");

    @Inject(method = "<init>", at = @At("RETURN"))
    public void initBoss(EntityType<? extends WitherBoss> p_31437_, Level p_31438_, CallbackInfo ci) {
        this.bossEvent = (ServerBossEvent) ServerBEBuilder.of(this.bossEvent.getName())
                .setSizeUV(268, 15, ServerBEBuilder.Type.FILLED)
                .setSizeUV(268, 15, ServerBEBuilder.Type.EMPTY)
                .setTexture(EMPTY_PROGRESS, FILLED_PROGRESS)
                .offestAuto()
                .build()
                .setDarkenScreen(true);
    }
}
