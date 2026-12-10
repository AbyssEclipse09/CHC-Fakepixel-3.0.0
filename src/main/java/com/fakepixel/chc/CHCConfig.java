package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;

public class CHCConfig {

    public static int hudX = 8;
    public static int hudY = 8;

    public static int beaconRed = 0;
    public static int beaconGreen = 220;
    public static int beaconBlue = 255;

    public static boolean hudEnabled = true;
    public static boolean beaconEnabled = true;

    public static void setHudPosition(int x, int y) {
        hudX = Math.max(0, x);
        hudY = Math.max(0, y);
    }

    public static void setBeaconColor(int red, int green, int blue) {
        beaconRed = MathHelper.clamp_int(red, 0, 255);
        beaconGreen = MathHelper.clamp_int(green, 0, 255);
        beaconBlue = MathHelper.clamp_int(blue, 0, 255);
    }

    public static void apply() {
        CHCState.hudEnabled = hudEnabled;
        CHCState.beaconEnabled = beaconEnabled;
    }
}
