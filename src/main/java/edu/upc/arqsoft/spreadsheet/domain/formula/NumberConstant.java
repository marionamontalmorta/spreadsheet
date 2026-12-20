package edu.upc.arqsoft.spreadsheet.domain.formula;

public class NumberConstant extends Operand implements Expression{

    private final double value;

    public NumberConstant(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public double evaluate() {
        return value;
    }
}