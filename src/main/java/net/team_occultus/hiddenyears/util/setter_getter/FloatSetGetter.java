package net.team_occultus.hiddenyears.util.setter_getter;

import net.team_occultus.hiddenyears.util.SetGetter;

public class FloatSetGetter implements SetGetter<Float> {
    private float value;

    public FloatSetGetter(float value) {
        this.value = value;
    }

    public FloatSetGetter() {
        this.value = 0;
    }

    @Override
    public Float get() {
        return this.value;
    }

    @Override
    public void set(Float value) {
        this.value = value;
    }
}
