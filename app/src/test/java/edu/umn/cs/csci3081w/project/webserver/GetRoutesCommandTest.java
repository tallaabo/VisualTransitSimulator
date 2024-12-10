package edu.umn.cs.csci3081w.project.webserver;

import static org.mockito.Mockito.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import edu.umn.cs.csci3081w.project.model.Line;
import edu.umn.cs.csci3081w.project.model.Route;
import edu.umn.cs.csci3081w.project.model.Stop;
import edu.umn.cs.csci3081w.project.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GetRoutesCommandTest {

	private GetRoutesCommand getRoutesCommand;
	private VisualTransitSimulator mockSimulator;
	private WebServerSession mockSession;

	@BeforeEach
	void setUp() {
		mockSimulator = mock(VisualTransitSimulator.class);
		mockSession = mock(WebServerSession.class);
		getRoutesCommand = new GetRoutesCommand(mockSimulator);
	}

	@Test
	void testExecute() {
		// Mocking stops for the routes
		Stop stop1 = new Stop(1, "Stop 1", new Position(-93.243774, 44.972392));
		Stop stop2 = new Stop(2, "Stop 2", new Position(-93.235071, 44.973580));
		List<Stop> stops = new ArrayList<>();
		stops.add(stop1);
		stops.add(stop2);

		// Mocking outbound and inbound routes
		Route outboundRoute = mock(Route.class);
		when(outboundRoute.getId()).thenReturn(1);
		when(outboundRoute.getStops()).thenReturn(stops);

		Route inboundRoute = mock(Route.class);
		when(inboundRoute.getId()).thenReturn(2);
		when(inboundRoute.getStops()).thenReturn(stops);

		// Mocking a line with routes
		Line line = mock(Line.class);
		when(line.getOutboundRoute()).thenReturn(outboundRoute);
		when(line.getInboundRoute()).thenReturn(inboundRoute);

		// Mocking the simulator to return the line
		List<Line> lines = new ArrayList<>();
		lines.add(line);
		when(mockSimulator.getLines()).thenReturn(lines);

		// Creating the command JSON object
		JsonObject command = new JsonObject();

		// Execute the command
		getRoutesCommand.execute(mockSession, command);

		// Capture the JSON sent to the session
		ArgumentCaptor<JsonObject> captor = ArgumentCaptor.forClass(JsonObject.class);
		verify(mockSession).sendJson(captor.capture());
		JsonObject sentJson = captor.getValue();

		// Assertions on the sent JSON
		assertEquals("updateRoutes", sentJson.get("command").getAsString());
		JsonArray routesArray = sentJson.getAsJsonArray("routes");
		assertEquals(2, routesArray.size()); // One outbound and one inbound route

		// Verifying the first route (outbound)
		JsonObject routeJson = routesArray.get(0).getAsJsonObject();
		assertEquals(1, routeJson.get("id").getAsInt());
		JsonArray stopsArray = routeJson.getAsJsonArray("stops");
		assertEquals(2, stopsArray.size());

		// Verifying the first stop in the route
		JsonObject stopJson = stopsArray.get(0).getAsJsonObject();
		assertEquals(1, stopJson.get("id").getAsInt());
		assertEquals(0, stopJson.get("numPeople").getAsInt());
		JsonObject positionJson = stopJson.getAsJsonObject("position");
		assertEquals(-93.243774, positionJson.get("longitude").getAsDouble());
		assertEquals(44.972392, positionJson.get("latitude").getAsDouble());
	}

	@Test
	void testGetRouteJsonObject() throws Exception {
		// Mocking stops for the route
		Stop stop1 = new Stop(1, "Stop 1", new Position(-93.243774, 44.972392));
		Stop stop2 = new Stop(2, "Stop 2", new Position(-93.235071, 44.973580));
		List<Stop> stops = new ArrayList<>();
		stops.add(stop1);
		stops.add(stop2);

		// Mocking a route
		Route route = mock(Route.class);
		when(route.getId()).thenReturn(1);
		when(route.getStops()).thenReturn(stops);

		// Using the private method through reflection (if necessary)
		JsonObject routeJson = invokeGetRouteJsonObject(getRoutesCommand, route);

		// Assertions
		assertEquals(1, routeJson.get("id").getAsInt());
		JsonArray stopsArray = routeJson.getAsJsonArray("stops");
		assertEquals(2, stopsArray.size());

		JsonObject stopJson = stopsArray.get(0).getAsJsonObject();
		assertEquals(1, stopJson.get("id").getAsInt());
		assertEquals(0, stopJson.get("numPeople").getAsInt());
		JsonObject positionJson = stopJson.getAsJsonObject("position");
		assertEquals(-93.243774, positionJson.get("longitude").getAsDouble());
		assertEquals(44.972392, positionJson.get("latitude").getAsDouble());
	}

	// Helper method to access private methods via reflection
	private JsonObject invokeGetRouteJsonObject(GetRoutesCommand command, Route route) throws Exception {
		java.lang.reflect.Method method = GetRoutesCommand.class.getDeclaredMethod("getRouteJsonObject", Route.class);
		method.setAccessible(true);
		return (JsonObject) method.invoke(command, route);
	}

}