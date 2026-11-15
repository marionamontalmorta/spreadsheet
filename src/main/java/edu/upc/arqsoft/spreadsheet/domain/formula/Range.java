package edu.upc.arqsoft.spreadsheet.domain.formula;

import edu.upc.arqsoft.spreadsheet.domain.Coordinate;

public class Range extends Argument {

    private final Coordinate upperLeft;
    private final Coordinate bottomRight;

    public Range(Coordinate upperLeft, Coordinate bottomRight) {
        if (upperLeft.getColumnIndex() > bottomRight.getColumnIndex()
                || upperLeft.getRow() > bottomRight.getRow()) {
            throw new IllegalArgumentException("Invalid range: " + upperLeft + ":" + bottomRight);
        }
        this.upperLeft = upperLeft;
        this.bottomRight = bottomRight;
    }

    public Coordinate getUpperLeft() {
        return upperLeft;
    }

    public Coordinate getBottomRight() {
        return bottomRight;
    }
}