package net.team_occultus.hiddenyears.util;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.team_occultus.hiddenyears.util.common.CommonBoolean;

public class ActiveSlot extends Slot {
    private final CommonBoolean active;

    public ActiveSlot(Container container, int slot, int x, int y, CommonBoolean active) {
        super(container, slot, x, y);
        this.active = active;
    }

    @Override
    public boolean isActive() {
        return this.active.value;
    }

    public void setActive(boolean active) {
        this.active.value = active;
    }
}
