package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

public class WebServerSessionStateTest {

	private WebServerSessionState webServerSessionState;

	@BeforeEach
	public void setUp() {
		webServerSessionState = new WebServerSessionState();
	}

	@Test
	public void testCommandsInitialization() {
		Map<String, SimulatorCommand> commands = webServerSessionState.getCommands();
		assertTrue(commands.isEmpty(), "Commands map should be initialized empty");
	}

	@Test
	public void testAddCommand() {
		SimulatorCommand mockCommand = new SimulatorCommand() {
			@Override
			public void execute(WebServerSession session, com.google.gson.JsonObject command) {
				// Mock implementation
			}
		};
		webServerSessionState.getCommands().put("testCommand", mockCommand);

		Map<String, SimulatorCommand> commands = webServerSessionState.getCommands();
		assertEquals(1, commands.size(), "Commands map should contain one entry");
		assertTrue(commands.containsKey("testCommand"), "Commands map should contain 'testCommand'");
		assertEquals(mockCommand, commands.get("testCommand"), "Command should match the inserted mockCommand");
	}
}