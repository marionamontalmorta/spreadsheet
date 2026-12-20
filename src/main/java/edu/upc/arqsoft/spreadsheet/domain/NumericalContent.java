package edu.upc.arqsoft.spreadsheet.domain;

public class NumericalContent extends Content {

    private final double number;

    public NumericalContent(double number) {
        this.number = number;
    }

    public double getNumber() {
        return number;
    }

    @Override
    public String getTextualRepresentation() {
        if (number % 1 == 0) {
            return String.valueOf((long) number);
        }
        return String.valueOf(number);
    }

    @Override
    public double getNumericValue(Spreadsheet spreadsheet) {
        return number;
    }

}