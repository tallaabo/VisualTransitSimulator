package edu.umn.cs.csci3081w.project.model;

/**
 * A bus generation strategy implementation for nighttime operations that determines
 * which type of bus to generate based on a cyclic pattern.
 * 
 * This strategy follows a specific pattern of generating three small buses followed by
 * one large bus, repeating this sequence throughout the night. The pattern only proceeds
 * when buses are successfully generated, maintaining the intended ratio of small to
 * large buses (3:1) during nighttime operations to accommodate lower passenger volumes.
 *
 * Implements the GenerationStrategy interface to provide a consistent way of
 * determining bus types based on availability in the storage facility.
 */
public class BusStrategyNight implements GenerationStrategy {
  private int counter;

  /**
   * Constructor for the BusStrategyNight class.
   * Initializes the counter to 0, which represents the start of the nighttime sequence.
   */
  public BusStrategyNight() {
    this.counter = 0;
  }

  @Override
  public String getTypeOfVehicle(StorageFacility storageFacility) {
    String typeOfVehicle = null;
    if (counter < 3) {
      if (storageFacility.getSmallBusesNum() > 0) {
        typeOfVehicle = SmallBus.SMALL_BUS_VEHICLE;
      }
    } else {
      if (storageFacility.getLargeBusesNum() > 0) {
        typeOfVehicle = LargeBus.LARGE_BUS_VEHICLE;
      }
    }

    if (typeOfVehicle != null) {
      counter++;
      counter = counter % 4;
    }
    return typeOfVehicle;
  }

  /**
     * Returns the current value of the counter that keeps track of the bus generation pattern.
     * The counter cycles from 0 to 3, where values 0, 1, and 2 correspond to small bus 
     * generation attempts, and value 3 corresponds to a large bus generation attempt.
     *
     * @return the current counter value
     */
  public int getCounter() {
    return counter;
  }
}
