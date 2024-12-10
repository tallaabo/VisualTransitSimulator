package edu.umn.cs.csci3081w.project.model;

/*
 * TrainStrategyNight class implements GenerationStrategy interface.
 * This class is used to generate train vehicles in the night time.
 */
public class TrainStrategyNight implements GenerationStrategy {
  private int counter;

  /**
   * Constructor for TrainStrategyNight class.
   * Initializes the counter to 0.
   */
  public TrainStrategyNight() {
    this.counter = 0;
  }

  @Override
  public String getTypeOfVehicle(StorageFacility storageFacility) {
    String typeOfVehicle = null;
    if (counter == 0) {
      if (storageFacility.getElectricTrainsNum() > 0) {
        typeOfVehicle = ElectricTrain.ELECTRIC_TRAIN_VEHICLE;
      }
    } else {
      if (storageFacility.getDieselTrainsNum() > 0) {
        typeOfVehicle = DieselTrain.DIESEL_TRAIN_VEHICLE;
      }
    }

    if (typeOfVehicle != null) {
      counter++;
      counter = counter % 2;
    }

    return typeOfVehicle;
  }

  /*
   * Gets Counter
   */
  public int getCounter() {
    return counter;
  }
}
