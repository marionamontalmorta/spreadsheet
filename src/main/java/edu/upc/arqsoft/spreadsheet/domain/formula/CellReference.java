package edu.upc.arqsoft.spreadsheet.domain.formula;

import edu.upc.arqsoft.spreadsheet.domain.Coordinate;

public class CellReference extends Operand {

    private final Coordinate coordinate;

    public CellReference(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }
}