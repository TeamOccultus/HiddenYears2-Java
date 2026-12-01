package net.team_occultus.hiddenyears.main;

import net.minecraft.client.gui.components.AbstractWidget;

import java.util.ArrayList;
import java.util.List;

public class HYMainPage {
    public final List<AbstractWidget> widgets;

    public HYMainPage() {
        this.widgets = new ArrayList<>();
    }

    public void initWidgets(Comparable<AbstractWidget> how) {
        for (AbstractWidget widget : this.widgets) {
            how.compareTo(widget);
        }
    }

    protected void addWidget(AbstractWidget widget) {
        this.widgets.add(widget);
    }

}
