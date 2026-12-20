package edu.upc.arqsoft.spreadsheet.domain.formula;
import edu.upc.arqsoft.spreadsheet.domain.Spreadsheet;
import edu.upc.arqsoft.spreadsheet.domain.Coordinate;

public class CellReference extends Operand implements Expression{

    private final Coordinate coordinate;

    private final Spreadsheet spreadsheet;

    public CellReference(Coordinate coordinate,Spreadsheet spreadsheet) {
        this.coordinate = coordinate;
        this.spreadsheet = spreadsheet;
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }

    @Override
    public double evaluate() {
        return spreadsheet.getValue(coordinate);
    }
}