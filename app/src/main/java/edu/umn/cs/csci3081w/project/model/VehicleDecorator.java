package edu.umn.cs.csci3081w.project.model;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.io.PrintStream;
import java.util.List;

public abstract class VehicleDecorator extends Vehicle {
    protected Vehicle decoratedVehicle;
    //protected Color color;

    public VehicleDecorator(Vehicle vehicle) {
        super(vehicle.getId(), vehicle.getLine(), vehicle.getCapacity(), vehicle.getSpeed(),
              vehicle.getPassengerLoader(), vehicle.getPassengerUnloader());
        this.decoratedVehicle = vehicle;
        if (decoratedVehicle == null) {
            throw new IllegalArgumentException("VehicleDecorator cannot be null");
        }
        //this.color = vehicle.getColor();
    }

    // Transparency Logic
    public void setTransparent() {
        this.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 155);
    }

    public void resetTransparent() {
        this.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
    }

    @Override
    public void move() {
        decoratedVehicle.move();
    }

    @Override
    public void update() {
        decoratedVehicle.update();
    }

    @Override
    public int getCurrentCO2Emission() {
        return decoratedVehicle.getCurrentCO2Emission();
    }

    @Override
    public void report(PrintStream out) {
        decoratedVehicle.report(out);
    }

    @Override
    public int getId() {
        return decoratedVehicle.getId();
    }

    @Override
    public int getCapacity() {
        return decoratedVehicle.getCapacity();
    }

    @Override
    public double getSpeed() {
        return decoratedVehicle.getSpeed();
    }

    @Override
    public PassengerLoader getPassengerLoader() {
        return decoratedVehicle.getPassengerLoader();
    }

    @Override
    public PassengerUnloader getPassengerUnloader() {
        return decoratedVehicle.getPassengerUnloader();
    }

    @Override
    public List<Passenger> getPassengers() {
        return decoratedVehicle.getPassengers();
    }

    @Override
    public String getName() {
        return decoratedVehicle.getName();
    }

    @Override
    public Position getPosition() {
        return decoratedVehicle.getPosition();
    }

    @Override
    public boolean isTripComplete() {
        return decoratedVehicle.isTripComplete();
    }

    @Override
    public int loadPassenger(Passenger newPassenger) {
        return decoratedVehicle.loadPassenger(newPassenger);
    }

    @Override
    public Stop getNextStop() {
        return decoratedVehicle.getNextStop();
    }

    @Override
    public Line getLine() {
        return decoratedVehicle.getLine();
    }

    @Override
    public double getDistanceRemaining() {
        return decoratedVehicle.getDistanceRemaining();
    }

    @Override
    public boolean provideInfo() {
        return decoratedVehicle.provideInfo();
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
    public Color getColor() {
        return color;
    }
}
