package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;

import java.util.List;

public class CHCCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "chc";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/chc help";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public void processCommand(
            ICommandSender sender,
            String[] args) {

        Minecraft mc = Minecraft.getMinecraft();

        if (args.length == 0) {
            mc.addScheduledTask(new Runnable() {
                @Override
                public void run() {
                    mc.displayGuiScreen(new CHCPanel());
                }
            });
            return;
        }

        String action = args[0].toLowerCase();

        if ("help".equals(action)) {
            send(sender, "CHC Fakepixel 3.0.0 commands:");
            send(sender, "/chc - Open the control panel");
            send(sender, "/chc 1 - Save first observation");
            send(sender, "/chc 2 - Save second observation");
            send(sender, "/chc reset - Clear observations");
            send(sender, "/chc hud - Toggle HUD");
            send(sender, "/chc beacon - Toggle beacon");
            send(sender, "/chc save - Save settings");
            send(sender, "/chc load - Load settings");
            send(sender, "/chc status - Diagnostics");
            send(sender, "/chc1 and /chc2 - Observation aliases");
            return;
        }

        if ("1".equals(action) || "2".equals(action)) {
            saveObservation("1".equals(action));
            return;
        }

        if ("reset".equals(action)) {
            CHCState.reset();
            send(sender, "Observations reset.");
            return;
        }

        if ("hud".equals(action)) {
            CHCState.hudEnabled = !CHCState.hudEnabled;
            CHCConfig.hudEnabled = CHCState.hudEnabled;
            CHCStorage.save();
            send(sender, "HUD: "
                    + (CHCState.hudEnabled ? "ON" : "OFF"));
            return;
        }

        if ("beacon".equals(action)) {
            CHCState.beaconEnabled = !CHCState.beaconEnabled;
            CHCConfig.beaconEnabled = CHCState.beaconEnabled;
            CHCStorage.save();
            send(sender, "Beacon: "
                    + (CHCState.beaconEnabled ? "ON" : "OFF"));
            return;
        }

        if ("save".equals(action)) {
            CHCStorage.save();
            send(sender, "CHC settings saved.");
            return;
        }

        if ("load".equals(action)) {
            CHCStorage.load();
            send(sender, "CHC settings loaded.");
            return;
        }

        if ("status".equals(action)) {
            send(sender, CHCDiagnostics.getStatus());
            return;
        }

        send(sender, "Unknown option. Use /chc help");
    }

    private void saveObservation(boolean first) {
        Minecraft mc = Minecraft.getMinecraft();

        if (mc.thePlayer == null) {
            return;
        }

        if (!CompassDetector.hasDetectedNeedleAngle()) {
            mc.thePlayer.addChatMessage(
                    new net.minecraft.util.ChatComponentText(
                            "CHC: No verified compass needle angle yet."
                    )
            );
            return;
        }

        float playerYaw = CompassDetector.getPlayerYaw();
        float needleYaw = CompassDetector.getDetectedNeedleAngle();

        double bearing = CompassReading.normalize(
                playerYaw + needleYaw
        );

        CompassReading reading = new CompassReading(
                mc.thePlayer.posX,
                mc.thePlayer.posZ,
                playerYaw,
                needleYaw,
                bearing
        );

        if (first) {
            CHCState.setFirst(reading);
        } else {
            CHCState.setSecond(reading);
        }

        CHCStorage.save();

        mc.thePlayer.addChatMessage(
                new net.minecraft.util.ChatComponentText(
                        "CHC: " + (first ? "First" : "Second")
                                + " observation saved. Bearing: "
                                + String.format("%.1f", bearing)
                )
        );
    }

    private void send(ICommandSender sender, String message) {
        sender.addChatMessage(
                new net.minecraft.util.ChatComponentText(message)
        );
    }

    @Override
    public List<String> addTabCompletionOptions(
            ICommandSender sender,
            String[] args,
            BlockPos pos) {

        if (args.length == 1) {
            return getListOfStringsMatchingLastWord(
                    args,
                    "help", "1", "2", "reset",
                    "hud", "beacon", "save",
                    "load", "status"
            );
        }

        return null;
    }
}
