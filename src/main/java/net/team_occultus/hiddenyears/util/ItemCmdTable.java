package net.team_occultus.hiddenyears.util;

import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class ItemCmdTable {
    private Container container;
    private final List<Cmd> cmd = new ArrayList<>();

    public enum CMD {
        REMOVE, ADD, REMOVE_ALL
    }

    public static class Cmd {
        CMD cmdType;
        int index;
        int count;
        ItemStack stack;
    }

    public void setContainer(Container container) {
        this.container = container;
    }

    public void removeItem(int index, int count) {
        Cmd cmd1 = new Cmd();
        cmd1.cmdType = CMD.REMOVE;
        cmd1.count = count;
        cmd1.index = index;
        this.cmd.add(cmd1);
    }

    public void removeItem(int index) {
        Cmd cmd1 = new Cmd();
        cmd1.cmdType = CMD.REMOVE_ALL;
        cmd1.index = index;
        this.cmd.add(cmd1);
    }

    public void addItem(int index, ItemStack item) {
        Cmd cmd1 = new Cmd();
        cmd1.cmdType = CMD.ADD;
        cmd1.index = index;
        cmd1.stack = item;
        this.cmd.add(cmd1);
    }

    public void runCmd() {
        for (Cmd cmd : this.cmd) {
            switch (cmd.cmdType) {
                case REMOVE -> this.container.removeItem(cmd.index, cmd.count);
                case ADD -> this.container.setItem(cmd.index, cmd.stack);
                case REMOVE_ALL -> this.container.setItem(cmd.index, ItemStack.EMPTY);
            }
        }
        this.cmd.clear();
    }
}
