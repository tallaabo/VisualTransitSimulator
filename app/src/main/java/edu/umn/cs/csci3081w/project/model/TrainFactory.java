package edu.umn.cs.csci3081w.project.model;

public class TrainFactory implements VehicleFactory {
  private GenerationStrategy generationStrategy;
  private Counter counter;
  private StorageFacility storageFacility;

  /**
   * Initializes the strategy depending on time of day when simulation is started.
   *
   * @param storageFacility   storage facility information
   * @param counter           counter information
   * @param time              hour of the day
   */
  public TrainFactory(StorageFacility storageFacility, Counter counter, int time) {
    if (time >= 8 && time < 18) {
      generationStrategy = new TrainStrategyDay();
    } else {
      generationStrategy = new TrainStrategyNight();
    }
    this.storageFacility = storageFacility;
    this.counter = counter;
  }

  @Override
  public Vehicle generateVehicle(Line line) {
    String typeOfVehicle = generationStrategy.getTypeOfVehicle(storageFacility);
    Vehicle generatedVehicle = null;

    if (typeOfVehicle != null && typeOfVehicle.equals(ElectricTrain.ELECTRIC_TRAIN_VEHICLE)) {
      generatedVehicle = new ElectricTrain(counter.getElectricTrainIdCounterAndIncrement(),
          line, ElectricTrain.CAPACITY,
          ElectricTrain.SPEED);
      generatedVehicle = new ElectricTrainDecorator(generatedVehicle);
      storageFacility.decrementElectricTrainsNum();

      // // Handling transparency for vehicles on lines with issues
      // if (generatedVehicle.getLine().isIssueExist() && generatedVehicle instanceof ElectricTrainDecorator) {
      //   ((ElectricTrainDecorator) generatedVehicle).setTransparent();
      // } else if (generatedVehicle instanceof ElectricTrainDecorator) {
      //   ((ElectricTrainDecorator) generatedVehicle).resetTransparent();
      // }

    } 
    else if (typeOfVehicle != null && typeOfVehicle.equals(DieselTrain.DIESEL_TRAIN_VEHICLE)) {
      generatedVehicle = new DieselTrain(counter.getDieselTrainIdCounterAndIncrement(),
          line, DieselTrain.CAPACITY,
          DieselTrain.SPEED);
      generatedVehicle = new DieselTrainDecorator(generatedVehicle);
      storageFacility.decrementDieselTrainsNum();

      // // Handling transparency for vehicles on lines with issues
      // if (generatedVehicle.getLine().isIssueExist() && generatedVehicle instanceof DieselTrainDecorator) {
      //   ((DieselTrainDecorator) generatedVehicle).setTransparent();
      // } else if (generatedVehicle instanceof DieselTrainDecorator) {
      //   ((DieselTrainDecorator) generatedVehicle).resetTransparent();
      // }
    }

    return generatedVehicle;
  }

  @Override
  public void returnVehicle(Vehicle vehicle) {
    if (vehicle instanceof ElectricTrain || vehicle instanceof ElectricTrainDecorator) {
      storageFacility.incrementElectricTrainsNum();
    } else if (vehicle instanceof DieselTrain || vehicle instanceof DieselTrainDecorator) {
      storageFacility.incrementDieselTrainsNum();
    }
  }

  /**
   * Get storage facility.
   *
   * @return storage facility
   */
  public StorageFacility getStorageFacility() {
    return storageFacility;
  }

  /**
   * Get generation strategy.
   *
   * @return generation strategy
   */
  public GenerationStrategy getGenerationStrategy() {
    return generationStrategy;
  }

}
