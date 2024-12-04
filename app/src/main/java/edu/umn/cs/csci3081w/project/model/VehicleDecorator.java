package edu.umn.cs.csci3081w.project.model;

public abstract class VehicleDecorator extends Vehicle {
    protected Vehicle decoratedVehicle;

    public VehicleDecorator(Vehicle vehicle) {
        super(vehicle.getId(), vehicle.getLine(), vehicle.getCapacity(), vehicle.getSpeed(), 
        vehicle.getPassengerLoader(), vehicle.getPassengerUnloader());
        this.decoratedVehicle = vehicle;
    }
    @Override
    public void move() {
        decoratedVehicle.move();
    }

    @Override
    public void update() {
        decoratedVehicle.update();
    }
}