package edu.umn.cs.csci3081w.project.webserver;

import edu.umn.cs.csci3081w.project.model.Counter;
import edu.umn.cs.csci3081w.project.model.Issue;
import edu.umn.cs.csci3081w.project.model.Line;
import edu.umn.cs.csci3081w.project.model.Position;
import edu.umn.cs.csci3081w.project.model.RandomPassengerGenerator;
import edu.umn.cs.csci3081w.project.model.Route;
import edu.umn.cs.csci3081w.project.model.Stop;
import edu.umn.cs.csci3081w.project.model.StorageFacility;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import org.apache.commons.io.FileUtils;

/**
 * This class is responsible for reading the configuration file and creating
 * the lines, routes, and stops.
 */
public class ConfigManager {
  private static final String LINE_START = "LINE_START";
  private static final String LINE_END = "LINE_END";
  private static final String ROUTE_START = "ROUTE_START";
  private static final String ROUTE_END = "ROUTE_END";
  private static final String BUS_LINE = "BUS_LINE";
  private static final String TRAIN_LINE = "TRAIN_LINE";
  private static final String STORAGE_FACILITY_START = "STORAGE_FACILITY_START";
  private static final String SMALL_BUSES = "SMALL_BUSES";
  private static final String LARGE_BUSES = "LARGE_BUSES";
  private static final String ELECTRIC_TRAINS = "ELECTRIC_TRAINS";
  private static final String DIESEL_TRAINS = "DIESEL_TRAINS";
  private static final String STOP = "STOP";

  private List<Line> lines = new ArrayList<Line>();
  private List<Route> routes = new ArrayList<Route>();
  private StorageFacility storageFacility;

  /**
   * A configuration management class responsible for reading and processing transit system
   * configuration files. This class handles the parsing of configuration data to create
   * and manage lines, routes, stops, and storage facilities for the transit system.
   * The class processes configuration files that define:
   * - Transit lines (bus and train)
   * - Routes with stops and distances
   * - Storage facility information including vehicle inventory
   * - Stop locations and passenger generation probabilities
   */
  public ConfigManager() {
    storageFacility = null;
  }


  /**
   * This method reads the configuration file, which contains information
   * about lines, routes, and stops.
   *
   * @param counter  counter for identifiers
   * @param fileName the file name of the configuration file
   */
  public void readConfig(Counter counter, String fileName) {
    File configFile = FileUtils.getFile(fileName);
    try {
      String currLineName = "";
      String currLineType = "";
      String currRouteName = "";
      List<Stop> stops = new ArrayList<Stop>();
      Set<String> stopNamesInTheRoute = new HashSet<>();
      List<Double> probabilities = new ArrayList<Double>();
      Scanner scanner = new Scanner(configFile);
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        String[] splits = line.split(",");
        String chunk = splits[0].trim();
        if (chunk.equals(ConfigManager.LINE_START)) {
          currLineType = "";
          String lineTypeFromConfig = splits[1].trim();
          if (lineTypeFromConfig.equals(ConfigManager.BUS_LINE)) {
            currLineType = Line.BUS_LINE;
          } else if (lineTypeFromConfig.equals(ConfigManager.TRAIN_LINE)) {
            currLineType = Line.TRAIN_LINE;
          }
          currLineName = splits[2].trim();
        } else if (chunk.equals(ConfigManager.LINE_END)) {
          lines.add(new Line(counter.getLineIdCounterAndIncrement(),
              currLineName, currLineType,
              routes.get(routes.size() - 2), routes.get(routes.size() - 1), new Issue()));
          currLineType = "";
          currLineName = "";
        } else if (chunk.equals(ConfigManager.ROUTE_START)) {
          currRouteName = splits[1].trim();
        } else if (chunk.equals(ConfigManager.ROUTE_END)) {
          if (stops.size() > 0) {
            List<Double> distances = new ArrayList<Double>();
            for (int stopIndex = 1; stopIndex < stops.size(); ++stopIndex) {
              Stop prevStop = stops.get(stopIndex - 1);
              Stop currStop = stops.get(stopIndex);
              // Need to turn latitude and longitude into real-world distances.
              // Going one speed in a simulation step moves 0.5 mile.
              // We multiply latitude and longitude by 2 so that a speed of one moves 0.5 mile
              double prevLatitude = prevStop.getPosition().getLatitude() * 69 * 2;
              double prevLongitude = prevStop.getPosition().getLongitude() * 55 * 2;
              double currLatitude = currStop.getPosition().getLatitude() * 69 * 2;
              double currLongitude = currStop.getPosition().getLongitude() * 55 * 2;
              double dist = Math.sqrt((currLatitude - prevLatitude) * (currLatitude - prevLatitude)
                  + (currLongitude - prevLongitude) * (currLongitude - prevLongitude));
              distances.add(dist);
            }
            routes.add(
                new Route(counter.getRouteIdCounterAndIncrement(),
                    currRouteName, stops, distances,
                    new RandomPassengerGenerator(stops, probabilities)));
            currRouteName = "";
            stops.clear();
            stopNamesInTheRoute.clear();
            probabilities.clear();
          }
        } else if (chunk.equals(ConfigManager.STOP)) {
          String currStopName = splits[1].trim();
          if (!stopNamesInTheRoute.add(currStopName)) {
            continue;
          }
          double currStopLatitude = Double.valueOf(splits[2].trim());
          double currStopLongitude = Double.valueOf(splits[3].trim());
          double probability = Double.valueOf(splits[4].trim());
          probabilities.add(probability);
          stops.add(new Stop(counter.getStopIdCounterAndIncrement(), currStopName,
              new Position(currStopLongitude, currStopLatitude)));
        } else if (chunk.equals(ConfigManager.STORAGE_FACILITY_START)) {
          this.storageFacility = new StorageFacility();
        } else if (chunk.equals(ConfigManager.SMALL_BUSES)) {
          int numBuses = Integer.parseInt(splits[1].trim());
          this.storageFacility.setSmallBusesNum(numBuses);
        } else if (chunk.equals(ConfigManager.LARGE_BUSES)) {
          int numBuses = Integer.parseInt(splits[1].trim());
          this.storageFacility.setLargeBusesNum(numBuses);
        } else if (chunk.equals(ConfigManager.ELECTRIC_TRAINS)) {
          int numTrains = Integer.parseInt(splits[1].trim());
          this.storageFacility.setElectricTrainsNum(numTrains);
        } else if (chunk.equals(ConfigManager.DIESEL_TRAINS)) {
          int numTrains = Integer.parseInt(splits[1].trim());
          this.storageFacility.setDieselTrainsNum(numTrains);
        }
      }
      scanner.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  /**
     * Returns the list of all transit lines created from the configuration file.
     * Each line contains information about its routes, type (bus or train),
     * and other operational details.
     *
     * @return List of Line objects representing all configured transit lines
     */
  public List<Line> getLines() {
    return lines;
  }

  /**
     * Returns the storage facility object that maintains the inventory of
     * available vehicles (small buses, large buses, electric trains, and diesel trains)
     * as defined in the configuration file.
     *
     * @return StorageFacility object containing vehicle inventory information,
     *         or null if no storage facility was defined in the configuration
     */
  public StorageFacility getStorageFacility() {
    return storageFacility;
  }
}