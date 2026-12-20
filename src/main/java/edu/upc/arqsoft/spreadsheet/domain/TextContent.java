package edu.upc.arqsoft.spreadsheet.domain;

public class TextContent extends Content {

    private final String text;

    public TextContent(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String getTextualRepresentation() {
        return text;
    }

    @Override
    public double getNumericValue(Spreadsheet spreadsheet) {
        throw new IllegalArgumentException("The text '" + text + "' is not a number");
    }
}