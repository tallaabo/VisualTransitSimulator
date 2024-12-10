package edu.umn.cs.csci3081w.project.model;

import java.awt.Color;

/**
 * Class to decorate a bus as a large bus.
 * This class extends the VehicleDecorator class and overrides the getColor() method
 * to return a specific color for a large bus.
 */
public class LargeBusDecorator extends VehicleDecorator {

    /*
     * Constructor for the LargeBusDecorator class.
     * @param vehicle The Vehicle object to be decorated
     */
    public LargeBusDecorator(Vehicle vehicle) {
        super(vehicle);
        // Initializing the color field to the default ElectricTrain color
        this.color = new Color(239, 130, 238, 255);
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