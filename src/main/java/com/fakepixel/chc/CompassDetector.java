package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemCompass;
import net.minecraft.util.MathHelper;

public class CompassDetector {

    private static final Minecraft mc = Minecraft.getMinecraft();

    private static float lastNeedleAngle = Float.NaN;

    private CompassDetector() {
    }

    /**
     * Checks whether the player is holding a compass.
     */
    public static boolean isHoldingCompass() {
        if (mc.thePlayer == null) {
            return false;
        }

        ItemStack held = mc.thePlayer.getHeldItem();

        return held != null && held.getItem() instanceof ItemCompass;
    }

    /**
     * Returns the player's current yaw.
     */
    public static float getPlayerYaw() {
        if (mc.thePlayer == null) {
            return 0.0F;
        }

        return MathHelper.wrapAngleTo180_float(
                mc.thePlayer.rotationYaw
        );
    }

    /**
     * Records a needle angle supplied by a verified detector.
     *
     * This method deliberately does not invent a needle angle:
     * Forge 1.8.9 does not expose the rendered compass needle
     * as a simple ItemStack property.
     */
    public static void setDetectedNeedleAngle(float angle) {
        if (Float.isNaN(angle) || Float.isInfinite(angle)) {
            return;
        }

        lastNeedleAngle = angle;
    }

    public static boolean hasDetectedNeedleAngle() {
        return !Float.isNaN(lastNeedleAngle);
    }

    public static float getDetectedNeedleAngle() {
        return lastNeedleAngle;
    }

    public static void clearDetection() {
        lastNeedleAngle = Float.NaN;
    }
}
