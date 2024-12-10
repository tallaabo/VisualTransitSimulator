package edu.umn.cs.csci3081w.project.webserver;

import static org.mockito.Mockito.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for StartCommand.
 */
public class StartCommandTest {

	private StartCommand startCommand;
	private VisualTransitSimulator mockSimulator;
	private WebServerSession mockSession;

	@BeforeEach
	public void setUp() {
		mockSimulator = mock(VisualTransitSimulator.class);
		mockSession = mock(WebServerSession.class);
		startCommand = new StartCommand(mockSimulator);
	}

	/**
	 * Tests the execute method to ensure it initializes and starts the simulation with proper values.
	 */
	@Test
	public void testExecute() {
		// Prepare a mock command
		JsonObject mockCommand = new JsonObject();
		mockCommand.addProperty("numTimeSteps", 50);
		JsonArray timeBetweenVehicles = new JsonArray();
		timeBetweenVehicles.add(5);
		timeBetweenVehicles.add(10);
		mockCommand.add("timeBetweenVehicles", timeBetweenVehicles);

		// Call the execute method
		startCommand.execute(mockSession, mockCommand);

		// Verify that the simulator was initialized and started with the expected arguments
		verify(mockSimulator).setVehicleFactories(anyInt());
		verify(mockSimulator).start(anyList(), eq(50));

		// Check if the simulator's methods are called with the correct number of routes
		verifyNoMoreInteractions(mockSimulator);
	}

	/**
	 * Tests the getCurrentSimulationTime method.
	 * This is more of an integration test due to the reliance on system time.
	 */
	@Test
	public void testGetCurrentSimulationTime() {
		// Call the method and check if it returns a valid hour
		int currentHour = startCommand.getCurrentSimulationTime();
		assert(currentHour >= 0 && currentHour <= 23);
	}
}