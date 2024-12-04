package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class ElectricTrainDecorator extends VehicleDecorator {
    private int red = 60;
    private int green = 179;
    private int blue = 113;
    private int alpha = 255; //default no transparency

    public ElectricTrainDecorator(Vehicle vehicle) {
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
