package com.github.spawndelay.event;

import com.github.spawndelay.attachment.AttachmentRegistry;
import com.github.spawndelay.attachment.SpawnDelayData;
import com.github.spawndelay.config.SpawnDelayConfig;
import com.github.spawndelay.network.SyncTimerPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = "spawndelay", bus = EventBusSubscriber.Bus.GAME)
public class ServerEventHandler {

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (!event.isEndConquered() && event.getEntity() instanceof ServerPlayer player) {
            int delaySeconds = SpawnDelayConfig.RESPAWN_DELAY_SECONDS.get();
            if (delaySeconds > 0) {
                int delayTicks = delaySeconds * 20;
                SpawnDelayData data = new SpawnDelayData(
                        delayTicks,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        player.getYRot(),
                        player.getXRot()
                );
                player.setData(AttachmentRegistry.SPAWN_DELAY_DATA, data);
                player.setGameMode(GameType.SPECTATOR);
                PacketDistributor.sendToPlayer(player, new SyncTimerPayload(delayTicks));
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            if (player.hasData(AttachmentRegistry.SPAWN_DELAY_DATA)) {
                SpawnDelayData data = player.getData(AttachmentRegistry.SPAWN_DELAY_DATA);
                if (data.timerTicks > 0) {
                    PacketDistributor.sendToPlayer(player, new SyncTimerPayload(data.timerTicks));
                    if (player.gameMode.getGameModeForPlayer() != GameType.SPECTATOR) {
                        player.setGameMode(GameType.SPECTATOR);
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            if (player.hasData(AttachmentRegistry.SPAWN_DELAY_DATA)) {
                SpawnDelayData data = player.getData(AttachmentRegistry.SPAWN_DELAY_DATA);
                if (data.timerTicks > 0) {
                    data.timerTicks--;
                    player.setData(AttachmentRegistry.SPAWN_DELAY_DATA, data); // To ensure NBT gets saved if modified

                    // Freeze position
                    player.connection.teleport(data.respawnX, data.respawnY, data.respawnZ, data.respawnYRot, data.respawnXRot);

                    if (data.timerTicks % 20 == 0) { // Sync every second just in case
                        PacketDistributor.sendToPlayer(player, new SyncTimerPayload(data.timerTicks));
                    }

                    if (data.timerTicks <= 0) {
                        player.setGameMode(SpawnDelayConfig.POST_RESPAWN_GAMEMODE.get());
                        PacketDistributor.sendToPlayer(player, new SyncTimerPayload(0));
                    }
                }
            }
        }
    }
}
