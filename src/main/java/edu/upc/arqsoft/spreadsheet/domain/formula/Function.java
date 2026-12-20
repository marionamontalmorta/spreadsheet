package edu.upc.arqsoft.spreadsheet.domain.formula;

import java.util.ArrayList;
import java.util.List;

public class Function extends Operand {

    private final String name;
    private final List<Argument> arguments;

    public Function(String name, List<Argument> arguments) {
        String upperName = name.toUpperCase();
        if (!upperName.equals("SUMA") && !upperName.equals("MIN")
                && !upperName.equals("MAX") && !upperName.equals("PROMEDIO")) {
            throw new IllegalArgumentException("Unknown function: " + name);
        }
        if (arguments.isEmpty()) {
            throw new IllegalArgumentException("A function needs at least one argument");
        }
        this.name = upperName;
        this.arguments = new ArrayList<>(arguments);
    }

    public String getName() {
        return name;
    }

    public List<Argument> getArguments() {
        return arguments;
    }

    @Override
    public double evaluate() {
        List<Double> values = new ArrayList<>();
        for (Argument argument : arguments) {
            values.addAll(argument.getValues());
        }
        if (name.equals("SUMA")) {
            double total = 0;
            for (double v : values) {
                total = total + v;
            }
            return total;
        }
        if (name.equals("MAX")) {
            double max = values.get(0);
            for (double v : values) {
                if (v > max) {
                    max = v;
                }
            }
            return max;
        }
        if (name.equals("MIN")) {
            double min = values.get(0);
            for (double v : values) {
                if (v < min) {
                    min= v;
                }
            }
            return min;
        }
        if (name.equals("PROMEDIO")) {
            double l = values.size();
            double total = 0;
            for (double v : values) {
                total = total + v;
            }
            return total/l;
        }
        throw new IllegalArgumentException("Unknown function: " + name);
    }
}