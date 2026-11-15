package edu.upc.arqsoft.spreadsheet.controller;

import edu.upc.arqsoft.spreadsheet.domain.Coordinate;
import edu.upc.arqsoft.spreadsheet.domain.Spreadsheet;
import edu.upc.arqsoft.spreadsheet.storage.S2VStorage;

import java.io.IOException;

public class SpreadsheetController {

    private Spreadsheet spreadsheet;
    private final S2VStorage storage = new S2VStorage();
    private boolean unsavedChanges = false;

    public boolean hasSpreadsheet() {
        return spreadsheet != null;
    }

    public boolean hasUnsavedChanges() {
        return unsavedChanges;
    }

    public void createSpreadsheet() {
        spreadsheet = new Spreadsheet();
        unsavedChanges = false;
    }

    public void loadSpreadsheet(String path) throws IOException {
        Spreadsheet loaded = storage.load(path);
        spreadsheet = loaded;
        unsavedChanges = false;
    }

    public void saveSpreadsheet(String path) throws IOException {
        checkSpreadsheet();
        storage.save(spreadsheet, path);
        unsavedChanges = false;
    }

    public boolean fileExists(String path) {
        return storage.fileExists(path);
    }

    public void setCellContent(String coordinate, String content) {
        checkSpreadsheet();
        spreadsheet.setContent(Coordinate.parse(coordinate), content);
        unsavedChanges = true;
    }

    public String getCellContent(String coordinate) {
        checkSpreadsheet();
        return spreadsheet.getContentAsText(Coordinate.parse(coordinate));
    }

    public String getCellContent(int column, int row) {
        checkSpreadsheet();
        return spreadsheet.getContentAsText(Coordinate.of(column, row));
    }

    public boolean isSpreadsheetEmpty() {
        checkSpreadsheet();
        return spreadsheet.isEmpty();
    }

    public int getMaxRow() {
        checkSpreadsheet();
        return spreadsheet.getMaxRow();
    }

    public int getMaxColumn() {
        checkSpreadsheet();
        return spreadsheet.getMaxColumn();
    }

    public String getColumnName(int column) {
        return Coordinate.of(column, 1).getColumn();
    }

    private void checkSpreadsheet() {
        if (spreadsheet == null) {
            throw new IllegalStateException("No spreadsheet is open. Create or load one first.");
        }
    }
}
