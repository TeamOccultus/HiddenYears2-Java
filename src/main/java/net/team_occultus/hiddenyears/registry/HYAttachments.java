package net.team_occultus.hiddenyears.registry;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.team_occultus.hiddenyears.HiddenYears;
import net.team_occultus.hiddenyears.attachment.JobAttachment;

public final class HYAttachments {
    public static final DeferredRegister<AttachmentType<?>> REGISTRY = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, HiddenYears.MOD_ID);

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<JobAttachment>> PLAYER_DATA = REGISTRY.register("player_data", () -> AttachmentType.builder(JobAttachment::new).serialize(JobAttachment.CODEC).copyOnDeath().build());
}
