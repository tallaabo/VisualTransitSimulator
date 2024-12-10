package edu.umn.cs.csci3081w.project.webserver;


import edu.umn.cs.csci3081w.project.model.*;
import edu.umn.cs.csci3081w.project.model.BusFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class VisualTransitSimulatorTest {
	private VisualTransitSimulator simulator;
	private WebServerSession mockWebServerSession;
	private ConfigManager mockConfigManager;
	private StorageFacility mockStorageFacility;

	@BeforeEach
	public void setUp() {
		// Create more comprehensive mock setup
		mockWebServerSession = Mockito.mock(WebServerSession.class);
		mockConfigManager = Mockito.mock(ConfigManager.class);
		mockStorageFacility = Mockito.mock(StorageFacility.class);

		// Spy on the actual simulator to allow partial mocking
		simulator = Mockito.spy(new VisualTransitSimulator("test_config.json", mockWebServerSession));
	}


	@Test
	public void testSimulationInitialization() {
// Verify that the simulator is correctly initialized
		assertNotNull(simulator);
		assertFalse(simulator.isPaused());
		assertEquals(0, simulator.getActiveVehicles().size());
	}
//
//	@Test
//	public void testSimulationPauseAndResume() {
//		// Start simulation
//		simulator.setVehicleFactories(0);
//		simulator.start(Collections.singletonList(0), 10);
//
//		// Initial state
//		assertFalse(simulator.isPaused());
//
//		// Pause simulation
//		simulator.togglePause();
//		assertTrue(simulator.isPaused());
//
//		// Verify no updates occur during pause
//		int activeVehiclesBefore = simulator.getActiveVehicles().size();
//		simulator.update();
//		assertEquals(activeVehiclesBefore, simulator.getActiveVehicles().size());
//
//		// Resume simulation
//		simulator.togglePause();
//		assertFalse(simulator.isPaused());
//	}

	@Test
	public void testStopUpdate() {
		// Create a Stop instance
		Stop stop = new Stop(1, "Test Stop", new Position(45.0, -93.0));

		// Mock passengers
		Passenger mockPassenger1 = mock(Passenger.class);
		Passenger mockPassenger2 = mock(Passenger.class);

		// Add mocked passengers to the stop
		stop.getPassengers().add(mockPassenger1);
		stop.getPassengers().add(mockPassenger2);

		// Call update method
		stop.update();

		// Verify that pasUpdate was called on both passengers
		verify(mockPassenger1, times(1)).pasUpdate();
		verify(mockPassenger2, times(1)).pasUpdate();
	}

	@Test
	public void testVehicleObserverRegistration() {
		// Create a mock vehicle
		Vehicle mockVehicle = Mockito.mock(Vehicle.class);

		// Register observer
		simulator.addObserver(mockVehicle);

		// Additional verification could be added depending on the implementation
		// of the VehicleConcreteSubject's attachObserver method
	}

//	@Test
//	public void testLineUpdate() {
//		// Prepare a mock line
//		Line mockLine = Mockito.mock(Line.class);
//
//		// Spy on the simulator and set the mock line
//		List<Line> lines = new ArrayList<>(Collections.singletonList(mockLine));
//		doReturn(lines).when(simulator).getLines();
//
//		// Update the simulator
//		simulator.update();
//
//		// Verify that the line's update method is called
//		verify(mockLine).update();
//	}

//	@Test
//	public void testSimulationTimeStepLimit() {
//		// Create a line with mock routes
//		Route mockOutboundRoute = Mockito.mock(Route.class);
//		Route mockInboundRoute = Mockito.mock(Route.class);
//		Line busLine = new Line(1, "Bus Line", Line.BUS_LINE,
//				mockOutboundRoute, mockInboundRoute, null);
//
//		// Prepare simulator
//		simulator.setVehicleFactories(0);
//		doReturn(Collections.singletonList(busLine)).when(simulator).getLines();
//
//		// Start with very low time steps
//		simulator.start(Collections.singletonList(0), 2);
//
//		// Run updates beyond time steps
//		simulator.update();
//		simulator.update();
//		simulator.update(); // Should not cause additional updates
//
//		// Verify simulation respects time limit
//		assertTrue(simulator.getActiveVehicles().isEmpty());
//	}
}