package edu.upc.arqsoft.spreadsheet.domain;

public class Formula extends Content {

    private final String expression;

    public Formula(String expression) {
        this.expression = expression;
    }

    public String getExpression() {
        return expression;
    }

    @Override
    public String getTextualRepresentation() {
        return expression;
    }
}