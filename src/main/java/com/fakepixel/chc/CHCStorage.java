package com.fakepixel.chc;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import net.minecraft.client.Minecraft;

public class CHCStorage {

    private static File getFile() {
        File folder = new File(
                Minecraft.getMinecraft().mcDataDir,
                "config"
        );

        if (!folder.exists()) {
            folder.mkdirs();
        }

        return new File(folder, "chc-fakepixel-data.txt");
    }

    public static void save() {
        File file = getFile();

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(file))) {

            writer.write("HUD=" + CHCConfig.hudEnabled);
            writer.newLine();

            writer.write("BEACON=" + CHCConfig.beaconEnabled);
            writer.newLine();

            writer.write("HUD_X=" + CHCConfig.hudX);
            writer.newLine();

            writer.write("HUD_Y=" + CHCConfig.hudY);
            writer.newLine();

            writer.write("COLOR="
                    + CHCConfig.beaconRed + ","
                    + CHCConfig.beaconGreen + ","
                    + CHCConfig.beaconBlue);
            writer.newLine();

            writeReading(writer, "FIRST", CHCState.firstReading);
            writeReading(writer, "SECOND", CHCState.secondReading);

        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    private static void writeReading(
            BufferedWriter writer,
            String key,
            CompassReading reading) throws IOException {

        if (reading == null) {
            writer.write(key + "=NONE");
        } else {
            writer.write(key + "="
                    + reading.playerX + ","
                    + reading.playerZ + ","
                    + reading.playerYaw + ","
                    + reading.needleYaw + ","
                    + reading.bearing);
        }

        writer.newLine();
    }

    public static void load() {
        File file = getFile();

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=", 2);

                if (parts.length != 2) {
                    continue;
                }

                String key = parts[0];
                String value = parts[1];

                try {
                    if ("HUD".equals(key)) {
                        CHCConfig.hudEnabled =
                                Boolean.parseBoolean(value);
                    } else if ("BEACON".equals(key)) {
                        CHCConfig.beaconEnabled =
                                Boolean.parseBoolean(value);
                    } else if ("HUD_X".equals(key)) {
                        CHCConfig.hudX = Integer.parseInt(value);
                    } else if ("HUD_Y".equals(key)) {
                        CHCConfig.hudY = Integer.parseInt(value);
                    } else if ("COLOR".equals(key)) {
                        loadColor(value);
                    } else if ("FIRST".equals(key)) {
                        CHCState.firstReading =
                                parseReading(value);
                    } else if ("SECOND".equals(key)) {
                        CHCState.secondReading =
                                parseReading(value);
                    }
                } catch (RuntimeException exception) {
                    exception.printStackTrace();
                }
            }

            CHCConfig.apply();
            CHCState.updateTarget();

        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    private static void loadColor(String value) {
        String[] rgb = value.split(",");

        if (rgb.length != 3) {
            return;
        }

        CHCConfig.setBeaconColor(
                Integer.parseInt(rgb[0]),
                Integer.parseInt(rgb[1]),
                Integer.parseInt(rgb[2])
        );
    }

    private static CompassReading parseReading(String value) {
        if ("NONE".equals(value)) {
            return null;
        }

        String[] data = value.split(",");

        if (data.length != 5) {
            return null;
        }

        return new CompassReading(
                Double.parseDouble(data[0]),
                Double.parseDouble(data[1]),
                Float.parseFloat(data[2]),
                Float.parseFloat(data[3]),
                Double.parseDouble(data[4])
        );
    }

    private CHCStorage() {
    }
}
