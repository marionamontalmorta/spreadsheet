package edu.upc.arqsoft.spreadsheet.storage;

import edu.upc.arqsoft.spreadsheet.domain.Coordinate;
import edu.upc.arqsoft.spreadsheet.domain.Spreadsheet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class S2VStorage {

    public void save(Spreadsheet spreadsheet, String path) throws IOException {
        List<String> lines = new ArrayList<>();
        for (int row = 1; row <= spreadsheet.getMaxRow(); row++) {
            lines.add(buildLine(spreadsheet, row));
        }
        Files.write(Path.of(path), lines);
    }

    public Spreadsheet load(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path));
        Spreadsheet spreadsheet = new Spreadsheet();
        for (int i = 0; i < lines.size(); i++) {
            String[] elements = lines.get(i).split(";");
            for (int j = 0; j < elements.length; j++) {
                String text = elements[j];
                if (!text.isEmpty()) {
                    if (text.startsWith("=")) {
                        text = text.replace(",", ";");
                    }
                    spreadsheet.setContent(Coordinate.of(j + 1, i + 1), text);
                }
            }
        }
        return spreadsheet;
    }

    public boolean fileExists(String path) {
        return Files.exists(Path.of(path));
    }

    private String buildLine(Spreadsheet spreadsheet, int row) {
        int lastColumn = lastColumnWithContent(spreadsheet, row);
        String line = "";
        for (int column = 1; column <= lastColumn; column++) {
            if (column > 1) {
                line = line + ";";
            }
            String text = spreadsheet.getContentAsText(Coordinate.of(column, row));
            if (text.startsWith("=")) {
                text = text.replace(";", ",");
            }
            line = line + text;
        }
        return line;
    }

    private int lastColumnWithContent(Spreadsheet spreadsheet, int row) {
        int column = spreadsheet.getMaxColumn();
        while (column > 0 && spreadsheet.getContentAsText(Coordinate.of(column, row)).isEmpty()) {
            column--;
        }
        return column;
    }
}
