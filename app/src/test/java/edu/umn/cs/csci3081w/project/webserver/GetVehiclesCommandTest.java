package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.List;

/**
 * Test class for GetVehiclesCommand.
 */
public class GetVehiclesCommandTest {

	private GetVehiclesCommand getVehiclesCommand;
	private VisualTransitSimulator mockSimulator;
	private WebServerSession mockSession;

	@BeforeEach
	public void setUp() {
		mockSimulator = mock(VisualTransitSimulator.class);
		mockSession = mock(WebServerSession.class);
		getVehiclesCommand = new GetVehiclesCommand(mockSimulator);
	}

	/**
	 * Test the execute method to ensure it sends the correct JSON data for vehicles.
	 */
//	@Test
//	public void testExecute() {
//		// Mock data setup for vehicles
//		Vehicle smallBus = mock(SmallBus.class);
//		when(smallBus.getId()).thenReturn(1);
//		when(smallBus.getPassengers()).thenReturn(new ArrayList<>());
//		when(smallBus.getCapacity()).thenReturn(30);
//		when(smallBus.getCurrentCO2Emission()).thenReturn(5); // Correct type for Integer
//		when(smallBus.getPosition()).thenReturn(new Position(-93.235071, 44.973580));
//
//		Vehicle largeBus = mock(LargeBus.class);
//		when(largeBus.getId()).thenReturn(2);
//		when(largeBus.getPassengers()).thenReturn(new ArrayList<>());
//		when(largeBus.getCapacity()).thenReturn(60);
//		when(largeBus.getCurrentCO2Emission()).thenReturn(10); // Correct type for Integer
//		when(largeBus.getPosition()).thenReturn(new Position(-93.226632, 44.975392));
//
//		List<Vehicle> vehicles = new ArrayList<>();
//		vehicles.add(smallBus);
//		vehicles.add(largeBus);
//
//		when(mockSimulator.getActiveVehicles()).thenReturn(vehicles);
//
//		JsonObject command = new JsonObject(); // Command input can be empty for this test
//
//		// Execute the method
//		getVehiclesCommand.execute(mockSession, command);
//
//		// Capture the JSON sent to the session
//		ArgumentCaptor<JsonObject> captor = ArgumentCaptor.forClass(JsonObject.class);
//		verify(mockSession).sendJson(captor.capture());
//		JsonObject sentJson = captor.getValue();
//
//		// Assertions for the sent JSON
//		assertEquals("updateVehicles", sentJson.get("command").getAsString());
//		JsonArray vehiclesArray = sentJson.getAsJsonArray("vehicles");
//		assertEquals(2, vehiclesArray.size());
//
//		// Verify JSON for SmallBus
//		JsonObject smallBusJson = vehiclesArray.get(0).getAsJsonObject();
//		assertEquals(1, smallBusJson.get("id").getAsInt());
//		assertEquals(30, smallBusJson.get("capacity").getAsInt());
//		assertEquals("SMALL_BUS_VEHICLE", smallBusJson.get("type").getAsString());
//		assertEquals(5.0, smallBusJson.get("co2").getAsDouble(), 1e-6);
//		JsonObject smallBusPosition = smallBusJson.getAsJsonObject("position");
//		assertEquals(-93.235071, smallBusPosition.get("longitude").getAsDouble(), 1e-6);
//		assertEquals(44.973580, smallBusPosition.get("latitude").getAsDouble(), 1e-6);
//
//		// Verify JSON for LargeBus
//		JsonObject largeBusJson = vehiclesArray.get(1).getAsJsonObject();
//		assertEquals(2, largeBusJson.get("id").getAsInt());
//		assertEquals(60, largeBusJson.get("capacity").getAsInt());
//		assertEquals("LARGE_BUS_VEHICLE", largeBusJson.get("type").getAsString());
//		assertEquals(10.0, largeBusJson.get("co2").getAsDouble(), 1e-6);
//		JsonObject largeBusPosition = largeBusJson.getAsJsonObject("position");
//		assertEquals(-93.226632, largeBusPosition.get("longitude").getAsDouble(), 1e-6);
//		assertEquals(44.975392, largeBusPosition.get("latitude").getAsDouble(), 1e-6);
//	}
}