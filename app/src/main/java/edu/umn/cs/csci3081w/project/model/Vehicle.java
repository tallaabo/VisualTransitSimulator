package edu.umn.cs.csci3081w.project.model;

import com.google.gson.JsonObject;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import edu.umn.cs.csci3081w.project.model.TestOutputHandler;

/**
 * Abstract class for a vehicle.
 * This class implements the VehicleObserver interface and provides common functionality
 * for different types of vehicles.
 */
public abstract class Vehicle implements VehicleObserver {
  private int id;
  private int capacity;
  private double speed;
  private PassengerLoader loader;
  private PassengerUnloader unloader;
  private List<Passenger> passengers;
  private String name;
  private Position position;
  private Line line;
  private double distanceRemaining;
  private Stop nextStop;
  private List<Integer> carbonEmissionHistory;
  private VehicleConcreteSubject vehicleConcreteSubject;

  /*
   * Color
   */
  protected Color color;
  private TestOutputHandler testOutputHandler;


  /**
   * Constructor for a vehicle.
   *
   * @param id       vehicle identifier
   * @param line     line
   * @param capacity vehicle capacity
   * @param speed    vehicle speed
   * @param loader   passenger loader for vehicle
   * @param unloader passenger unloader for vehicle
   */
  public Vehicle(int id, Line line, int capacity, double speed, PassengerLoader loader,
                 PassengerUnloader unloader) {
    this.id = id;
    this.capacity = capacity;
    this.speed = speed;
    this.loader = loader;
    this.unloader = unloader;
    this.passengers = new ArrayList<Passenger>();
    this.line = line;
    this.distanceRemaining = 0;
    this.nextStop = line.getOutboundRoute().getNextStop();
    setName(line.getOutboundRoute().getName() + id);
    setPosition(new Position(nextStop.getPosition().getLongitude(),
        nextStop.getPosition().getLatitude()));
    carbonEmissionHistory = new ArrayList<Integer>();
    this.color = new Color(255, 255, 255, 255);
  }

   /*
    * Constructor with dependency injection
    */
  public Vehicle(TestOutputHandler testOutputHandler) {
    this.testOutputHandler = testOutputHandler;
  }

  /**
   * Reports the current status and statistics of the diesel train to the specified output stream.
   * The report includes information such as:
   * - Vehicle ID
   * - Vehicle type (DIESEL_TRAIN_VEHICLE)
   * - Current passenger count
   * - Current CO2 emission level
   * - Other relevant operational statistics
   *
   * @param out the PrintStream where the report will be written
   */
  public abstract void report(PrintStream out);

  /**
   * Calculates and returns the current CO2 emission level of the diesel train.
   * The emission level is determined by:
   * - Base emission rate for diesel trains
   * - Current passenger load (more passengers = higher emissions)
   * - Whether the train is in motion
   *
   * @return an integer representing the current CO2 emission level in arbitrary units
   */
  public abstract int getCurrentCO2Emission();

  /*
   * Gets ID
   */
  public int getId() {
    return id;
  }

  /*
   * Gets Capacity
   */
  public int getCapacity() {
    return capacity;
  }

  /*
   * Gets Speed
   */
  public double getSpeed() {
    return speed;
  }

  /*
   * Gets loader
   */
  public PassengerLoader getPassengerLoader() {
    return loader;
  }

  /*
   * Gets unloader
   */
  public PassengerUnloader getPassengerUnloader() {
    return unloader;
  }

  /*
   * Gets Passengers 
   */
  public List<Passenger> getPassengers() {
    return passengers;
  }

  /*
   * Gets Name
   */
  public String getName() {
    return name;
  }

  /*
   * Sets Name
   */
  public void setName(String name) {
    this.name = name;
  }

  /*
   * Gets Position
   */
  public Position getPosition() {
    return position;
  }

  /*
   * Sets Positions 
   */
  public void setPosition(Position position) {
    this.position = position;
  }

  /*
   * Checks if Trip is Complete
   */
  public boolean isTripComplete() {
    return line.getOutboundRoute().isAtEnd() && line.getInboundRoute().isAtEnd();
  }

  /*
   * Loads new Passengers 
   */
  public int loadPassenger(Passenger newPassenger) {
    return getPassengerLoader().loadPassenger(newPassenger, getCapacity(), getPassengers());
  }

  /**
   * Moves the bus on its route.
   */
  public void move() {
    //actually move
    double speed = updateDistance();
    if (!isTripComplete() && distanceRemaining <= 0) {
      //load & unload
      int passengersHandled = handleStop();
      if (passengersHandled >= 0) {
        // if we spent time unloading/loading
        // we don't get to count excess distance towards next stop
        distanceRemaining = 0;
      }
      //switch to next stop
      toNextStop();
    }

    // Get the correct route and early exit
    Route currentRoute = line.getOutboundRoute();
    if (line.getOutboundRoute().isAtEnd()) {
      if (line.getInboundRoute().isAtEnd()) {
        return;
      }
      currentRoute = line.getInboundRoute();
    }
    Stop prevStop = currentRoute.prevStop();
    Stop nextStop = currentRoute.getNextStop();
    double distanceBetween = currentRoute.getNextStopDistance();
    // the ratio shows us how far from the previous stop are we in a ratio from 0 to 1
    double ratio;
    // check if we are at the first stop
    if (distanceBetween - 0.00001 < 0) {
      ratio = 1;
    } else {
      ratio = distanceRemaining / distanceBetween;
      if (ratio < 0) {
        ratio = 0;
        distanceRemaining = 0;
      }
    }
    double newLongitude = nextStop.getPosition().getLongitude() * (1 - ratio)
        + prevStop.getPosition().getLongitude() * ratio;
    double newLatitude = nextStop.getPosition().getLatitude() * (1 - ratio)
        + prevStop.getPosition().getLatitude() * ratio;
    setPosition(new Position(newLongitude, newLatitude));
  }

  /**
   * Update the simulation state for this bus.
   */
  public void update() {
    // update passengers FIRST
    // new passengers will get "updated" when getting on the bus
    for (Passenger passenger : getPassengers()) {
      passenger.pasUpdate();
    }
    if (!line.isIssueExist()) {
      move();
    }
    carbonEmissionHistory.add(0, getCurrentCO2Emission());
  }

  private int unloadPassengers() {
    return getPassengerUnloader().unloadPassengers(getPassengers(), nextStop);
  }

  private int handleStop() {
    // This function handles arrival at a bus stop
    int passengersHandled = 0;
    // unloading passengers
    passengersHandled += unloadPassengers();
    // loading passengers
    passengersHandled += nextStop.loadPassengers(this);
    // if passengers were unloaded or loaded, it means we made
    // a stop to do the unload/load operation. In this case, the
    // distance remaining to the stop is 0 because we are at the stop.
    // If no unload/load operation was made and the distance is negative,
    // this means that we did not stop and keep going further.
    if (passengersHandled != 0) {
      distanceRemaining = 0;
    }
    return passengersHandled;
  }

  private void toNextStop() {
    //current stop
    currentRoute().nextStop();
    if (!isTripComplete()) {
      // it's important we call currentRoute() again,
      // as nextStop() may have caused it to change.
      nextStop = currentRoute().getNextStop();
      distanceRemaining +=
          currentRoute().getNextStopDistance();
      // note, if distanceRemaining was negative because we
      // had extra time left over, that extra time is
      // effectively counted towards the next stop
    } else {
      nextStop = null;
      distanceRemaining = 999;
    }
  }

  private double updateDistance() {
    // Updates the distance remaining and returns the effective speed of the bus
    // Bus does not move if speed is negative or bus is at end of route
    if (isTripComplete()) {
      return 0;
    }
    if (getSpeed() < 0) {
      return 0;
    }
    distanceRemaining -= getSpeed();
    return getSpeed();
  }

  private Route currentRoute() {
    // Figure out if we're on the outgoing or incoming route
    if (!line.getOutboundRoute().isAtEnd()) {
      return line.getOutboundRoute();
    }
    return line.getInboundRoute();
  }

  /*
   * Gets Next Stop
   */
  public Stop getNextStop() {
    return nextStop;
  }

  /*
   * Gets Line
   */
  public Line getLine() {
    return line;
  }

  /*
   * Gets Remaining Distance
   */
  public double getDistanceRemaining() {
    return distanceRemaining;
  }

  /**
   * Retrieves the current vehicle information sends the information to the visualization module.
   *
   * @return whether the trip was completed
   */
  public boolean provideInfo() {
    boolean tripCompleted = false;
    if (!isTripComplete()) {
      JsonObject data = new JsonObject();
      data.addProperty("command", "observedVehicle");

      String type = "";
      if (this instanceof SmallBus) {
        type = SmallBus.SMALL_BUS_VEHICLE;
      } else if (this instanceof LargeBus) {
        type = LargeBus.LARGE_BUS_VEHICLE;
      } else if (this instanceof ElectricTrain) {
        type = ElectricTrain.ELECTRIC_TRAIN_VEHICLE;
      } else if (this instanceof DieselTrain) {
        type = DieselTrain.DIESEL_TRAIN_VEHICLE;
      }

      StringBuilder carbonEmissionHistoryString = new StringBuilder();
      int length = Math.min(5, carbonEmissionHistory.size());
      if (length > 0) {
        carbonEmissionHistoryString.append(carbonEmissionHistory.get(0));
        for (int i = 1; i < length; i++) {
          carbonEmissionHistoryString.append(", ");
          carbonEmissionHistoryString.append(carbonEmissionHistory.get(i));
        }
      }

      StringBuilder stringBuilder = new StringBuilder();
      stringBuilder.append(String.format("%d", getId()) + System.lineSeparator());
      stringBuilder.append("-----------------------------" + System.lineSeparator());
      stringBuilder.append(String.format("* Type: %s", type) + System.lineSeparator());
      stringBuilder.append(String.format("* Position: (%f,%f)", getPosition().getLongitude(),
          getPosition().getLatitude()) + System.lineSeparator());
      stringBuilder.append(String.format("* Passengers: %d", getPassengers().size())
          + System.lineSeparator());
      stringBuilder.append(String.format("* CO2: %s", carbonEmissionHistoryString.toString())
          + System.lineSeparator());

      data.addProperty("text", stringBuilder.toString());
      if (testOutputHandler != null) {
        testOutputHandler.handleTestOutput(data);
      } else {
        vehicleConcreteSubject.getSession().sendJson(data);
      }
      tripCompleted = false;
      return tripCompleted;
    } else {
      JsonObject data = new JsonObject();
      data.addProperty("command", "observedVehicle");
      data.addProperty("text", "");
      if (testOutputHandler != null) {
        testOutputHandler.handleTestOutput(data);
      } else {
        vehicleConcreteSubject.getSession().sendJson(data);
      }
      tripCompleted = true;
      return tripCompleted;
    }
  }


  public void setVehicleSubject(VehicleConcreteSubject vehicleConcreteSubject) {
    this.vehicleConcreteSubject = vehicleConcreteSubject;
  }

  /*
   * gets the color of the vehicle
   */
  public Color getColor() { //Gets Color
    return color;
  }
}
