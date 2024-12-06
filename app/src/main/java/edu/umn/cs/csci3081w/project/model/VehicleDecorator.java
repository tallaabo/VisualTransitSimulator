package edu.umn.cs.csci3081w.project.model;

import java.awt.Color; // Import the Color class
import java.io.PrintStream;
import java.util.List;

import com.google.gson.JsonObject;

public abstract class VehicleDecorator extends Vehicle {
    protected Vehicle decoratedVehicle;
    protected Color color; // Use Color to manage RGB and alpha

    public VehicleDecorator(Vehicle vehicle, int red, int green, int blue) {
        super(vehicle.getId(), vehicle.getLine(), vehicle.getCapacity(), vehicle.getSpeed(),
              vehicle.getPassengerLoader(), vehicle.getPassengerUnloader());
        this.decoratedVehicle = vehicle;
        if (decoratedVehicle == null) {
            throw new IllegalArgumentException("VehicleDecorator cannot be null");
          }
        this.color = new Color(red, green, blue, 255); // Default alpha is fully opaque
    }
    


    // Transparency Logic
    public void setTransparent() {
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 155);
    }

    public void resetTransparent() {
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
    }

    public Color getColor() {
        return color;
    }

    // Overridden Methods
    @Override
    public void move() {
        decoratedVehicle.move();
    }

    @Override
    public void update() {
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
    public Position getPosition() {
        return decoratedVehicle.getPosition();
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
    public List<Passenger> getPassengers() {
        return decoratedVehicle.getPassengers();
    }

    @Override
    public int loadPassenger(Passenger newPassenger) {
        return decoratedVehicle.loadPassenger(newPassenger);
    }

    @Override
    public JsonObject getTestOutput() {
        return decoratedVehicle.getTestOutput();
    }

    @Override
    public void setVehicleSubject(VehicleConcreteSubject vehicleConcreteSubject) {
        decoratedVehicle.setVehicleSubject(vehicleConcreteSubject);
    }

    @Override
    public void report(PrintStream out) {
        decoratedVehicle.report(out);
        out.println("Color: " + getColorDescription());
    }

    @Override
    public boolean provideInfo() {
        return decoratedVehicle.provideInfo();
    }

    @Override
    public String getName() {
        return decoratedVehicle.getName();
    }

    @Override
    public void setName(String name) {
      if (decoratedVehicle == null) {
        throw new IllegalStateException("decoratedVehicle is null in setName()");
      }
      decoratedVehicle.setName(name);
    }

    @Override
    public Line getLine() {
        return decoratedVehicle.getLine();
    }

    @Override
    public double getDistanceRemaining() {
        return decoratedVehicle.getDistanceRemaining();
    }

    // Utility method to get color description
    private String getColorDescription() {
        return String.format("RGB(%d, %d, %d), Alpha: %d",
            color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }
}
