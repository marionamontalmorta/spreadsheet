package edu.upc.arqsoft.spreadsheet.domain.formula;
import edu.upc.arqsoft.spreadsheet.domain.Spreadsheet;
import edu.upc.arqsoft.spreadsheet.domain.Coordinate;

import java.util.List;
import java.util.ArrayList;

public class Range extends Argument {

    private final Coordinate upperLeft;
    private final Coordinate bottomRight;
    private final Spreadsheet spreadsheet;

    public Range(Coordinate upperLeft, Coordinate bottomRight, Spreadsheet spreadsheet) {
        if (upperLeft.getColumnIndex() > bottomRight.getColumnIndex()
                || upperLeft.getRow() > bottomRight.getRow()) {
            throw new IllegalArgumentException("Invalid range: " + upperLeft + ":" + bottomRight);
        }
        this.upperLeft = upperLeft;
        this.bottomRight = bottomRight;
        this.spreadsheet = spreadsheet;
    }

    public Coordinate getUpperLeft() {
        return upperLeft;
    }

    public Coordinate getBottomRight() {
        return bottomRight;
    }

    @Override
    public List<Double> getValues() {
        List<Double> values = new ArrayList<>();
        for (int column = upperLeft.getColumnIndex(); column <= bottomRight.getColumnIndex(); column++) {
            for (int row = upperLeft.getRow(); row <= bottomRight.getRow(); row++) {
                Coordinate coordinate = Coordinate.of(column, row);
                values.add(spreadsheet.getValue(coordinate));
            }
        }
        return values;
    }
}