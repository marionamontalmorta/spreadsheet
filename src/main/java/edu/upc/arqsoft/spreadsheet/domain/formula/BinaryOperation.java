package edu.upc.arqsoft.spreadsheet.domain.formula;

public class BinaryOperation extends Operand {

    private final Expression left;
    private final Operator operator;
    private final Expression right;

    public BinaryOperation(Expression left, Operator operator, Expression right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    @Override
    public double evaluate() {
        double leftValue = left.evaluate();
        double rightValue = right.evaluate();
        return operator.apply(leftValue, rightValue);
    }
}