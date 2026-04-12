package net.team_occultus.hiddenyears.register.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.team_occultus.hiddenyears.HiddenYears;

public class HYWeaponItems {
    public static final DeferredRegister<Item> REGISTER = DeferredRegister.create(Registries.ITEM, HiddenYears.MODID);
    //arrow
    public static final DeferredHolder<Item,Item> DAY_LIGHT_ARROW = REGISTER.register("daylight_arrow",()->
            new Item(new Item.Properties()));
    //bows

}
