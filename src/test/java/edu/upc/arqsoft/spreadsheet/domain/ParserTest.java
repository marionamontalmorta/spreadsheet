package edu.upc.arqsoft.spreadsheet.domain.formula;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {
    private double calc(String formula) {
        return new Parser().parse(formula).evaluate();
    }

    @Test
    public void simpleFormula() {
        assertEquals(53, calc("=12*4+5"));
    }

    @Test
    public void precedence() {
        assertEquals(7, calc("=1+2*3"));
    }

    @Test
    public void parentheses() {
        assertEquals(9, calc("=(1+2)*3"));
    }

    @Test
    public void negativeNumber() {
        assertEquals(-2, calc("=-5+3"));
    }

    @Test
    public void syntaxError() {
        assertThrows(IllegalArgumentException.class, () -> calc("=1+*2"));
    }

    @Test
    public void missingParenthesis() {
        assertThrows(IllegalArgumentException.class, () -> calc("=(1+2"));
    }
}
