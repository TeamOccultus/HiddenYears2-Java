package net.team_occultus.hiddenyears.util;

import net.minecraft.nbt.CompoundTag;

public class SafeTag {
    private CompoundTag tag;

    public void setCompoundTag(CompoundTag tag) {
        this.tag = tag;
    }

    public int getInt(String name, int defaultValue) {
        if (this.tag.contains(name)) {
            return this.tag.getInt(name);
        } else {
            this.tag.putInt(name, defaultValue);
            return defaultValue;
        }
    }

    public String getString(String name, String defaultValue) {
        if (this.tag.contains(name)) {
            return this.tag.getString(name);
        } else {
            this.tag.putString(name, defaultValue);
            return defaultValue;
        }
    }

    public int getInt(String name) {
        if (this.tag.contains(name)) {
            return this.tag.getInt(name);
        } else {
            this.tag.putInt(name, 0);
            return 0;
        }
    }

    public CompoundTag getCompound(String name) {
        if (this.tag.contains(name)) {
            return this.tag.getCompound(name);
        } else {
            this.tag.put(name, new CompoundTag());
            return new CompoundTag();
        }
    }

    public CompoundTag getCompound(String name, CompoundTag defaultValue) {
        if (this.tag.contains(name)) {
            return this.tag.getCompound(name);
        } else {
            this.tag.put(name, defaultValue);
            return defaultValue;
        }
    }
}
