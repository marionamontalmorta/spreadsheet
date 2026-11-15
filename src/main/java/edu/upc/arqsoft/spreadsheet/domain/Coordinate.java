package edu.upc.arqsoft.spreadsheet.domain;

import java.util.Objects;

public class Coordinate {

    private final String column;
    private final int row;

    public Coordinate(String column, int row) {
        if (column == null || column.isEmpty()) {
            throw new IllegalArgumentException("Invalid column: " + column);
        }
        for (char c : column.toCharArray()) {
            if (c < 'A' || c > 'Z') {
                throw new IllegalArgumentException("Invalid column: " + column);
            }
        }
        if (row < 1) {
            throw new IllegalArgumentException("Invalid row: " + row);
        }
        this.column = column;
        this.row = row;
    }

    public static Coordinate parse(String text) {
        String upper = text.trim().toUpperCase();
        String column = "";
        String rowText = "";

        for (char c : upper.toCharArray()) {
            if (Character.isLetter(c) && rowText.isEmpty()) {
                column = column + c;
            } else if (Character.isDigit(c)) {
                rowText = rowText + c;
            } else {
                throw new IllegalArgumentException("Invalid coordinate: " + text);
            }
        }
        if (column.isEmpty() || rowText.isEmpty()) {
            throw new IllegalArgumentException("Invalid coordinate: " + text);
        }
        return new Coordinate(column, Integer.parseInt(rowText));
    }

    public static Coordinate of(int columnIndex, int row) {
        return new Coordinate(columnName(columnIndex), row);
    }

    public String getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    public int getColumnIndex() {
        int index = 0;
        for (char c : column.toCharArray()) {
            int letterValue = c - 'A' + 1;
            index = index * 26 + letterValue;
        }
        return index;
    }

    private static String columnName(int columnIndex) {
        if (columnIndex < 1) {
            throw new IllegalArgumentException("Invalid column index: " + columnIndex);
        }
        String name = "";
        int n = columnIndex;
        while (n > 0) {
            int remainder = (n - 1) % 26;
            name = (char) ('A' + remainder) + name;
            n = (n - 1) / 26;
        }
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coordinate that = (Coordinate) o;
        return row == that.row && Objects.equals(column, that.column);
    }

    @Override
    public int hashCode() {
        return Objects.hash(column, row);
    }

    @Override
    public String toString() {
        return column + row;
    }
}