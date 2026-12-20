package edu.upc.arqsoft.spreadsheet.domain.formula;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExpressionTest {
    @Test
    public void singleNumber() {
        Expression e = new NumberConstant(5);
        assertEquals(5, e.evaluate());
    }

    @Test
    public void simpleAddition() {
        Expression e = new BinaryOperation(new NumberConstant(1), new Operator('+'), new NumberConstant(2));
        assertEquals(3, e.evaluate());
    }

    @Test
    public void multiplication() {
        Expression e = new BinaryOperation(new NumberConstant(2), new Operator('*'), new NumberConstant(3));
        assertEquals(6, e.evaluate());
    }

    @Test
    public void precedence() {
        Expression product = new BinaryOperation(new NumberConstant(2), new Operator('*'), new NumberConstant(3));
        Expression e = new BinaryOperation(new NumberConstant(1), new Operator('+'), product);
        assertEquals(7, e.evaluate());
    }

    @Test
    public void divisionByZero() {
        Expression e = new BinaryOperation(new NumberConstant(1), new Operator('/'), new NumberConstant(0));
        assertThrows(ArithmeticException.class, () -> e.evaluate());
    }
}
