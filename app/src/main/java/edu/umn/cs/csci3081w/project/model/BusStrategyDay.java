package edu.umn.cs.csci3081w.project.model;

/**
 * A bus generation strategy implementation for daytime operations that determines
 * which type of bus to generate based on a cyclic pattern.
 * 
 * This strategy follows a specific pattern of generating two large buses followed by
 * one small bus, repeating this sequence throughout the day. The pattern only proceeds
 * when buses are successfully generated, maintaining the intended ratio of large to
 * small buses (2:1) during daytime operations.
 *
 * Implements the GenerationStrategy interface to provide a consistent way of
 * determining bus types based on availability in the storage facility.
 */
public class BusStrategyDay implements GenerationStrategy {
  private int counter;

  /**
 * Creates a new BusStrategyDay instance with an initialized counter.
 * This strategy alternates between generating large and small buses
 * in a pattern of two large buses followed by one small bus during daytime operations.
 */
  public BusStrategyDay() {
    this.counter = 0;
  }

  @Override
  public String getTypeOfVehicle(StorageFacility storageFacility) {
    String typeOfVehicle = null;
    if (counter < 2) {
      if (storageFacility.getLargeBusesNum() > 0) {
        typeOfVehicle = LargeBus.LARGE_BUS_VEHICLE;
      }
    } else {
      if (storageFacility.getSmallBusesNum() > 0) {
        typeOfVehicle = SmallBus.SMALL_BUS_VEHICLE;
      }
    }

    if (typeOfVehicle != null) {
      counter++;
      counter = counter % 3;
    }

    return typeOfVehicle;
  }

  /**
 * Returns the current value of the counter that keeps track of the bus generation pattern.
 * The counter cycles from 0 to 2, where values 0 and 1 correspond to large bus generation attempts,
 * and value 2 corresponds to a small bus generation attempt.
 *
 * @return the current counter value
 */
  public int getCounter() {
    return counter;
  }
}
