package net.team_occultus.hiddenyears.main;

import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class HYTabManager {
    public int chooseIndex;
    public HYTabButton[] buttons;
    private final int x;
    private final int y;
    private final int offest;

    public HYTabManager(int x, int y, int offest, int chooseIndex) {
        this.x = x;
        this.y = y;
        this.offest = offest;
        this.chooseIndex = chooseIndex;
    }

    public HYTabButton createTab(ResourceLocation fill, ResourceLocation empty, int index, Button.OnPress press) {
        return this.buttons[index] = new HYTabButton(Button.builder(Component.empty(), press)
                .pos(this.x, this.y + this.offest * index)
                .size(26, 32)
                , fill, empty, this, index);
    }
}
