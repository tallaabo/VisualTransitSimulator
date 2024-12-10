package edu.umn.cs.csci3081w.project.model;


public interface VehicleFactory {
  /**
   * Generates a new vehicle for the specified line based on the factory's vehicle type.
   * This method is responsible for:
   * 1. Creating a new vehicle instance if resources are available
   * 2. Assigning it to the specified line
   * 3. Configuring any vehicle-specific properties
   *
   * @param line the route line the vehicle will operate on
   * @return a new Vehicle instance if resources are available, null otherwise
   */
  public Vehicle generateVehicle(Line line);

  /**
   * Returns a vehicle to the storage facility when it is no longer in service.
   * This method:
   * 1. Verifies the vehicle is of the correct type for this factory
   * 2. Updates the storage facility's available vehicle count
   * 3. Makes the vehicle available for future generation
   *
   * @param vehicle the vehicle to be returned to the storage facility
   * throws IllegalArgumentException if the vehicle type doesn't match this factory
   */
  public void returnVehicle(Vehicle vehicle);
}
