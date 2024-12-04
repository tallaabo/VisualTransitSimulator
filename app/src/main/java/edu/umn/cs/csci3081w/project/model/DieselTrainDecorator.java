package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

public class DieselTrainDecorator extends VehicleDecorator {
    private int red = 255;
    private int green = 204;
    private int blue = 51;
    private int alpha = 255; //default no transparency

    public DieselTrainDecorator(Vehicle vehicle) {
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
