package com.xm666.realisticcruelty.math;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public class Random {
    private static final RandomSource random = RandomSource.create();

    public static int nextInt() {
        return random.nextInt();
    }

    public static int nextInt(int max) {
        return random.nextInt(max + 1);
    }

    public static int nextInt(int min, int max) {
        return random.nextInt(min, max + 1);
    }

    public static float nextFloat() {
        return random.nextFloat();
    }

    public static float nextFloat(float max) {
        return random.nextFloat() * max;
    }

    public static float nextFloat(float min, float max) {
        return random.nextFloat() * (max - min) + min;
    }

    public static double nextDouble() {
        return random.nextDouble();
    }

    public static double nextDouble(double max) {
        return random.nextDouble() * max;
    }

    public static double nextDouble(double min, double max) {
        return random.nextDouble() * (max - min) + min;
    }

    public static float nextAngle(float spread) {
        var spreadAngle = Mth.DEG_TO_RAD * spread;
        return Random.nextFloat(-spreadAngle, spreadAngle);
    }

    public static Vec3 randomRotate(Vec3 direction, float angle) {
        var perpendicular = VectorMath.getPerpendicular(direction);
        var perpendicular3f = perpendicular.toVector3f();
        var perpendicularRotation = VectorMath.quaternionFromAxisAngle(perpendicular3f, angle);

        var direction3f = direction.toVector3f();
        var randomAngle = nextFloat(Mth.TWO_PI);
        var randomRotation = VectorMath.quaternionFromAxisAngle(direction3f, randomAngle);

        direction3f.rotate(perpendicularRotation).rotate(randomRotation);
        return new Vec3(direction3f);
    }
}
