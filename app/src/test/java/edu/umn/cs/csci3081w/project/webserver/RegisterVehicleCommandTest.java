package edu.umn.cs.csci3081w.project.webserver;

import static org.mockito.Mockito.*;

import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

/**
 * Test class for RegisterVehicleCommand.
 */
public class RegisterVehicleCommandTest {

	private RegisterVehicleCommand registerVehicleCommand;
	private VisualTransitSimulator mockSimulator;

	@BeforeEach
	public void setUp() {
		mockSimulator = mock(VisualTransitSimulator.class);
		registerVehicleCommand = new RegisterVehicleCommand(mockSimulator);
	}

	/**
	 * Test the execute method to ensure the correct vehicle is registered.
	 */
	@Test
	public void testExecute() {
		// Mock data setup for active vehicles
		Vehicle vehicle1 = mock(Vehicle.class);
		when(vehicle1.getId()).thenReturn(1);

		Vehicle vehicle2 = mock(Vehicle.class);
		when(vehicle2.getId()).thenReturn(2);

		List<Vehicle> activeVehicles = new ArrayList<>();
		activeVehicles.add(vehicle1);
		activeVehicles.add(vehicle2);

		when(mockSimulator.getActiveVehicles()).thenReturn(activeVehicles);

		// Create the command with the ID of the vehicle to register
		JsonObject command = new JsonObject();
		command.addProperty("id", 2); // Register vehicle with ID 2

		// Execute the method
		registerVehicleCommand.execute(null, command);

		// Verify that the correct vehicle was added as an observer
		verify(mockSimulator, times(1)).addObserver(vehicle2);
		verify(mockSimulator, never()).addObserver(vehicle1);
	}

	/**
	 * Test the execute method when an invalid vehicle ID is provided.
	 */
	@Test
	public void testExecuteInvalidVehicleId() {
		// Mock data setup
		Vehicle vehicle1 = mock(Vehicle.class);
		when(vehicle1.getId()).thenReturn(1);

		Vehicle vehicle2 = mock(Vehicle.class);
		when(vehicle2.getId()).thenReturn(2);

		List<Vehicle> activeVehicles = new ArrayList<>();
		activeVehicles.add(vehicle1);
		activeVehicles.add(vehicle2);

		when(mockSimulator.getActiveVehicles()).thenReturn(activeVehicles);

		// Command with a non-existent vehicle ID
		JsonObject command = new JsonObject();
		command.addProperty("id", 99); // Invalid ID

		// Execute the method
		registerVehicleCommand.execute(null, command);

		// Verify addObserver is not called for any vehicle
		verify(mockSimulator, never()).addObserver(any(Vehicle.class));
	}
}