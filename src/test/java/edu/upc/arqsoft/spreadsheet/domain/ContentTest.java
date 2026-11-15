package edu.upc.arqsoft.spreadsheet.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContentTest {

    @Test
    public void numberContent() {
        Content content = Content.fromText("4");
        assertEquals("NumericalContent", content.getClass().getSimpleName());
        assertEquals("4", content.getTextualRepresentation());
    }

    @Test
    public void decimalNumberContent() {
        Content content = Content.fromText("-1.5");
        assertEquals("NumericalContent", content.getClass().getSimpleName());
        assertEquals("-1.5", content.getTextualRepresentation());
    }

    @Test
    public void textContent() {
        Content content = Content.fromText("TOTAL");
        assertEquals("TextContent", content.getClass().getSimpleName());
        assertEquals("TOTAL", content.getTextualRepresentation());
    }

    @Test
    public void textThatStartsWithNumberIsText() {
        Content content = Content.fromText("12abc");
        assertEquals("TextContent", content.getClass().getSimpleName());
    }

    @Test
    public void formulaContent() {
        Content content = Content.fromText("=A1+B1");
        assertEquals("Formula", content.getClass().getSimpleName());
        assertEquals("=A1+B1", content.getTextualRepresentation());
    }
}
