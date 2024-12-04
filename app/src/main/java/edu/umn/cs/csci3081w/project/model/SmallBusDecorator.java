package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class SmallBusDecorator extends VehicleDecorator {
    private int red = 122;
    private int green = 0;
    private int blue = 25;
    private int alpha = 255; //default no transparency

    public SmallBusDecorator(Vehicle vehicle) {
        super(vehicle);
    }
    public void setTransparent() {
        this.alpha = 155;
    }
    public void resetTransparent() {
        this.alpha = 255;
    }

    @Override
    public int getCurrentCO2Emission() {
        return decoratedVehicle.getCurrentCO2Emission();
    }

    @Override
    public void report(PrintStream out) {
        decoratedVehicle.report(out);
    }
}
