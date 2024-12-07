package edu.umn.cs.csci3081w.project.model;

import java.awt.Color;

public class DieselTrainDecorator extends VehicleDecorator {

    public DieselTrainDecorator(Vehicle vehicle) {
        super(vehicle);
        // Initialize the color field to the default ElectricTrain color
        this.color = new Color(255, 204, 51, 255); 
    }

    @Override
    public void setTransparent() {
        if (color == null) {
            throw new IllegalStateException("Color is null in setTransparent()");
        }
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 155); // Set transparency
    }

    @Override
    public void resetTransparent() {
        if (color == null) {
            throw new IllegalStateException("Color is null in resetTransparent()");
        }
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255); // Reset transparency
    }

    @Override
    public Color getColor() {
        return color; // Return the field instead of creating a new object
    }
}