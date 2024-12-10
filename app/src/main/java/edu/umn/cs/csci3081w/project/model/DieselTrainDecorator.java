package edu.umn.cs.csci3081w.project.model;

import java.awt.Color;

/**
 * A decorator class that adds diesel train-specific visual properties to a vehicle.
 * This decorator primarily handles the color scheme for diesel trains, including
 * transparency management. The default color for diesel trains is set to a yellow shade
 * (RGB: 255, 204, 51).
 *
 * Extends the VehicleDecorator class to maintain the decorator pattern structure
 * while adding diesel train-specific visual modifications.
 */
public class DieselTrainDecorator extends VehicleDecorator {
    
    /**
     * Constructs a new DieselTrainDecorator around the specified vehicle.
     * Initializes the diesel train's color to its default yellow shade
     * (RGB: 255, 204, 51, alpha: 255).
     *
     * @param vehicle the base vehicle to be decorated with diesel train properties
     */
    public DieselTrainDecorator(Vehicle vehicle) {
        super(vehicle);
        // Initializing the color field to the default ElectricTrain color
        this.color = new Color(255, 204, 51, 255); 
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