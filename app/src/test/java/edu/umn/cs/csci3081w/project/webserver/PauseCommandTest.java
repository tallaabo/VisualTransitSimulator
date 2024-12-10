package edu.umn.cs.csci3081w.project.webserver;

import static org.mockito.Mockito.*;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for PauseCommand.
 */
public class PauseCommandTest {

	private PauseCommand pauseCommand;
	private VisualTransitSimulator mockSimulator;

	@BeforeEach
	public void setUp() {
		mockSimulator = mock(VisualTransitSimulator.class);
		pauseCommand = new PauseCommand(mockSimulator);
	}

	/**
	 * Test the execute method to ensure it calls togglePause on the simulator.
	 */
	@Test
	public void testExecute() {
		// Mock command and session (not used directly in this class but passed as parameters)
		JsonObject mockCommand = new JsonObject();
		WebServerSession mockSession = mock(WebServerSession.class);

		// Execute the PauseCommand
		pauseCommand.execute(mockSession, mockCommand);

		// Verify that togglePause was called on the simulator
		verify(mockSimulator, times(1)).togglePause();
	}
}