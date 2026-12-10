package com.fakepixel.chc;

public class CompassReading {

    public final double playerX;
    public final double playerZ;
    public final float playerYaw;
    public final float needleYaw;
    public final double bearing;
    public final long timestamp;

    public CompassReading(
            double playerX,
            double playerZ,
            float playerYaw,
            float needleYaw,
            double bearing) {

        this.playerX = playerX;
        this.playerZ = playerZ;
        this.playerYaw = playerYaw;
        this.needleYaw = needleYaw;
        this.bearing = normalize(bearing);
        this.timestamp = System.currentTimeMillis();
    }

    public static double normalize(double angle) {
        angle %= 360.0;

        if (angle < 0) {
            angle += 360.0;
        }

        return angle;
    }

    public double getBearing() {
        return bearing;
    }

    public boolean isValid() {
        return !Double.isNaN(bearing)
                && !Double.isInfinite(bearing)
                && !Double.isNaN(playerX)
                && !Double.isNaN(playerZ);
    }
}
