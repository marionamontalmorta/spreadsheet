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
}