package edu.upc.arqsoft.spreadsheet.ui;

import edu.upc.arqsoft.spreadsheet.controller.SpreadsheetController;

import java.io.IOException;
import java.util.Scanner;

public class TextUI {

    private static final int CELL_WIDTH = 12;

    private final SpreadsheetController controller = new SpreadsheetController();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        boolean exit = false;
        while (!exit) {
            showMenu();
            String option = ask("Option: ");
            try {
                if (option.equals("1")) {
                    createSpreadsheet();
                } else if (option.equals("2")) {
                    loadSpreadsheet();
                } else if (option.equals("3")) {
                    saveSpreadsheet();
                } else if (option.equals("4")) {
                    editCell();
                } else if (option.equals("5")) {
                    viewCell();
                } else if (option.equals("6")) {
                    showSpreadsheet();
                } else if (option.equals("7")) {
                    viewCellValue();
                } else if (option.equals("8")) {
                    showSpreadsheetValues();
                } else if (option.equals("0")) {
                    exit = true;
                } else {
                    System.out.println("Unknown option.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Bye! See u later alligator");
    }

    private void showMenu() {
        System.out.println();
        System.out.println("===== SPREADSHEET =====");
        System.out.println("1. Create a new spreadsheet");
        System.out.println("2. Load a spreadsheet (S2V)");
        System.out.println("3. Save the spreadsheet (S2V)");
        System.out.println("4. Edit a cell");
        System.out.println("5. View the content of a cell");
        System.out.println("6. Show the spreadsheet");
        System.out.println("7. Show the value of a cell");
        System.out.println("8. Show all the spreadsheet values in table shape");
        System.out.println("0. Exit");
    }

    private void createSpreadsheet() {
        if (!confirmDiscardChanges()) {
            return;
        }
        controller.createSpreadsheet();
        System.out.println("New spreadsheet created.");
    }

    private void loadSpreadsheet() {
        if (!confirmDiscardChanges()) {
            return;
        }
        String path = ask("File path: ");
        try {
            controller.loadSpreadsheet(path);
            System.out.println("Spreadsheet loaded.");
        } catch (IOException e) {
            System.out.println("Error: the file cannot be read: " + path);
        }
    }

    private void saveSpreadsheet() {
        if (!checkSpreadsheetOpen()) {
            return;
        }
        String path = ask("File path: ");
        if (controller.fileExists(path)) {
            String answer = ask("The file already exists. Overwrite it? (y/n): ");
            if (!answer.equalsIgnoreCase("y")) {
                System.out.println("The spreadsheet has not been saved.");
                return;
            }
        }
        try {
            controller.saveSpreadsheet(path);
            System.out.println("Spreadsheet saved.");
        } catch (IOException e) {
            System.out.println("Error: the file cannot be written: " + path);
        }
    }

    private void editCell() {
        if (!checkSpreadsheetOpen()) {
            return;
        }
        String coordinate = ask("Cell (e.g. A1): ");
        String currentContent = controller.getCellContent(coordinate);
        if (!currentContent.isEmpty()) {
            System.out.println("Current content: " + currentContent);
        }
        String content = ask("New content (leave empty to clear the cell): ");
        controller.setCellContent(coordinate, content);
        System.out.println("Cell " + coordinate.toUpperCase() + " updated.");
    }

    private void viewCell() {
        if (!checkSpreadsheetOpen()) {
            return;
        }
        String coordinate = ask("Cell (e.g. A1): ");
        String content = controller.getCellContent(coordinate);
        if (content.isEmpty()) {
            System.out.println("The cell " + coordinate.toUpperCase() + " is empty.");
        } else {
            System.out.println("Content of " + coordinate.toUpperCase() + ": " + content);
        }
    }

    private void showSpreadsheet() {
        if (!checkSpreadsheetOpen()) {
            return;
        }
        if (controller.isSpreadsheetEmpty()) {
            System.out.println("The spreadsheet is empty.");
            return;
        }
        String header = pad("");
        for (int column = 1; column <= controller.getMaxColumn(); column++) {
            header = header + pad(controller.getColumnName(column));
        }
        System.out.println(header);
        for (int row = 1; row <= controller.getMaxRow(); row++) {
            String line = pad(String.valueOf(row));
            for (int column = 1; column <= controller.getMaxColumn(); column++) {
                line = line + pad(controller.getCellContent(column, row));
            }
            System.out.println(line);
        }
    }

    private boolean checkSpreadsheetOpen() {
        if (!controller.hasSpreadsheet()) {
            System.out.println("No spreadsheet is open. Create or load one first.");
            return false;
        }
        return true;
    }

    private boolean confirmDiscardChanges() {
        if (!controller.hasUnsavedChanges()) {
            return true;
        }
        String answer = ask("There are unsaved changes that will be lost. Continue? (y/n): ");
        return answer.equalsIgnoreCase("y");
    }

    private String ask(String question) {
        System.out.print(question);
        return scanner.nextLine().trim();
    }

    private String pad(String text) {
        if (text.length() >= CELL_WIDTH) {
            text = text.substring(0, CELL_WIDTH - 1);
        }
        String result = text;
        while (result.length() < CELL_WIDTH) {
            result = result + " ";
        }
        return result;
    }

    private void viewCellValue() {
        if (!checkSpreadsheetOpen()) {
            return;
        }
        String coordinate = ask("Cell (e.g. A1): ");
        String value = controller.getCellValue(coordinate);
        if (value.isEmpty()) {
            System.out.println("The cell " + coordinate.toUpperCase() + " is empty.");
        } else {
            System.out.println("Value of " + coordinate.toUpperCase() + ": " + value);
        }
    }

    private void showSpreadsheetValues() {
        if (!checkSpreadsheetOpen()) {
            return;
        }
        if (controller.isSpreadsheetEmpty()) {
            System.out.println("The spreadsheet is empty.");
            return;
        }
        String header = pad("");
        for (int column = 1; column <= controller.getMaxColumn(); column++) {
            header = header + pad(controller.getColumnName(column));
        }
        System.out.println(header);
        for (int row = 1; row <= controller.getMaxRow(); row++) {
            String line = pad(String.valueOf(row));
            for (int column = 1; column <= controller.getMaxColumn(); column++) {
                line = line + pad(controller.getCellValue(column, row));
            }
            System.out.println(line);
        }
    }
}
