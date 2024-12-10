package edu.umn.cs.csci3081w.project.model;

/**
 * Abstract class representing a bus, which is a type of vehicle.
 * A bus is defined by an identifier, a route (line), capacity, and speed.
 * This class extends the {@link Vehicle} class and implements specific behaviors
 * for loading and unloading passengers.
 */
public abstract class Bus extends Vehicle {
  
  /**
   * String identifier for the type of vehicle, representing a bus.
   */
  public static final String BUS_VEHICLE = "BUS_VEHICLE";

  /**
   * Constructor for a bus.
   *
   * @param id       bus identifier
   * @param line     route of in/out bound
   * @param capacity capacity of bus
   * @param speed    speed of bus
   */
  public Bus(int id, Line line, int capacity, double speed) {
    super(id, line, capacity, speed, new PassengerLoader(), new PassengerUnloader());
  }
}
