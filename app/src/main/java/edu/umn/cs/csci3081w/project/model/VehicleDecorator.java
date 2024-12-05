package edu.umn.cs.csci3081w.project.model;

import java.util.List;

public abstract class VehicleDecorator extends Vehicle {
    protected Vehicle decoratedVehicle;

    public VehicleDecorator(Vehicle vehicle) {
        super(vehicle.getId(), vehicle.getLine(), vehicle.getCapacity(), vehicle.getSpeed(),
              vehicle.getPassengerLoader(), vehicle.getPassengerUnloader());
        this.decoratedVehicle = vehicle;
    }

    @Override
    public void move() {
        System.out.println("Decorator move() called for " + decoratedVehicle.getName());
        decoratedVehicle.move();
    }

    @Override
    public void update() {
        System.out.println("Decorator update() called for " + decoratedVehicle.getName());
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
}
