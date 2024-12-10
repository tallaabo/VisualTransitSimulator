package edu.umn.cs.csci3081w.project.model;

import java.awt.Color;

/**
 * Decorator class for small bus.
 * This class extends the VehicleDecorator class and provides additional functionality
 * for handling the color of a small bus.
 */
public class SmallBusDecorator extends VehicleDecorator {

    /*
     * Constructor for the SmallBusDecorator class.
     * @param vehicle The Vehicle object to be decorated
     */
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