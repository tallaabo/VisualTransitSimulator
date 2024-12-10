package edu.umn.cs.csci3081w.project.model;

/*
 * TrainStrategyDay class
 */
public class TrainStrategyDay implements GenerationStrategy {
  private int counter;

  /**
   * Constructor for TrainStrategyDay class.
   */
  public TrainStrategyDay() {
    this.counter = 0;
  }

  @Override
  public String getTypeOfVehicle(StorageFacility storageFacility) {
    String typeOfVehicle = null;
    if (counter < 3) {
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
      counter = counter % 4;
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
