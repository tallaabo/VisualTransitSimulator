package edu.umn.cs.csci3081w.project.model;

/**
   * Returns the storage facility object that maintains the inventory of
   * available vehicles (small buses, large buses, electric trains, and diesel trains)
   * as defined in the configuration file.
   *
   * returns StorageFacility object containing vehicle inventory information,
   *         or null if no storage facility was defined in the configuration
   */
public class Counter {

  private int routeIdCounter = 10;
  private int stopIdCounter = 100;
  private int smallBusIdCounter = 1000;
  private int largeBusIdCounter = 2000;
  private int electricTrainIdCounter = 3000;
  private int dieselTrainIdCounter = 4000;
  private int lineIdCounter = 10000;

  /**
   * Initializes a new Counter instance with predefined starting values for each
   * counter type:
   * - Routes start from 10
   * - Stops start from 100
   * - Small buses start from 1000
   * - Large buses start from 2000
   * - Electric trains start from 3000
   * - Diesel trains start from 4000
   * - Lines start from 10000
   */
  public Counter() {

  }

  /**
   * Gets the current route ID and increments the counter for the next request.
   *
   * @return an integer representing a unique route ID starting from 10
   */
  public int getRouteIdCounterAndIncrement() {
    return routeIdCounter++;
  }

  /**
   * Gets the current stop ID and increments the counter for the next request.
   *
   * @return an integer representing a unique stop ID starting from 100
   */
  public int getStopIdCounterAndIncrement() {
    return stopIdCounter++;
  }

  /**
   * Gets the current small bus ID and increments the counter for the next request.
   *
   * @return an integer representing a unique small bus ID starting from 1000
   */
  public int getSmallBusIdCounterAndIncrement() {
    return smallBusIdCounter++;
  }

  /**
   * Gets the current large bus ID and increments the counter for the next request.
   *
   * @return an integer representing a unique large bus ID starting from 2000
   */
  public int getLargeBusIdCounterAndIncrement() {
    return largeBusIdCounter++;
  }

  /**
   * Gets the current electric train ID and increments the counter for the next request.
   *
   * @return an integer representing a unique electric train ID starting from 3000
   */
  public int getElectricTrainIdCounterAndIncrement() {
    return electricTrainIdCounter++;
  }

  /**
   * Gets the current diesel train ID and increments the counter for the next request.
   *
   * @return an integer representing a unique diesel train ID starting from 4000
   */
  public int getDieselTrainIdCounterAndIncrement() {
    return dieselTrainIdCounter++;
  }

  /**
   * Gets the current line ID and increments the counter for the next request.
   *
   * returns an integer representing a unique line ID starting from 10000
   */
  public int getLineIdCounterAndIncrement() {
    return lineIdCounter++;
  }

}
