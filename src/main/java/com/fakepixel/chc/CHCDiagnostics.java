package com.fakepixel.chc;

import net.minecraft.client.Minecraft;

public class CHCDiagnostics {

    private CHCDiagnostics() {
    }

    public static String getStatus() {
        Minecraft mc = Minecraft.getMinecraft();

        StringBuilder status = new StringBuilder();

        status.append("CHC Fakepixel 3.0.0");
        status.append("\nMinecraft: 1.8.9");
        status.append("\nPlayer: ");

        if (mc.thePlayer == null) {
            status.append("Not available");
        } else {
            status.append("Connected");
            status.append("\nX: ").append(
                    String.format("%.1f", mc.thePlayer.posX)
            );
            status.append("\nZ: ").append(
                    String.format("%.1f", mc.thePlayer.posZ)
            );
        }

        status.append("\nHUD: ")
                .append(CHCState.hudEnabled ? "ON" : "OFF");

        status.append("\nBeacon: ")
                .append(CHCState.beaconEnabled ? "ON" : "OFF");

        status.append("\nCompass: ")
                .append(CompassDetector.isHoldingCompass()
                        ? "HELD" : "NOT HELD");

        status.append("\nNeedle detection: ")
                .append(CompassDetector.hasDetectedNeedleAngle()
                        ? "AVAILABLE" : "NOT VERIFIED");

        status.append("\nFirst reading: ")
                .append(CHCState.firstReading == null
                        ? "MISSING" : "SAVED");

        status.append("\nSecond reading: ")
                .append(CHCState.secondReading == null
                        ? "MISSING" : "SAVED");

        status.append("\nTriangulation: ")
                .append(CHCState.hasTarget()
                        ? "AVAILABLE" : "WAITING");

        return status.toString();
    }
}
