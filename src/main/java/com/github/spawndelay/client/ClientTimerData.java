package com.github.spawndelay.client;

public class ClientTimerData {
    private static int timerTicks = 0;

    public static void setTimerTicks(int ticks) {
        timerTicks = ticks;
    }

    public static int getTimerTicks() {
        return timerTicks;
    }
}
