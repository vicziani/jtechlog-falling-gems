package fallinggems.model;

import java.util.ArrayList;
import java.util.List;

public class Board {

    public static final int SIZE = 9;
    public static final int EMPTY = 0;

    private static final int LINE_LENGTH = 5;
    private static final int[][] LINE_DIRECTIONS = {{1, 0}, {0, 1}, {1, 1}, {-1, 1}};

    private final int[][] cells = new int[SIZE][SIZE];

    public int gemAt(Position position) {
        return cells[position.column()][position.row()];
    }

    public boolean isEmpty(Position position) {
        return gemAt(position) == EMPTY;
    }

    public boolean isFull() {
        for (int[] column : cells) {
            for (int gem : column) {
                if (gem == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean contains(Position position) {
        return position.column() >= 0 && position.column() < SIZE
                && position.row() >= 0 && position.row() < SIZE;
    }

    void placeGem(Position position, int gem) {
        cells[position.column()][position.row()] = gem;
    }

    void moveGem(Position from, Position to) {
        int gem = gemAt(from);
        placeGem(from, EMPTY);
        placeGem(to, gem);
    }

    int removeLines() {
        List<Position> toRemove = new ArrayList<>();
        for (int column = 0; column < SIZE; column++) {
            for (int row = 0; row < SIZE; row++) {
                Position position = new Position(column, row);
                if (!isEmpty(position) && isInLine(position)) {
                    toRemove.add(position);
                }
            }
        }
        toRemove.forEach(position -> placeGem(position, EMPTY));
        return toRemove.size();
    }

    private boolean isInLine(Position position) {
        for (int[] direction : LINE_DIRECTIONS) {
            int length = 1
                    + countSameGems(position, direction[0], direction[1])
                    + countSameGems(position, -direction[0], -direction[1]);
            if (length >= LINE_LENGTH) {
                return true;
            }
        }
        return false;
    }

    private int countSameGems(Position start, int columnStep, int rowStep) {
        int count = 0;
        Position actual = start.translate(columnStep, rowStep);
        while (contains(actual) && gemAt(actual) == gemAt(start)) {
            count++;
            actual = actual.translate(columnStep, rowStep);
        }
        return count;
    }
}
