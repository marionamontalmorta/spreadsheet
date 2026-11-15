package edu.upc.arqsoft.spreadsheet.domain.formula;

public class NumberConstant extends Operand {

    private final double value;

    public NumberConstant(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }
}