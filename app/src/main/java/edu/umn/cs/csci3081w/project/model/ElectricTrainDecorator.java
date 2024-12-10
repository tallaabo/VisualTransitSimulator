package edu.umn.cs.csci3081w.project.model;

import java.awt.Color;

/**
 * A decorator class that adds electric train-specific visual properties to a vehicle.
 * This decorator primarily handles the color scheme for electric trains, including
 * transparency management. The default color for electric trains is set to a medium
 * sea green shade (RGB: 60, 179, 113).
 *
 * Extends the VehicleDecorator class to maintain the decorator pattern structure
 * while adding electric train-specific visual modifications.
 */
public class ElectricTrainDecorator extends VehicleDecorator {
    
    /**
     * Constructs a new ElectricTrainDecorator around the specified vehicle.
     * Initializes the electric train's color to its default medium sea green shade
     * (RGB: 60, 179, 113, alpha: 255).
     *
     * @param vehicle the base vehicle to be decorated with electric train properties
     */
    public ElectricTrainDecorator(Vehicle vehicle) {
        super(vehicle);
        // Initializing the color field to the default ElectricTrain color
        this.color = new Color(60, 179, 113, 255); 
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
