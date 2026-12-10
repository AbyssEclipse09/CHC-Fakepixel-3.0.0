package com.fakepixel.chc;

import java.util.ArrayList;
import java.util.List;

public class CHCState {

    public static boolean hudEnabled = true;
    public static boolean beaconEnabled = true;

    public static CompassReading firstReading;
    public static CompassReading secondReading;

    public static Triangulation.Result target;

    public static final List<CompassReading> readings =
            new ArrayList<CompassReading>();

    public static void initialize() {
        reset();
    }

    public static void addReading(CompassReading reading) {
        if (reading == null || !reading.isValid()) {
            return;
        }

        readings.add(reading);

        if (readings.size() > 100) {
            readings.remove(0);
        }
    }

    public static void setFirst(CompassReading reading) {
        if (reading == null || !reading.isValid()) {
            return;
        }

        firstReading = reading;
        addReading(reading);
        updateTarget();
    }

    public static void setSecond(CompassReading reading) {
        if (reading == null || !reading.isValid()) {
            return;
        }

        secondReading = reading;
        addReading(reading);
        updateTarget();
    }

    public static void updateTarget() {
        target = Triangulation.calculate(
                firstReading,
                secondReading
        );
    }

    public static void reset() {
        firstReading = null;
        secondReading = null;
        target = null;
        readings.clear();
    }

    public static boolean hasTarget() {
        return target != null;
    }
}
