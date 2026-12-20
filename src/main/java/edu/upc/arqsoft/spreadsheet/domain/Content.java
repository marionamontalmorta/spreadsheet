package edu.upc.arqsoft.spreadsheet.domain;

public abstract class Content {

    public abstract String getTextualRepresentation();

    public static Content fromText(String text) {
        if (text.startsWith("=")) {
            return new Formula(text);
        }
        if (isNumber(text)) {
            return new NumericalContent(Double.parseDouble(text));
        }
        return new TextContent(text);
    }

    private static boolean isNumber(String text) {
        if (text.isEmpty()) {
            return false;
        }
        int start = 0;
        if (text.charAt(0) == '-' || text.charAt(0) == '+') {
            start = 1;
        }
        if (!Character.isDigit(text.charAt(text.length() - 1))) {
            return false;
        }
        boolean dotFound = false;
        for (int i = start; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '.') {
                if (dotFound) {
                    return false;
                }
                dotFound = true;
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return getTextualRepresentation();
    }

    public abstract double getNumericValue(Spreadsheet spreadsheet);
}