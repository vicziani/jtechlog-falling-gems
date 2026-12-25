package fallinggems.model;

public record Position(int column, int row) {

    Position translate(int columnStep, int rowStep) {
        return new Position(column + columnStep, row + rowStep);
    }
}
