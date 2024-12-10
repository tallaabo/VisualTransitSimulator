package edu.umn.cs.csci3081w.project.webserver;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.Line;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * Test class for LineIssueCommand.
 */
public class LineIssueCommandTest {

	private LineIssueCommand lineIssueCommand;
	private VisualTransitSimulator mockSimulator;

	@BeforeEach
	public void setUp() {
		mockSimulator = mock(VisualTransitSimulator.class);
		lineIssueCommand = new LineIssueCommand(mockSimulator);
	}

	/**
	 * Test the execute method to ensure it injects an issue into the correct line.
	 */
	@Test
	public void testExecute() {
		// Mock data setup for lines
		Line line1 = mock(Line.class);
		when(line1.getId()).thenReturn(1);

		Line line2 = mock(Line.class);
		when(line2.getId()).thenReturn(2);

		List<Line> lines = new ArrayList<>();
		lines.add(line1);
		lines.add(line2);

		when(mockSimulator.getLines()).thenReturn(lines);

		// Create the command with the ID of the line to inject an issue
		JsonObject command = new JsonObject();
		command.addProperty("id", 2); // Inject issue into line with ID 2

		// Execute the method
		lineIssueCommand.execute(null, command);

		// Verify the correct line had createIssue called
		verify(line1, never()).createIssue(); // Line 1 should not have an issue injected
		verify(line2, times(1)).createIssue(); // Line 2 should have an issue injected
	}

	/**
	 * Test the execute method with an invalid line ID.
	 */
	@Test
	public void testExecuteInvalidLineId() {
		// Mock data setup for lines
		Line line1 = mock(Line.class);
		when(line1.getId()).thenReturn(1);

		Line line2 = mock(Line.class);
		when(line2.getId()).thenReturn(2);

		List<Line> lines = new ArrayList<>();
		lines.add(line1);
		lines.add(line2);

		when(mockSimulator.getLines()).thenReturn(lines);

		// Create the command with a non-existent line ID
		JsonObject command = new JsonObject();
		command.addProperty("id", 99); // Line ID 99 does not exist

		// Execute the method
		lineIssueCommand.execute(null, command);

		// Verify that no lines had createIssue called
		verify(line1, never()).createIssue();
		verify(line2, never()).createIssue();
	}
}