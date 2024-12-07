package edu.umn.cs.csci3081w.project.model;

public class BusFactory implements VehicleFactory {
  private GenerationStrategy generationStrategy;
  private Counter counter;
  private StorageFacility storageFacility;

  /**
   * Constructor for bus factory that selects strategy based on time.
   *
   * @param storageFacility storage facility information
   * @param counter counter information
   * @param time time used to select strategy
   */
  public BusFactory(StorageFacility storageFacility, Counter counter, int time) {
    if (time >= 8 && time < 18) {
      generationStrategy = new BusStrategyDay();
    } else {
      generationStrategy = new BusStrategyNight();
    }
    this.storageFacility = storageFacility;
    this.counter = counter;
  }

  @Override
  public Vehicle generateVehicle(Line line) {
    String typeOfVehicle = generationStrategy.getTypeOfVehicle(storageFacility);
    Vehicle generatedVehicle = null;
    if (typeOfVehicle != null && typeOfVehicle.equals(SmallBus.SMALL_BUS_VEHICLE)) {
      generatedVehicle = new SmallBus(counter.getSmallBusIdCounterAndIncrement(),
          line, SmallBus.CAPACITY, SmallBus.SPEED);
      generatedVehicle = new SmallBusDecorator(generatedVehicle); // decorate smallBus
      storageFacility.decrementSmallBusesNum();

      // // Handling transparency for vehicles on lines with issues
      // if (generatedVehicle.getLine().isIssueExist() && generatedVehicle instanceof SmallBusDecorator) {
      //   ((SmallBusDecorator) generatedVehicle).setTransparent();
      // } else if (generatedVehicle instanceof SmallBusDecorator) {
      //   ((SmallBusDecorator) generatedVehicle).resetTransparent();
      // }
    } 
    else if (typeOfVehicle != null && typeOfVehicle.equals(LargeBus.LARGE_BUS_VEHICLE)) {
      generatedVehicle = new LargeBus(counter.getLargeBusIdCounterAndIncrement(), line,
          LargeBus.CAPACITY, LargeBus.SPEED);
      generatedVehicle = new LargeBusDecorator(generatedVehicle); // decorate largeBus  
      storageFacility.decrementLargeBusesNum();

      // // Handling transparency for vehicles on lines with issues
      // if (generatedVehicle.getLine().isIssueExist() && generatedVehicle instanceof LargeBusDecorator) {
      //   ((LargeBusDecorator) generatedVehicle).setTransparent();
      // } else if (generatedVehicle instanceof LargeBusDecorator) {
      //   ((LargeBusDecorator) generatedVehicle).resetTransparent();
      // }
  
    }
    if (generatedVehicle == null) {
      System.out.println("No vehicle generated for line: " + line.getId());
    }
    return generatedVehicle;
  }

  @Override
  public void returnVehicle(Vehicle vehicle) {
    if (vehicle instanceof SmallBus || vehicle instanceof SmallBusDecorator) {
      storageFacility.incrementSmallBusesNum();
    } else if (vehicle instanceof LargeBus || vehicle instanceof LargeBusDecorator) {
      storageFacility.incrementLargeBusesNum();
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
