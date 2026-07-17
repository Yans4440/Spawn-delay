package com.github.spawndelay.attachment;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.bus.api.IEventBus;
import java.util.function.Supplier;

public class AttachmentRegistry {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, "spawndelay");

    public static final Supplier<AttachmentType<SpawnDelayData>> SPAWN_DELAY_DATA = ATTACHMENT_TYPES.register(
            "spawn_delay",
            () -> AttachmentType.builder(() -> new SpawnDelayData(0, 0, 0, 0, 0, 0))
                    .serialize(SpawnDelayData.CODEC)
                    .build()
    );

    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }
}
