package edu.upc.arqsoft.spreadsheet.domain.formula;

public class Operator {

    private final char symbol;

    public Operator(char symbol) {
        if (symbol != '+' && symbol != '-' && symbol != '*' && symbol != '/') {
            throw new IllegalArgumentException("Invalid operator: " + symbol);
        }
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }
}