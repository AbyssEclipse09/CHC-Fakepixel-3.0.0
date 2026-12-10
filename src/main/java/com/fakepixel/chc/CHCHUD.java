package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class CHCHUD {

    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent.Text event) {
        if (!CHCState.hudEnabled || mc.thePlayer == null
                || mc.theWorld == null) {
            return;
        }

        FontRenderer font = mc.fontRendererObj;

        int x = CHCConfig.hudX;
        int y = CHCConfig.hudY;
        int color = 0xFFFFFF;

        font.drawStringWithShadow("CHC Fakepixel 3.0.0", x, y, 0x00FFFF);
        y += 12;

        font.drawStringWithShadow(
                String.format("X: %.1f  Y: %.1f  Z: %.1f",
                        mc.thePlayer.posX,
                        mc.thePlayer.posY,
                        mc.thePlayer.posZ),
                x, y, color);
        y += 12;

        font.drawStringWithShadow(
                "Compass: " + (CompassDetector.isHoldingCompass()
                        ? "HELD" : "NOT HELD"),
                x, y, color);
        y += 12;

        font.drawStringWithShadow(
                "Needle: " + (CompassDetector.hasDetectedNeedleAngle()
                        ? String.format("%.1f",
                                CompassDetector.getDetectedNeedleAngle())
                        : "Not detected"),
                x, y, color);
        y += 12;

        drawReading(font, "First", CHCState.firstReading, x, y);
        y += 12;

        drawReading(font, "Second", CHCState.secondReading, x, y);
        y += 12;

        if (CHCState.target != null) {
            Triangulation.Result result = CHCState.target;

            font.drawStringWithShadow(
                    String.format("Target X: %.1f Z: %.1f",
                            result.x, result.z),
                    x, y, 0x00FFFF);
            y += 12;

            font.drawStringWithShadow(
                    String.format("Distance: %.1f blocks",
                            result.distance),
                    x, y, color);
        } else {
            font.drawStringWithShadow(
                    "Target: Waiting for valid readings",
                    x, y, 0xAAAAAA);
        }
    }

    private void drawReading(
            FontRenderer font,
            String name,
            CompassReading reading,
            int x,
            int y) {

        if (reading == null) {
            font.drawStringWithShadow(
                    name + ": Not set", x, y, 0xAAAAAA);
            return;
        }

        font.drawStringWithShadow(
                String.format("%s bearing: %.1f degrees",
                        name, reading.bearing),
                x, y, 0xFFFFFF);
    }
}
