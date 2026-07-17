package com.github.spawndelay.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record SyncTimerPayload(int timerTicks) implements CustomPacketPayload {
    public static final Type<SyncTimerPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("spawndelay", "sync_timer"));
    public static final StreamCodec<ByteBuf, SyncTimerPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, SyncTimerPayload::timerTicks,
            SyncTimerPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
