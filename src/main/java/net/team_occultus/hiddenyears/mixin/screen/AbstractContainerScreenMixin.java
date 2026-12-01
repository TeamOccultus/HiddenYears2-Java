package net.team_occultus.hiddenyears.mixin.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin<T extends AbstractContainerMenu> extends ScreenMixin {
    @Shadow
    protected int imageHeight;
    @Shadow
    protected int imageWidth;
    @Shadow
    @Final
    protected T menu;

    @Shadow
    public abstract void onClose();

    @Shadow
    public abstract void renderBackground(GuiGraphics p_295206_, int p_295457_, int p_294596_, float p_296351_);

    @Shadow
    protected int topPos;
    @Shadow
    protected int leftPos;
}
