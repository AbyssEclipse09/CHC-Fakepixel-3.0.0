
package com.fakepixel.chc;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

public class CHCPanel extends GuiScreen {

    private static final int HUD_BUTTON = 1;
    private static final int BEACON_BUTTON = 2;
    private static final int RESET_BUTTON = 3;
    private static final int SAVE_BUTTON = 4;
    private static final int LOAD_BUTTON = 5;
    private static final int CLOSE_BUTTON = 6;

    @Override
    public void initGui() {
        buttonList.clear();

        int center = width / 2;
        int top = height / 2 - 45;

        buttonList.add(new GuiButton(
                HUD_BUTTON, center - 100, top,
                200, 20, getHudText()
        ));

        buttonList.add(new GuiButton(
                BEACON_BUTTON, center - 100, top + 25,
                200, 20, getBeaconText()
        ));

        buttonList.add(new GuiButton(
                RESET_BUTTON, center - 100, top + 50,
                200, 20, "Reset observations"
        ));

        buttonList.add(new GuiButton(
                SAVE_BUTTON, center - 100, top + 75,
                95, 20, "Save"
        ));

        buttonList.add(new GuiButton(
                LOAD_BUTTON, center + 5, top + 75,
                95, 20, "Load"
        ));

        buttonList.add(new GuiButton(
                CLOSE_BUTTON, center - 100, top + 105,
                200, 20, "Close"
        ));
    }

    private String getHudText() {
        return "HUD: " + (CHCState.hudEnabled ? "ON" : "OFF");
    }

    private String getBeaconText() {
        return "Beacon: " + (CHCState.beaconEnabled ? "ON" : "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton button)
            throws IOException {

        switch (button.id) {
            case HUD_BUTTON:
                CHCState.hudEnabled = !CHCState.hudEnabled;
                CHCConfig.hudEnabled = CHCState.hudEnabled;
                button.displayString = getHudText();
                CHCStorage.save();
                break;

            case BEACON_BUTTON:
                CHCState.beaconEnabled = !CHCState.beaconEnabled;
                CHCConfig.beaconEnabled = CHCState.beaconEnabled;
                button.displayString = getBeaconText();
                CHCStorage.save();
                break;

            case RESET_BUTTON:
                CHCState.reset();
                CHCStorage.save();
                break;

            case SAVE_BUTTON:
                CHCStorage.save();
                break;

            case LOAD_BUTTON:
                CHCStorage.load();
                initGui();
                break;

            case CLOSE_BUTTON:
                mc.displayGuiScreen(null);
                break;
        }
    }

    @Override
    public void drawScreen(
            int mouseX,
            int mouseY,
            float partialTicks) {

        drawDefaultBackground();

        int center = width / 2;

        drawCenteredString(
                fontRendererObj,
                "CHC FAKEPIXEL 3.0.0",
                center,
                height / 2 - 115,
                0x00FFFF
        );

        drawCenteredString(
                fontRendererObj,
                "Compass Helper and Triangulation",
                center,
                height / 2 - 101,
                0xFFFFFF
        );

        drawCenteredString(
                fontRendererObj,
                "Player: " + (mc.thePlayer == null
                        ? "Not available"
                        : String.format("X %.1f  Z %.1f",
                        mc.thePlayer.posX, mc.thePlayer.posZ)),
                center,
                height / 2 - 82,
                0xAAAAAA
        );

        drawCenteredString(
                fontRendererObj,
                "First observation: "
                        + (CHCState.firstReading == null
                        ? "Not saved" : "Saved"),
                center,
                height / 2 - 65,
                0xFFFFFF
        );

        drawCenteredString(
                fontRendererObj,
                "Second observation: "
                        + (CHCState.secondReading == null
                        ? "Not saved" : "Saved"),
                center,
                height / 2 - 53,
                0xFFFFFF
        );

        super.drawScreen(mouseX, mouseY, partialTicks);

        if (CHCState.target != null) {
            drawCenteredString(
                    fontRendererObj,
                    String.format("Target: X %.1f  Z %.1f",
                            CHCState.target.x,
                            CHCState.target.z),
                    center,
                    height / 2 + 145,
                    0x00FFFF
            );
        } else {
            drawCenteredString(
                    fontRendererObj,
                    "Target: Waiting for observations",
                    center,
                    height / 2 + 145,
                    0xAAAAAA
            );
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
