package com.github.spawndelay.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import com.github.spawndelay.client.ClientTimerData;

public class PacketHandler {
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("spawndelay").versioned("1.0");

        registrar.playToClient(
                SyncTimerPayload.TYPE,
                SyncTimerPayload.STREAM_CODEC,
                PacketHandler::handleSyncTimer
        );
    }

    private static void handleSyncTimer(SyncTimerPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            ClientTimerData.setTimerTicks(payload.timerTicks());
        });
    }
}
