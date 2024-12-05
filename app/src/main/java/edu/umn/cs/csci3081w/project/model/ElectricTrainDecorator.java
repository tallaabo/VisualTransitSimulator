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
    public void move() {
        decoratedVehicle.move();
    }

    @Override
    public void update() {
        decoratedVehicle.update();
    }

    @Override
    public boolean isTripComplete() {
        return decoratedVehicle.isTripComplete();
    }

    @Override
    public Stop getNextStop() {
        return decoratedVehicle.getNextStop();
    }

    @Override
    public boolean provideInfo() {
        return decoratedVehicle.provideInfo();
    }

    @Override
    public void setPosition(Position position) {
        decoratedVehicle.setPosition(position);
    }

    @Override
    public void report(PrintStream out) {
        decoratedVehicle.report(out);
        out.println("Color: RGB(" + red + ", " + green + ", " + blue + "), Alpha: " + alpha);
    }

    public int getRed() {
        return red;
    }

    public int getGreen() {
        return green;
    }

    public int getBlue() {
        return blue;
    }

    public int getAlpha() {
        return alpha;
    }
}
