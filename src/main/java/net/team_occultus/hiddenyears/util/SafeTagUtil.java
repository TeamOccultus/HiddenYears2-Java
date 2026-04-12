package net.team_occultus.hiddenyears.util;

import net.minecraft.nbt.CompoundTag;

public class SafeTagUtil {
        public static int getInt(CompoundTag tag, String name,int defaultValue){
            if(tag.contains(name)) {
                return tag.getInt(name);
            } else{
                tag.putInt(name,defaultValue);
                return defaultValue;
            }
        }
        public static String getString(CompoundTag tag, String name,String defaultValue){
            if(tag.contains(name)) {
                return tag.getString(name);
            } else{
                tag.putString(name,defaultValue);
                return defaultValue;
            }
        }
        public static int getInt(CompoundTag tag, String name){
            if(tag.contains(name)) {
                return tag.getInt(name);
            } else{
                tag.putInt(name,0);
                return 0;
            }
        }
        public static CompoundTag getCompound(CompoundTag tag, String name) {
            if(tag.contains(name)) {
                return tag.getCompound(name);
            } else{
                tag.put(name,new CompoundTag());
                return new CompoundTag();
            }
        }
        public static CompoundTag getCompound(CompoundTag tag, String name,CompoundTag defaultValue) {
            if(tag.contains(name)) {
                return tag.getCompound(name);
            } else{
                tag.put(name,defaultValue);
                return defaultValue;
            }
        }

}
