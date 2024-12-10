package edu.umn.cs.csci3081w.project.model;

import java.awt.Color;

public class SmallBusDecorator extends VehicleDecorator {

    public SmallBusDecorator(Vehicle vehicle) {
        super(vehicle);
        // Initializing the color field to the default ElectricTrain color
        this.color = new Color(122, 0, 25, 255); 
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
    public Color getColor() {
        return color; // Returning the field instead of creating a new object
    }
}