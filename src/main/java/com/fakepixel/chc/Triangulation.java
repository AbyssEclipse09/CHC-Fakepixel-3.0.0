package com.fakepixel.chc;

public class Triangulation {

    public static class Result {
        public final double x;
        public final double z;
        public final double crossingAngle;
        public final double distance;

        public Result(double x, double z, double crossingAngle,
                      double distance) {
            this.x = x;
            this.z = z;
            this.crossingAngle = crossingAngle;
            this.distance = distance;
        }
    }

    public static Result calculate(
            CompassReading first,
            CompassReading second) {

        if (first == null || second == null
                || !first.isValid() || !second.isValid()) {
            return null;
        }

        double angle1 = Math.toRadians(first.bearing);
        double angle2 = Math.toRadians(second.bearing);

        // Minecraft coordinates: X east/west, Z south/north.
        double dx1 = -Math.sin(angle1);
        double dz1 = Math.cos(angle1);

        double dx2 = -Math.sin(angle2);
        double dz2 = Math.cos(angle2);

        double cross = dx1 * dz2 - dz1 * dx2;

        if (Math.abs(cross) < 0.01) {
            return null;
        }

        double px = second.playerX - first.playerX;
        double pz = second.playerZ - first.playerZ;

        double t = (px * dz2 - pz * dx2) / cross;
        double u = (px * dz1 - pz * dx1) / cross;

        if (t <= 0 || u <= 0) {
            return null;
        }

        double targetX = first.playerX + t * dx1;
        double targetZ = first.playerZ + t * dz1;

        double crossing = Math.toDegrees(
                Math.acos(Math.max(-1.0, Math.min(1.0,
                        dx1 * dx2 + dz1 * dz2)))
        );

        double distance = Math.sqrt(
                Math.pow(targetX - first.playerX, 2)
                + Math.pow(targetZ - first.playerZ, 2)
        );

        return new Result(
                targetX,
                targetZ,
                crossing,
                distance
        );
    }
}
