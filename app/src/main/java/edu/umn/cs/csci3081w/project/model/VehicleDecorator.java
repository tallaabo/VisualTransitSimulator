package edu.umn.cs.csci3081w.project.model;

import java.awt.Color; // Import the Color class
import java.io.PrintStream;
// import java.util.List;

// import com.google.gson.JsonObject;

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

    // // Overridden Methods
    // @Override
    // public void move() {
    //     decoratedVehicle.move();
    // }

    // @Override
    // public void update() {
    //     decoratedVehicle.update();
    // }

    // @Override
    // public boolean isTripComplete() {
    //     return decoratedVehicle.isTripComplete();
    // }

    // @Override
    // public Stop getNextStop() {
    //     return decoratedVehicle.getNextStop();
    // }

    // @Override
    // public Position getPosition() {
    //     return decoratedVehicle.getPosition();
    // }

    @Override
    public int getCurrentCO2Emission() {
        return decoratedVehicle.getCurrentCO2Emission();
    }

    // @Override
    // public List<Passenger> getPassengers() {
    //     return decoratedVehicle.getPassengers();
    // }

    // @Override
    // public int loadPassenger(Passenger newPassenger) {
    //     return decoratedVehicle.loadPassenger(newPassenger);
    // }

    // @Override
    // public JsonObject getTestOutput() {
    //     return decoratedVehicle.getTestOutput();
    // }

    // @Override
    // public void setVehicleSubject(VehicleConcreteSubject vehicleConcreteSubject) {
    //     decoratedVehicle.setVehicleSubject(vehicleConcreteSubject);
    // }

    @Override
    public void report(PrintStream out) {
        decoratedVehicle.report(out);
    }

    // @Override
    // public boolean provideInfo() {
    //     return decoratedVehicle.provideInfo();
    // }

    // @Override
    // public String getName() {
    //     return decoratedVehicle.getName();
    // }

    // @Override
    // public Line getLine() {
    //     return decoratedVehicle.getLine();
    // }

    // @Override
    // public double getDistanceRemaining() {
    //     return decoratedVehicle.getDistanceRemaining();
    // }

    // Utility method to get color description
    @Override
    public Color getColor() {
        return color;
    }
}
