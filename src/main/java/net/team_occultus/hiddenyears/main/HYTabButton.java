package net.team_occultus.hiddenyears.main;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class HYTabButton extends Button {
    private final ResourceLocation fill, empty;
    private final HYTabManager manager;
    public final int index;

    public HYTabButton(Builder builder, ResourceLocation fill, ResourceLocation empty, HYTabManager manager, int index) {
        super(builder);
        this.fill = fill;
        this.empty = empty;
        this.manager = manager;
        this.index = index;
    }

    public void choose() {
        this.manager.chooseIndex = this.index;
    }

    public boolean isChoose() {
        return this.index == this.manager.chooseIndex;
    }

    @Override
    public void renderWidget(@NotNull GuiGraphics graphics, int x, int y, float v) {
        if (this.isChoose()) {
            graphics.blit(this.fill, this.getX(), this.getY(), 0, 0, 26, 32);
        } else {
            graphics.blit(this.empty, this.getX(), this.getY(), 0, 0, 26, 32);
        }
    }
}
