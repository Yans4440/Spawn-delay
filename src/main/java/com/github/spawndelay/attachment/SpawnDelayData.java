package com.github.spawndelay.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class SpawnDelayData {
    public int timerTicks;
    public double respawnX, respawnY, respawnZ;
    public float respawnYRot, respawnXRot;

    public SpawnDelayData(int timerTicks, double respawnX, double respawnY, double respawnZ, float respawnYRot, float respawnXRot) {
        this.timerTicks = timerTicks;
        this.respawnX = respawnX;
        this.respawnY = respawnY;
        this.respawnZ = respawnZ;
        this.respawnYRot = respawnYRot;
        this.respawnXRot = respawnXRot;
    }

    public static final Codec<SpawnDelayData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("timerTicks").forGetter(d -> d.timerTicks),
            Codec.DOUBLE.fieldOf("respawnX").forGetter(d -> d.respawnX),
            Codec.DOUBLE.fieldOf("respawnY").forGetter(d -> d.respawnY),
            Codec.DOUBLE.fieldOf("respawnZ").forGetter(d -> d.respawnZ),
            Codec.FLOAT.fieldOf("respawnYRot").forGetter(d -> d.respawnYRot),
            Codec.FLOAT.fieldOf("respawnXRot").forGetter(d -> d.respawnXRot)
    ).apply(instance, SpawnDelayData::new));
}
