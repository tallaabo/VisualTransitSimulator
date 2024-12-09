package edu.umn.cs.csci3081w.project.model;

import java.awt.Color;

public class ElectricTrainDecorator extends VehicleDecorator {
    // protected Color color;
    
    public ElectricTrainDecorator(Vehicle vehicle) {
        super(vehicle);
        // Initialize the color field to the default ElectricTrain color
        this.color = new Color(60, 179, 113, 255); 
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
