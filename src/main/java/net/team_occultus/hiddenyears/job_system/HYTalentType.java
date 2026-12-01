package net.team_occultus.hiddenyears.job_system;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class HYTalentType {
    private final HYJobTalentBuilder builder;
    private final Component name;
    private final ResourceLocation id;

    public HYTalentType(ResourceLocation id, HYJobTalentBuilder builder) {
        this.builder = builder;
        this.id = id;
        this.name = Component.translatable("talent." + id.getNamespace() + id.getPath());
    }

    public ResourceLocation getId() {
        return this.id;
    }

    public HYJobTalentBuilder getBuilder() {
        return this.builder;
    }

    public String getName() {
        return this.name.getString();
    }

    public Component getDisplayName() {
        return this.name;
    }
}
