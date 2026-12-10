
package com.fakepixel.chc;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;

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
    public void processCommand(ICommandSender sender, String[] args) {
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
            send(sender, "CHC commands:");
            send(sender, "/chc - Open panel");
            send(sender, "/chc status - Diagnostics");
            send(sender, "/chc 1 or /chc 2 - Save detected observations");
            send(sender, "/tb1 <bearing> - Manual first bearing");
            send(sender, "/tb2 <bearing> - Manual second bearing");
            send(sender, "/chc reset - Reset observations");
            return;
        }

        if ("status".equals(action)) {
            send(sender, CHCDiagnostics.getStatus());
            return;
        }

        if ("reset".equals(action)) {
            CHCState.reset();
            CHCStorage.save();
            send(sender, "Observations reset.");
            return;
        }

        if ("1".equals(action) || "2".equals(action)) {
            saveDetectedObservation("1".equals(action));
            return;
        }

        send(sender, "Unknown option. Use /chc help");
    }

    private void saveDetectedObservation(boolean first) {
        Minecraft mc = Minecraft.getMinecraft();

        if (mc.thePlayer == null) {
            return;
        }

        if (!CompassDetector.hasDetectedNeedleAngle()) {
            send(mc.thePlayer, "No detected compass angle. Use /tb1 or /tb2 with a manual bearing.");
            return;
        }

        float yaw = CompassDetector.getPlayerYaw();
        float needle = CompassDetector.getDetectedNeedleAngle();

        double bearing = CompassReading.normalize(yaw + needle);

        saveReading(first, bearing);
    }

    public static void saveReading(boolean first, double bearing) {
        Minecraft mc = Minecraft.getMinecraft();

        if (mc.thePlayer == null) {
            return;
        }

        CompassReading reading = new CompassReading(
                mc.thePlayer.posX,
                mc.thePlayer.posZ,
                mc.thePlayer.rotationYaw,
                (float) bearing,
                bearing
        );

        if (first) {
            CHCState.setFirst(reading);
        } else {
            CHCState.setSecond(reading);
        }

        CHCStorage.save();

        mc.thePlayer.addChatMessage(new ChatComponentText(
                "CHC: " + (first ? "First" : "Second")
                        + " bearing saved: "
                        + String.format("%.1f", bearing)
        ));
    }

    private void send(ICommandSender sender, String message) {
        sender.addChatMessage(new ChatComponentText(message));
    }

    @Override
    public List<String> addTabCompletionOptions(
            ICommandSender sender,
            String[] args,
            BlockPos pos) {

        if (args.length == 1) {
            return getListOfStringsMatchingLastWord(
                    args, "help", "1", "2", "reset", "status"
            );
        }

        return null;
    }
}
