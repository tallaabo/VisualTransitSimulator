package edu.umn.cs.csci3081w.project.webserver;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.Vehicle;
import edu.umn.cs.csci3081w.project.model.VehicleDecorator;
import edu.umn.cs.csci3081w.project.model.SmallBusDecorator;
import edu.umn.cs.csci3081w.project.model.LargeBusDecorator;
import edu.umn.cs.csci3081w.project.model.ElectricTrainDecorator;
import edu.umn.cs.csci3081w.project.model.DieselTrainDecorator;
import java.util.List;

public class GetVehiclesCommand extends SimulatorCommand {

  private VisualTransitSimulator simulator;

  public GetVehiclesCommand(VisualTransitSimulator simulator) {
    this.simulator = simulator;
  }

  /**
   * Retrieves vehicles information from the simulation.
   *
   * @param session current simulation session
   * @param command the get vehicles command content
   */
  @Override
  public void execute(WebServerSession session, JsonObject command) {
    List<Vehicle> vehicles = simulator.getActiveVehicles();
    JsonObject data = new JsonObject();
    data.addProperty("command", "updateVehicles");
    JsonArray vehiclesArray = new JsonArray();

    for (Vehicle currVehicle : vehicles) {
      JsonObject s = new JsonObject();
      s.addProperty("id", currVehicle.getId());
      s.addProperty("numPassengers", currVehicle.getPassengers().size());
      s.addProperty("capacity", currVehicle.getCapacity());

      // Determine vehicle type
      String vehicleType = "";
      if (currVehicle instanceof SmallBusDecorator) {
        vehicleType = "SmallBus";
      } else if (currVehicle instanceof LargeBusDecorator) {
        vehicleType = "LargeBus";
      } else if (currVehicle instanceof ElectricTrainDecorator) {
        vehicleType = "ElectricTrain";
      } else if (currVehicle instanceof DieselTrainDecorator) {
        vehicleType = "DieselTrain";
      } else {
        vehicleType = currVehicle.getClass().getSimpleName();
      }
      s.addProperty("type", vehicleType);

      s.addProperty("co2", currVehicle.getCurrentCO2Emission());

      // Position information
      JsonObject positionJsonObject = new JsonObject();
      positionJsonObject.addProperty("longitude", currVehicle.getPosition().getLongitude());
      positionJsonObject.addProperty("latitude", currVehicle.getPosition().getLatitude());
      s.add("position", positionJsonObject);

      // Dynamic color from decorator
      JsonObject colorJsonObject = new JsonObject();
      if (currVehicle == null) {
        System.out.println("currVehicle is null");
      }
      if (currVehicle != null && currVehicle instanceof VehicleDecorator) {
        VehicleDecorator decoratedVehicle = (VehicleDecorator) currVehicle;
        colorJsonObject.addProperty("r", decoratedVehicle.getColor().getRed());
        colorJsonObject.addProperty("g", decoratedVehicle.getColor().getGreen());
        colorJsonObject.addProperty("b", decoratedVehicle.getColor().getBlue());
        colorJsonObject.addProperty("alpha", decoratedVehicle.getColor().getAlpha());
      } else {
        // Default color for non-decorated vehicles
        colorJsonObject.addProperty("r", 255);
        colorJsonObject.addProperty("g", 255);
        colorJsonObject.addProperty("b", 255);
        colorJsonObject.addProperty("alpha", 255);
      }
      s.add("color", colorJsonObject);

      vehiclesArray.add(s);
    }

    data.add("vehicles", vehiclesArray);
    session.sendJson(data);
  }
}
