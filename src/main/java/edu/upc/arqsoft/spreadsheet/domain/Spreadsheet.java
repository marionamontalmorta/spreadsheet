package edu.upc.arqsoft.spreadsheet.domain;
import java.util.Set;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;

public class Spreadsheet {

    private final Map<Coordinate, Cell> cells = new HashMap<>();
    private final Set<Coordinate> evaluating = new HashSet<>();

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
        Content oldContent = cell.getContent();
        cell.setContent(Content.fromText(text));
        try {
            getValue(coordinate);
        } catch (IllegalStateException e) {
            if (oldContent == null) {
                cells.remove(coordinate);
            } else {
                cell.setContent(oldContent);
            }
            throw e;
        } catch (RuntimeException e) {}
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

    public double getValue(Coordinate coordinate) {
        Cell cell = cells.get(coordinate);
        if (cell == null) {
            return 0;
        }
        if (evaluating.contains(coordinate)) {
            throw new IllegalStateException("Circular reference in " + coordinate);
        }
        evaluating.add(coordinate);
        try {
            return cell.getContent().getNumericValue(this);
        } finally {
            evaluating.remove(coordinate);
        }
    }
}