package edu.umn.cs.csci3081w.project.model;

import java.awt.Color; // Importing the Color class
import java.io.PrintStream;

public abstract class VehicleDecorator extends Vehicle {
    protected Vehicle decoratedVehicle;
    protected Color color; // Using Color to manage RGB and alpha

    public VehicleDecorator(Vehicle vehicle) {
        super(vehicle.getId(), vehicle.getLine(), vehicle.getCapacity(), vehicle.getSpeed(),
              vehicle.getPassengerLoader(), vehicle.getPassengerUnloader());
        this.decoratedVehicle = vehicle;
        if (decoratedVehicle == null) {
            throw new IllegalArgumentException("VehicleDecorator cannot be null");
          }
    }
    
    // Transparency Logic
    public void setTransparent() {
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 155);
    }

    public void resetTransparent() {
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
    }

    @Override
    public int getCurrentCO2Emission() {
        return decoratedVehicle.getCurrentCO2Emission();
    }

    @Override
    public void report(PrintStream out) {
        decoratedVehicle.report(out);
    }

    // Utility method to get color description
    @Override
    public Color getColor() {
        return color;
    }
}
