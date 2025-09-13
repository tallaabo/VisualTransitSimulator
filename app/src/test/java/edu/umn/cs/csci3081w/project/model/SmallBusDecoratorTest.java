package edu.umn.cs.csci3081w.project.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.awt.Color;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SmallBusDecoratorTest {

    private Vehicle mockVehicle;
    private SmallBusDecorator smallBusDecorator;

    @BeforeEach
    public void setUp() {
        mockVehicle = mock(Vehicle.class);

        when(mockVehicle.getId()).thenReturn(1);
        when(mockVehicle.getLine()).thenReturn(mock(Line.class));
        when(mockVehicle.getCapacity()).thenReturn(30);
        when(mockVehicle.getSpeed()).thenReturn(15.0);
        when(mockVehicle.getColor()).thenReturn(new Color(100, 100, 100));

        smallBusDecorator = new SmallBusDecorator(mockVehicle);
    }

    @Test
    public void testSetTransparent() {
        smallBusDecorator.setTransparent();
        Color color = smallBusDecorator.getColor();
        assertEquals(155, color.getAlpha());
    }

    @Test
    public void testResetTransparent() {
        smallBusDecorator.setTransparent();
        smallBusDecorator.resetTransparent();
        Color color = smallBusDecorator.getColor();
        assertEquals(255, color.getAlpha());
    }

    @Test
    public void testGetColor() {
        Color color = smallBusDecorator.getColor();
        assertEquals(122, color.getRed());
        assertEquals(0, color.getGreen());
        assertEquals(25, color.getBlue());
        assertEquals(255, color.getAlpha());
    }

    @Test
    public void testMove() {
        smallBusDecorator.move();
        verify(mockVehicle).move();
    }

    @Test
    public void testUpdate() {
        smallBusDecorator.update();
        verify(mockVehicle).update();
    }

    @Test
    public void testGetCurrentCO2Emission() {
        when(mockVehicle.getCurrentCO2Emission()).thenReturn(40);
        int co2 = smallBusDecorator.getCurrentCO2Emission();
        assertEquals(40, co2);
    }

    @Test
    public void testReport() {
        PrintStream mockPrintStream = mock(PrintStream.class);
        smallBusDecorator.report(mockPrintStream);
        verify(mockVehicle).report(mockPrintStream);
    }

    @Test
    public void testGetId() {
        assertEquals(1, smallBusDecorator.getId());
    }

    @Test
    public void testGetCapacity() {
        assertEquals(30, smallBusDecorator.getCapacity());
    }

    @Test
    public void testGetSpeed() {
        assertEquals(15.0, smallBusDecorator.getSpeed());
    }

    @Test
    public void testLoadPassenger() {
        Passenger mockPassenger = mock(Passenger.class);
        when(mockVehicle.loadPassenger(mockPassenger)).thenReturn(1);
        assertEquals(1, smallBusDecorator.loadPassenger(mockPassenger));
    }

    @Test
    public void testIsTripComplete() {
        when(mockVehicle.isTripComplete()).thenReturn(true);
        assertEquals(true, smallBusDecorator.isTripComplete());
    }

    @Test
    public void testGetLine() {
        assertEquals(mockVehicle.getLine(), smallBusDecorator.getLine());
    }

    @Test
    public void testGetNextStop() {
        Stop mockStop = mock(Stop.class);
        when(mockVehicle.getNextStop()).thenReturn(mockStop);
        assertEquals(mockStop, smallBusDecorator.getNextStop());
    }

    @Test
    public void testGetDistanceRemaining() {
        when(mockVehicle.getDistanceRemaining()).thenReturn(80.0);
        assertEquals(80.0, smallBusDecorator.getDistanceRemaining());
    }

    @Test
    public void testProvideInfo() {
        when(mockVehicle.provideInfo()).thenReturn(true);
        assertEquals(true, smallBusDecorator.provideInfo());
    }

    @Test
    public void testSetVehicleSubject() {
        VehicleConcreteSubject mockSubject = mock(VehicleConcreteSubject.class);
        smallBusDecorator.setVehicleSubject(mockSubject);
        verify(mockVehicle).setVehicleSubject(mockSubject);
    }
}
