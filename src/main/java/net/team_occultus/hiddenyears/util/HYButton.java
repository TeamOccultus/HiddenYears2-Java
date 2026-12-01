package net.team_occultus.hiddenyears.util;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class HYButton extends Button {
    private final ResourceLocation press, empty;

    public HYButton(int x, int y, int width, int height, OnPress onPress, ResourceLocation press, ResourceLocation empty) {
        super(x, y, width, height, Component.empty(), onPress, DEFAULT_NARRATION);
        this.press = press;
        this.empty = empty;
    }

    @Override
    public void renderWidget(@NotNull GuiGraphics graphics, int x, int y, float v) {
        graphics.blit(this.isHovered ? this.press : this.empty, x, y, 0, 0, this.width, this.height);
    }
}
