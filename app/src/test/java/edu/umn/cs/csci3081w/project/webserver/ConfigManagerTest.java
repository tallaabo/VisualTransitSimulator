package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import edu.umn.cs.csci3081w.project.model.Counter;
import edu.umn.cs.csci3081w.project.model.Line;
import edu.umn.cs.csci3081w.project.model.Route;
import edu.umn.cs.csci3081w.project.model.StorageFacility;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.File;
import java.io.PrintWriter;
import java.util.List;

/**
 * Test cases for ConfigManager class.
 */
public class ConfigManagerTest {

	private ConfigManager configManager;
	private Counter mockCounter;

	@BeforeEach
	public void setUp() {
		configManager = new ConfigManager();
		mockCounter = Mockito.mock(Counter.class);
	}

	@Test
	public void testReadConfigValidFile() throws Exception {
		File tempConfig = File.createTempFile("config", ".txt");
		try (PrintWriter writer = new PrintWriter(tempConfig)) {
			writer.println("LINE_START, BUS_LINE, Line1");
			writer.println("ROUTE_START, Route1");
			writer.println("STOP, Stop1, 1.0, 1.0, 0.5");
			writer.println("STOP, Stop2, 2.0, 2.0, 0.8");
			writer.println("ROUTE_END");
			writer.println("ROUTE_START, Route2");
			writer.println("STOP, Stop3, 3.0, 3.0, 0.3");
			writer.println("STOP, Stop4, 4.0, 4.0, 0.6");
			writer.println("ROUTE_END");
			writer.println("LINE_END");
		}

		Mockito.when(mockCounter.getLineIdCounterAndIncrement()).thenReturn(1);
		Mockito.when(mockCounter.getRouteIdCounterAndIncrement()).thenReturn(1, 2);
		Mockito.when(mockCounter.getStopIdCounterAndIncrement()).thenReturn(1, 2, 3, 4);

		configManager.readConfig(mockCounter, tempConfig.getAbsolutePath());

		List<Line> lines = configManager.getLines();
		assertEquals(1, lines.size());
		assertEquals("Line1", lines.get(0).getName());

		// Check routes for the line
		assertNotNull(lines.get(0).getOutboundRoute());
		assertNotNull(lines.get(0).getInboundRoute());
		assertEquals("Route1", lines.get(0).getOutboundRoute().getName());
		assertEquals("Route2", lines.get(0).getInboundRoute().getName());
	}


	/**
	 * Tests reading a configuration file with an invalid line type.
	 */
	@Test
	public void testReadConfigInvalidLineType() throws Exception {
		File tempConfig = File.createTempFile("config_invalid", ".txt");
		try (PrintWriter writer = new PrintWriter(tempConfig)) {
			writer.println("LINE_START, INVALID_LINE, Line1");
		}

		Mockito.when(mockCounter.getLineIdCounterAndIncrement()).thenReturn(1);

		configManager.readConfig(mockCounter, tempConfig.getAbsolutePath());

		List<Line> lines = configManager.getLines();
		assertEquals(0, lines.size());
	}

	/**
	 * Tests creating storage facilities using configuration file.
	 */
	@Test
	public void testStorageFacilityConfig() throws Exception {
		File tempConfig = File.createTempFile("storage_config", ".txt");
		try (PrintWriter writer = new PrintWriter(tempConfig)) {
			writer.println("STORAGE_FACILITY_START");
			writer.println("SMALL_BUSES, 10");
			writer.println("LARGE_BUSES, 5");
			writer.println("ELECTRIC_TRAINS, 2");
			writer.println("DIESEL_TRAINS, 3");
		}

		configManager.readConfig(mockCounter, tempConfig.getAbsolutePath());

		StorageFacility storageFacility = configManager.getStorageFacility();
		assertNotNull(storageFacility);
		assertEquals(10, storageFacility.getSmallBusesNum());
		assertEquals(5, storageFacility.getLargeBusesNum());
		assertEquals(2, storageFacility.getElectricTrainsNum());
		assertEquals(3, storageFacility.getDieselTrainsNum());
	}

	/**
	 * Tests the handling of an empty configuration file.
	 */
	@Test
	public void testReadEmptyConfig() throws Exception {
		File tempConfig = File.createTempFile("empty_config", ".txt");
		configManager.readConfig(mockCounter, tempConfig.getAbsolutePath());

		List<Line> lines = configManager.getLines();
		assertEquals(0, lines.size());
	}

	/**
	 * Tests the behavior when a configuration file is missing.
	 */
	@Test
	public void testReadMissingConfig() {
		configManager.readConfig(mockCounter, "nonexistent_file.txt");

		List<Line> lines = configManager.getLines();
		assertEquals(0, lines.size());
	}
}