package edu.upc.arqsoft.spreadsheet.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SpreadsheetTest {

    @Test
    public void setAndGetContent() {
        Spreadsheet sheet = new Spreadsheet();
        sheet.setContent(Coordinate.parse("C3"), "=A1+B1");
        assertEquals("=A1+B1", sheet.getContentAsText(Coordinate.parse("C3")));
    }

    @Test
    public void emptyCellReturnsEmptyText() {
        Spreadsheet sheet = new Spreadsheet();
        assertEquals("", sheet.getContentAsText(Coordinate.parse("A1")));
        assertTrue(sheet.isEmpty());
    }

    @Test
    public void emptyContentClearsTheCell() {
        Spreadsheet sheet = new Spreadsheet();
        sheet.setContent(Coordinate.parse("A1"), "4");
        sheet.setContent(Coordinate.parse("A1"), "");
        assertEquals("", sheet.getContentAsText(Coordinate.parse("A1")));
        assertTrue(sheet.isEmpty());
    }

    @Test
    public void maxRowAndColumn() {
        Spreadsheet sheet = new Spreadsheet();
        sheet.setContent(Coordinate.parse("B1"), "4");
        sheet.setContent(Coordinate.parse("C3"), "TOTAL");
        assertEquals(3, sheet.getMaxRow());
        assertEquals(3, sheet.getMaxColumn());
    }
}
