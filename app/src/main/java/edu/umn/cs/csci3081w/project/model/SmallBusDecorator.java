package edu.umn.cs.csci3081w.project.model;

import java.awt.Color;
import java.io.PrintStream;
import java.util.List;

public class SmallBusDecorator extends VehicleDecorator {
    public SmallBusDecorator(Vehicle vehicle) {
        super(vehicle, 122, 0, 25); // Maroon color
        if (vehicle == null) {
            throw new IllegalArgumentException("Base vehicle for SmallBusDecorator cannot be null");
        }
    }


    @Override
    public void setTransparent() {
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 155); // Set transparency
    }

    @Override
    public void resetTransparent() {
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255); // Reset transparency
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
    public void setName(String name) {
      if (decoratedVehicle == null) {
        throw new IllegalStateException("decoratedVehicle is null in setName()");
      }
      decoratedVehicle.setName(name);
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
        out.println("Color: " + getColorDescription());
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

    private String getColorDescription() {
        return String.format("RGB(%d, %d, %d), Alpha: %d",
            color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }
}
