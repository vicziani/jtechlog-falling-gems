package fallinggems.model;

import java.util.LinkedList;
import java.util.List;

class PathFinder {

    private static final int UNREACHED = -1;
    private static final int BLOCKED = -2;
    private static final int[][] NEIGHBORS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private final int[][] distances = new int[Board.SIZE][Board.SIZE];
    private final Position from;
    private final Position to;

    private PathFinder(Board board, Position from, Position to) {
        this.from = from;
        this.to = to;
        for (int column = 0; column < Board.SIZE; column++) {
            for (int row = 0; row < Board.SIZE; row++) {
                distances[column][row] = board.isEmpty(new Position(column, row)) ? UNREACHED : BLOCKED;
            }
        }
        distances[from.column()][from.row()] = 0;
    }

    static List<Position> findPath(Board board, Position from, Position to) {
        PathFinder finder = new PathFinder(board, from, to);
        return finder.reachTarget() ? finder.collectPath() : List.of();
    }

    private boolean reachTarget() {
        boolean changed = true;
        while (changed && distanceAt(to) == UNREACHED) {
            changed = spreadDistances();
        }
        return distanceAt(to) != UNREACHED;
    }

    private boolean spreadDistances() {
        boolean changed = false;
        for (int column = 0; column < Board.SIZE; column++) {
            for (int row = 0; row < Board.SIZE; row++) {
                if (distances[column][row] == UNREACHED) {
                    int distance = distanceFromNeighbors(new Position(column, row));
                    distances[column][row] = distance;
                    changed |= distance != UNREACHED;
                }
            }
        }
        return changed;
    }

    private int distanceFromNeighbors(Position position) {
        int smallest = Integer.MAX_VALUE;
        for (int[] step : NEIGHBORS) {
            Position neighbor = position.translate(step[0], step[1]);
            if (Board.contains(neighbor) && distanceAt(neighbor) >= 0) {
                smallest = Math.min(smallest, distanceAt(neighbor));
            }
        }
        return smallest == Integer.MAX_VALUE ? UNREACHED : smallest + 1;
    }

    private List<Position> collectPath() {
        LinkedList<Position> path = new LinkedList<>();
        Position actual = to;
        path.addFirst(actual);
        while (!actual.equals(from)) {
            actual = previousOf(actual);
            path.addFirst(actual);
        }
        return List.copyOf(path);
    }

    private Position previousOf(Position position) {
        for (int[] step : NEIGHBORS) {
            Position neighbor = position.translate(step[0], step[1]);
            if (Board.contains(neighbor) && distanceAt(neighbor) == distanceAt(position) - 1) {
                return neighbor;
            }
        }
        throw new IllegalStateException("Nincs megelőző cella: " + position);
    }

    private int distanceAt(Position position) {
        return distances[position.column()][position.row()];
    }
}
