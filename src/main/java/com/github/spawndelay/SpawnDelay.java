package com.github.spawndelay;

import com.github.spawndelay.attachment.AttachmentRegistry;
import com.github.spawndelay.config.SpawnDelayConfig;
import com.github.spawndelay.network.PacketHandler;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod("spawndelay")
public class SpawnDelay {

    public SpawnDelay(IEventBus modEventBus, ModContainer modContainer) {
        // Register the deferred registry for data attachments
        AttachmentRegistry.register(modEventBus);

        // Register the networking payload handlers
        modEventBus.addListener(PacketHandler::register);

        // Register the server config
        modContainer.registerConfig(ModConfig.Type.SERVER, SpawnDelayConfig.SPEC);
    }
}
