package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;
import java.util.List;

public class ElectricTrainDecorator extends VehicleDecorator {
    private int red = 60;
    private int green = 179;
    private int blue = 113;
    private int alpha = 255; //default no transparency

    public ElectricTrainDecorator(Vehicle vehicle) {
        super(vehicle);
    }

    @Override
    public void setTransparent() {
        this.alpha = 155;
    }

    @Override
    public void resetTransparent() {
        this.alpha = 255;
    }

    @Override
    public void move() {
        decoratedVehicle.move();
    }

    @Override
    public void update() {
        // Handle transparency based on line issue
        if (decoratedVehicle.getLine().isIssueExist()) {
            setTransparent();
        } else {
            resetTransparent();
        }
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
    public int getCurrentCO2Emission() {
        return decoratedVehicle.getCurrentCO2Emission();
    }

    @Override
    public void report(PrintStream out) {
        decoratedVehicle.report(out);
    }

    @Override
    public String getName() {
        return decoratedVehicle.getName();
    }

    @Override
    public int loadPassenger(Passenger newPassenger) {
        return decoratedVehicle.loadPassenger(newPassenger);
    }

    @Override
    public List<Passenger> getPassengers() {
        return decoratedVehicle.getPassengers();
    }

    @Override
    public double getDistanceRemaining() {
        return decoratedVehicle.getDistanceRemaining();
    }

    @Override
    public Line getLine() {
        return decoratedVehicle.getLine();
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
