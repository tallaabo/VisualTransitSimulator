package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class LargeBusDecorator extends VehicleDecorator {
    private int red = 239;
    private int green = 130;
    private int blue = 238;
    private int alpha = 255; //default no transparency

    public LargeBusDecorator(Vehicle vehicle) {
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
