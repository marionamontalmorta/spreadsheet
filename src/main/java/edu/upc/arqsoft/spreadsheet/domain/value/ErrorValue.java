package edu.upc.arqsoft.spreadsheet.domain.value;

public class ErrorValue extends Value {

    private final String message;

    public ErrorValue(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "#ERROR";
    }
}