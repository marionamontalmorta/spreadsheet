package edu.upc.arqsoft.spreadsheet.domain.formula;

import java.util.List;

public abstract class Operand extends Argument implements Expression{
    @Override
    public List<Double> getValues() {
        return List.of(evaluate());
    }
}