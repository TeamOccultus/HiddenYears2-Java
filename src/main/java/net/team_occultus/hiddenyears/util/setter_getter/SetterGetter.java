package net.team_occultus.hiddenyears.util.setter_getter;

import net.team_occultus.hiddenyears.util.SetGetter;

public class SetterGetter<T> implements SetGetter<T> {
    private T value;

    public SetterGetter(T value) {
        this.value = value;
    }

    @Override
    public T get() {
        return this.value;
    }

    @Override
    public void set(T value) {
        this.value = value;
    }
}
