package com.github.spawndelay.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@EventBusSubscriber(modid = "spawndelay", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEventHandler {

    @SubscribeEvent
    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.HOTBAR, ResourceLocation.fromNamespaceAndPath("spawndelay", "timer_overlay"), (guiGraphics, deltaTracker) -> {
            int ticks = ClientTimerData.getTimerTicks();
            if (ticks > 0) {
                Minecraft mc = Minecraft.getInstance();
                int seconds = (int) Math.ceil(ticks / 20.0);
                Component textComponent = Component.translatable("gui.spawndelay.timer", seconds);
                String text = textComponent.getString();
                
                int screenWidth = guiGraphics.guiWidth();
                int screenHeight = guiGraphics.guiHeight();
                int textWidth = mc.font.width(text);
                
                int x = (screenWidth - textWidth) / 2;
                int y = screenHeight - 60; // Just above hotbar
                
                guiGraphics.drawString(mc.font, text, x, y, 0xFF5555, true);
            }
        });
    }
}
