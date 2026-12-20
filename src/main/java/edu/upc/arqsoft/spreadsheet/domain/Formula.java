package edu.upc.arqsoft.spreadsheet.domain;
import edu.upc.arqsoft.spreadsheet.domain.formula.Parser;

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

    @Override
    public double getNumericValue(Spreadsheet spreadsheet) {
        return new Parser(spreadsheet).parse(expression).evaluate();
    }
}