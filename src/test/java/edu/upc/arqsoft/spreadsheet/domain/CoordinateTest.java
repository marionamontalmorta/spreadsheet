package edu.upc.arqsoft.spreadsheet.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CoordinateTest {

    @Test
    public void parseSimpleCoordinate() {
        Coordinate coordinate = Coordinate.parse("B3");
        assertEquals("B", coordinate.getColumn());
        assertEquals(3, coordinate.getRow());
    }

    @Test
    public void parseLowercaseCoordinate() {
        Coordinate coordinate = Coordinate.parse("b3");
        assertEquals("B3", coordinate.toString());
    }

    @Test
    public void columnIndex() {
        assertEquals(1, Coordinate.parse("A1").getColumnIndex());
        assertEquals(26, Coordinate.parse("Z1").getColumnIndex());
        assertEquals(27, Coordinate.parse("AA1").getColumnIndex());
        assertEquals(28, Coordinate.parse("AB1").getColumnIndex());
    }

    @Test
    public void createFromColumnIndex() {
        assertEquals("A1", Coordinate.of(1, 1).toString());
        assertEquals("Z2", Coordinate.of(26, 2).toString());
        assertEquals("AA5", Coordinate.of(27, 5).toString());
    }

    @Test
    public void sameCoordinatesAreEqual() {
        assertTrue(Coordinate.parse("B3").equals(Coordinate.of(2, 3)));
        assertFalse(Coordinate.parse("B3").equals(Coordinate.parse("B4")));
    }

    @Test
    public void validCoordinates() {
        assertTrue(isValid("A1"));
        assertTrue(isValid("AA12"));
    }

    @Test
    public void invalidCoordinates() {
        assertFalse(isValid("A0"));
        assertFalse(isValid("1A"));
        assertFalse(isValid("A"));
        assertFalse(isValid("12"));
        assertFalse(isValid("A-1"));
    }

    private boolean isValid(String text) {
        try {
            Coordinate.parse(text);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
