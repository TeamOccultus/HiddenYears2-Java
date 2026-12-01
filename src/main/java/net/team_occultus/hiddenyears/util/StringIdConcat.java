package net.team_occultus.hiddenyears.util;

import net.team_occultus.hiddenyears.HiddenYears;

public class StringIdConcat {
    private final String id;
    private final String type;

    public StringIdConcat(String id, String type) {
        this.id = id;
        this.type = type;
    }

    public StringIdConcat(String type) {
        this(HiddenYears.MOD_ID, type);
    }

    public String getId(String name) {
        return this.type + '.' + this.id + '.' + name;
    }
}
