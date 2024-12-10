package edu.umn.cs.csci3081w.project.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.Line;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.List;

/**
 * Test class for InitLinesCommand.
 */
public class InitLinesCommandTest {

	private InitLinesCommand initLinesCommand;
	private VisualTransitSimulator mockSimulator;
	private WebServerSession mockSession;

	@BeforeEach
	public void setUp() {
		mockSimulator = mock(VisualTransitSimulator.class);
		mockSession = mock(WebServerSession.class);
		initLinesCommand = new InitLinesCommand(mockSimulator);
	}

	/**
	 * Test the execute method to ensure it sends the correct JSON data for lines initialization.
	 */
	@Test
	public void testExecute() {
		// Mock data setup for lines
		Line line1 = mock(Line.class);
		when(line1.getId()).thenReturn(1);
		when(line1.getName()).thenReturn("Line 1");
		when(line1.getType()).thenReturn("BUS_LINE");

		Line line2 = mock(Line.class);
		when(line2.getId()).thenReturn(2);
		when(line2.getName()).thenReturn("Line 2");
		when(line2.getType()).thenReturn("TRAIN_LINE");

		List<Line> lines = new ArrayList<>();
		lines.add(line1);
		lines.add(line2);

		when(mockSimulator.getLines()).thenReturn(lines);

		JsonObject command = new JsonObject(); // Command input can be empty for this test

		// Execute the method
		initLinesCommand.execute(mockSession, command);

		// Capture the JSON sent to the session
		ArgumentCaptor<JsonObject> captor = ArgumentCaptor.forClass(JsonObject.class);
		verify(mockSession).sendJson(captor.capture());
		JsonObject sentJson = captor.getValue();

		// Assertions for the sent JSON
		assertEquals("initLines", sentJson.get("command").getAsString());
		assertEquals(2, sentJson.get("numLines").getAsInt());

		JsonArray linesArray = sentJson.getAsJsonArray("lines");
		assertEquals(2, linesArray.size());

		// Verify Line 1 JSON
		JsonObject line1Json = linesArray.get(0).getAsJsonObject();
		assertEquals(1, line1Json.get("id").getAsInt());
		assertEquals("Line 1", line1Json.get("name").getAsString());
		assertEquals("BUS_LINE", line1Json.get("type").getAsString());

		// Verify Line 2 JSON
		JsonObject line2Json = linesArray.get(1).getAsJsonObject();
		assertEquals(2, line2Json.get("id").getAsInt());
		assertEquals("Line 2", line2Json.get("name").getAsString());
		assertEquals("TRAIN_LINE", line2Json.get("type").getAsString());
	}
}