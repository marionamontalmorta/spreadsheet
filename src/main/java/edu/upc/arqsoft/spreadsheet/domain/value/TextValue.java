package edu.upc.arqsoft.spreadsheet.domain.value;

public class TextValue extends Value {

    private final String text;

    public TextValue(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return text;
    }
}