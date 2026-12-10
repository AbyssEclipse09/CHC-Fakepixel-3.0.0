
package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;

public class CompassDetector {

    private static final Minecraft mc =
            Minecraft.getMinecraft();

    private static float lastNeedleAngle = Float.NaN;

    private CompassDetector() {
    }

    public static boolean isHoldingCompass() {
        if (mc.thePlayer == null) {
            return false;
        }

        ItemStack held = mc.thePlayer.getHeldItem();

        return held != null
                && held.getItem() == Items.compass;
    }

    public static float getPlayerYaw() {
        if (mc.thePlayer == null) {
            return 0.0F;
        }

        return MathHelper.wrapAngleTo180_float(
                mc.thePlayer.rotationYaw
        );
    }

    public static void setDetectedNeedleAngle(float angle) {
        if (Float.isNaN(angle)
                || Float.isInfinite(angle)) {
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
