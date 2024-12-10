package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

/**
 * Represents an electric train in the transit system. Electric trains are
 * environmentally friendly vehicles that produce zero direct CO2 emissions.
 * They operate on fixed routes with a standard speed and passenger capacity.
 *
 * This class extends the Train class and implements specific behavior
 * for electric-powered train operations.
 */
public class ElectricTrain extends Train {

  /**
     * Constant string identifier used to classify this vehicle as an electric train.
     * This identifier is used in vehicle type checking and reporting.
     */
  public static final String ELECTRIC_TRAIN_VEHICLE = "ELECTRIC_TRAIN_VEHICLE";

  /**
   * The default speed of an electric train, measured in distance units per time unit.
   * This constant defines the standard operational speed for all electric trains.
   */
  public static final double SPEED = 1;

  /**
   * The maximum passenger capacity of an electric train.
   * Represents the total number of passengers that can be transported simultaneously.
   */
  public static final int CAPACITY = 120;

  /**
   * Constructor for a train.
   *
   * @param id       train identifier
   * @param line     route of in/out bound
   * @param capacity capacity of the train
   * @param speed    speed of the train
   */
  public ElectricTrain(int id, Line line, int capacity, double speed) {
    super(id, line, capacity, speed);
  }

  /**
   * Report statistics for the train.
   *
   * @param out stream for printing
   */
  public void report(PrintStream out) {
    out.println("####Electric Train Info Start####");
    out.println("ID: " + getId());
    out.println("Name: " + getName());
    out.println("Speed: " + getSpeed());
    out.println("Capacity: " + getCapacity());
    out.println("Position: " + (getPosition().getLatitude() + "," + getPosition().getLongitude()));
    out.println("Distance to next stop: " + getDistanceRemaining());
    out.println("****Passengers Info Start****");
    out.println("Num of passengers: " + getPassengers().size());
    for (Passenger pass : getPassengers()) {
      pass.report(out);
    }
    out.println("****Passengers Info End****");
    out.println("####Electric Train Info End####");
  }

  /**
   * co2 consumption for an electric train.
   *
   * @return The current co2 consumption value
   */
  public int getCurrentCO2Emission() {
    return 0;
  }
}
