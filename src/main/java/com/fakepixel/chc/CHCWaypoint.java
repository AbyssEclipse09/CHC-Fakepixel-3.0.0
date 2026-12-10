package com.fakepixel.chc;

public class CHCWaypoint {

    private String name;
    private double x;
    private double z;

    public CHCWaypoint(String name, double x, double z) {
        this.name = name;
        this.x = x;
        this.z = z;
    }

    public String getName() {
        return name;
    }

    public double getX() {
        return x;
    }

    public double getZ() {
        return z;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(double x, double z) {
        this.x = x;
        this.z = z;
    }
}
