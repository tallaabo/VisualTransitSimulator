package edu.umn.cs.csci3081w.project.webserver;

import static org.mockito.Mockito.*;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for UpdateCommand.
 */
public class UpdateCommandTest {

	private UpdateCommand updateCommand;
	private VisualTransitSimulator mockSimulator;
	private WebServerSession mockSession;

	@BeforeEach
	public void setUp() {
		mockSimulator = mock(VisualTransitSimulator.class);
		mockSession = mock(WebServerSession.class);
		updateCommand = new UpdateCommand(mockSimulator);
	}

	/**
	 * Test that the execute method correctly calls the simulator's update method.
	 */
	@Test
	public void testExecute() {
		// Prepare a mock command (empty, as it is not used in this method)
		JsonObject mockCommand = new JsonObject();

		// Call the execute method
		updateCommand.execute(mockSession, mockCommand);

		// Verify that the simulator's update method was called exactly once
		verify(mockSimulator, times(1)).update();
	}
}