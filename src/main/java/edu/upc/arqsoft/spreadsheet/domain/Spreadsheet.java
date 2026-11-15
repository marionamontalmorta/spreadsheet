package edu.upc.arqsoft.spreadsheet.domain;

import java.util.HashMap;
import java.util.Map;

public class Spreadsheet {

    private final Map<Coordinate, Cell> cells = new HashMap<>();

    public void setContent(Coordinate coordinate, String text) {
        if (text == null || text.isEmpty()) {
            cells.remove(coordinate);
            return;
        }
        Cell cell = cells.get(coordinate);
        if (cell == null) {
            cell = new Cell(coordinate);
            cells.put(coordinate, cell);
        }
        cell.setContent(Content.fromText(text));
    }

    public String getContentAsText(Coordinate coordinate) {
        Cell cell = cells.get(coordinate);
        if (cell == null) {
            return "";
        }
        return cell.getContentAsText();
    }

    public boolean isEmpty() {
        return cells.isEmpty();
    }

    public int getMaxRow() {
        int max = 0;
        for (Coordinate coordinate : cells.keySet()) {
            max = Math.max(max, coordinate.getRow());
        }
        return max;
    }

    public int getMaxColumn() {
        int max = 0;
        for (Coordinate coordinate : cells.keySet()) {
            max = Math.max(max, coordinate.getColumnIndex());
        }
        return max;
    }
}