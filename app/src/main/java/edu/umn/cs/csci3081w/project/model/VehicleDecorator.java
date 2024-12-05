package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;
import java.util.List;

import com.google.gson.JsonObject;

public abstract class VehicleDecorator extends Vehicle {
    protected Vehicle decoratedVehicle;
    protected int alpha = 255; // Default to fully opaque

    public VehicleDecorator(Vehicle vehicle) {
        super(vehicle.getId(), vehicle.getLine(), vehicle.getCapacity(), vehicle.getSpeed(),
              vehicle.getPassengerLoader(), vehicle.getPassengerUnloader());
        if (vehicle == null) {
            System.out.println("no vehicle");
        }
        this.decoratedVehicle = vehicle;
    }

    // Transparency Logic
    public void setTransparent() {
        alpha = 155;
    }

    public void resetTransparent() {
        alpha = 255;
    }

    public int getAlpha() {
        return alpha;
    }

    // Overridden Methods
    @Override
    public void move() {
        decoratedVehicle.move();
    }

    @Override
    public void update() {
        if (decoratedVehicle.getLine().isIssueExist()) {
            setTransparent();
        } else {
            resetTransparent();
        }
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
}
