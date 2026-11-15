package edu.upc.arqsoft.spreadsheet.storage;

import edu.upc.arqsoft.spreadsheet.domain.Coordinate;
import edu.upc.arqsoft.spreadsheet.domain.Spreadsheet;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class S2VStorageTest {

    private Spreadsheet exampleSpreadsheet() {
        Spreadsheet sheet = new Spreadsheet();
        sheet.setContent(Coordinate.parse("A1"), "=C1+C2");
        sheet.setContent(Coordinate.parse("B1"), "4");
        sheet.setContent(Coordinate.parse("C1"), "1");
        sheet.setContent(Coordinate.parse("C2"), "2");
        sheet.setContent(Coordinate.parse("B3"), "TOTAL");
        sheet.setContent(Coordinate.parse("C3"), "=A1+B1");
        return sheet;
    }

    @Test
    public void saveExampleFromStatement() throws IOException {
        Path file = Files.createTempFile("example", ".s2v");
        S2VStorage storage = new S2VStorage();
        storage.save(exampleSpreadsheet(), file.toString());

        List<String> lines = Files.readAllLines(file);
        assertEquals(3, lines.size());
        assertEquals("=C1+C2;4;1", lines.get(0));
        assertEquals(";;2", lines.get(1));
        assertEquals(";TOTAL;=A1+B1", lines.get(2));
    }

    @Test
    public void loadExampleFromStatement() throws IOException {
        Path file = Files.createTempFile("example", ".s2v");
        List<String> lines = new ArrayList<>();
        lines.add("=C1+C2;4;1");
        lines.add(";;2");
        lines.add(";TOTAL;=A1+B1");
        Files.write(file, lines);

        S2VStorage storage = new S2VStorage();
        Spreadsheet sheet = storage.load(file.toString());
        assertEquals("=C1+C2", sheet.getContentAsText(Coordinate.parse("A1")));
        assertEquals("4", sheet.getContentAsText(Coordinate.parse("B1")));
        assertEquals("", sheet.getContentAsText(Coordinate.parse("A2")));
        assertEquals("2", sheet.getContentAsText(Coordinate.parse("C2")));
        assertEquals("TOTAL", sheet.getContentAsText(Coordinate.parse("B3")));
        assertEquals("=A1+B1", sheet.getContentAsText(Coordinate.parse("C3")));
    }

    @Test
    public void saveAndLoadGivesTheSameSpreadsheet() throws IOException {
        Path file = Files.createTempFile("example", ".s2v");
        S2VStorage storage = new S2VStorage();
        storage.save(exampleSpreadsheet(), file.toString());

        Spreadsheet loaded = storage.load(file.toString());
        assertEquals(3, loaded.getMaxRow());
        assertEquals(3, loaded.getMaxColumn());
        assertEquals("=C1+C2", loaded.getContentAsText(Coordinate.parse("A1")));
        assertEquals("TOTAL", loaded.getContentAsText(Coordinate.parse("B3")));
    }

    @Test
    public void functionArgumentsUseCommaInTheFile() throws IOException {
        Path file = Files.createTempFile("function", ".s2v");
        Spreadsheet sheet = new Spreadsheet();
        sheet.setContent(Coordinate.parse("A1"), "=SUMA(B1;C1;3)");

        S2VStorage storage = new S2VStorage();
        storage.save(sheet, file.toString());
        List<String> lines = Files.readAllLines(file);
        assertEquals("=SUMA(B1,C1,3)", lines.get(0));

        Spreadsheet loaded = storage.load(file.toString());
        assertEquals("=SUMA(B1;C1;3)", loaded.getContentAsText(Coordinate.parse("A1")));
    }
}
