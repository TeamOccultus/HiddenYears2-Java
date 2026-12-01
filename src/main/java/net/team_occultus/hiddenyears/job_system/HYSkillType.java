package net.team_occultus.hiddenyears.job_system;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class HYSkillType {
    private final HYJobSkillBuilder builder;
    private final Component name;
    private final ResourceLocation id;
    public final int index;

    public HYSkillType(ResourceLocation id, HYJobSkillBuilder builder, int index) {
        this.builder = builder;
        this.id = id;
        this.index = index;
        this.name = Component.translatable("skill." + id.getPath() + "." + index);
    }

    public ResourceLocation getId() {
        return this.id;
    }

    public HYJobSkillBuilder getBuilder() {
        return this.builder;
    }

    public String getName() {
        return this.name.getString();
    }

    public Component getDisplayName() {
        return this.name;
    }
}
