package edu.upc.arqsoft.spreadsheet.domain.formula;
import edu.upc.arqsoft.spreadsheet.domain.Spreadsheet;
import edu.upc.arqsoft.spreadsheet.domain.Coordinate;

import java.util.List;
import java.util.ArrayList;

public class Parser {

    private List<String> tokens;
    private int pos;
    private final Spreadsheet spreadsheet;

    public Expression parse(String formula) {
        String text = formula.startsWith("=") ? formula.substring(1) : formula;
        tokens = new Tokenizer().tokenize(text);
        pos = 0;
        Expression result = parseExpression();
        if (pos < tokens.size()) {
            throw new IllegalArgumentException("Syntax error near: " + tokens.get(pos));
        }
        return result;
    }

    private Expression parseExpression() {
        Expression left = parseTerm();
        while (peek("+") || peek("-")) {
            String op = next();
            Expression right = parseTerm();
            left = new BinaryOperation(left, new Operator(op.charAt(0)), right);
        }
        return left;
    }

    private Expression parseTerm() {
        Expression left = parseFactor();
        while (peek("*") || peek("/")) {
            String op = next();
            Expression right = parseTerm();
            left = new BinaryOperation(left, new Operator(op.charAt(0)), right);
        }
        return left;
    }

    private Expression parseFactor() {
        if (pos >= tokens.size()) {
            throw new IllegalArgumentException("Syntax error: formula ends too early");
        }
        String token = next();
        if (Character.isDigit(token.charAt(0)) || token.charAt(0) == '.') {
            return new NumberConstant(Double.parseDouble(token));
        }
        if (token.equals("(")) {
            Expression inside = parseExpression();
            expect(")");
            return inside;
        }
        if (token.equals("-")) {
            return new BinaryOperation(new NumberConstant(0), new Operator('-'), parseFactor());
        }
        if (Character.isLetter(token.charAt(0))) {
            if (peek("(")) {
                next();
                List<Argument> arguments = new ArrayList<>();
                arguments.add(parseArgument());
                while (peek(";")) {
                    next();
                    arguments.add(parseArgument());
                }
                expect(")");
                return new Function(token, arguments);
            }
            return new CellReference(Coordinate.parse(token), spreadsheet);
        }
        throw new IllegalArgumentException("Syntax error near: " + token);
    }

    private Argument parseArgument() {
        if (pos + 1 < tokens.size() && tokens.get(pos + 1).equals(":")) {
            Coordinate from = Coordinate.parse(next());
            next();
            Coordinate to = Coordinate.parse(next());
            return new Range(from, to, spreadsheet);
        }
        return (Argument) parseExpression();
    }

    private boolean peek(String expected) {
        return pos < tokens.size() && tokens.get(pos).equals(expected);
    }

    private String next() {
        String token = tokens.get(pos);
        pos++;
        return token;
    }

    private void expect(String expected) {
        if (!peek(expected)) {
            throw new IllegalArgumentException("Syntax error: expected " + expected);
        }
        pos++;
    }

    public Parser(Spreadsheet spreadsheet) {
        this.spreadsheet = spreadsheet;
    }

    public Parser() {
        this.spreadsheet = null;
    }
}