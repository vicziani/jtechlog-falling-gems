package fallinggems.model;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public class Game {

    public static final int GEM_COLORS = 7;

    private static final int GEMS_PER_DROP = 3;

    private final Board board = new Board();
    private final Random random;
    private Position selected;
    private int score;
    private boolean gameOver;
    private boolean moving;

    public Game() {
        this(new Random());
    }

    public Game(Random random) {
        this.random = random;
        dropGems();
    }

    public void restart() {
        for (int column = 0; column < Board.SIZE; column++) {
            for (int row = 0; row < Board.SIZE; row++) {
                board.placeGem(new Position(column, row), Board.EMPTY);
            }
        }
        selected = null;
        score = 0;
        gameOver = false;
        dropGems();
    }

    public int gemAt(Position position) {
        return board.gemAt(position);
    }

    public boolean isEmpty(Position position) {
        return board.isEmpty(position);
    }

    public Optional<Position> getSelected() {
        return Optional.ofNullable(selected);
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isMoving() {
        return moving;
    }

    public void select(Position position) {
        if (board.isEmpty(position)) {
            throw new IllegalArgumentException("Üres cella nem választható ki: " + position);
        }
        selected = position;
    }

    public void clearSelection() {
        selected = null;
    }

    public List<Position> startMove(Position target) {
        if (selected == null) {
            throw new IllegalStateException("Nincs kiválasztott kő");
        }
        List<Position> path = PathFinder.findPath(board, selected, target);
        if (!path.isEmpty()) {
            selected = null;
            moving = true;
        }
        return path;
    }

    public void moveGem(Position from, Position to) {
        board.moveGem(from, to);
    }

    public void finishMove() {
        int removed = board.removeLines();
        score += removed;
        if (removed == 0) {
            dropGems();
        }
        score += board.removeLines();
        moving = false;
    }

    private void dropGems() {
        for (int i = 0; i < GEMS_PER_DROP && !board.isFull(); i++) {
            board.placeGem(randomEmptyPosition(), random.nextInt(GEM_COLORS) + 1);
        }
        if (board.isFull()) {
            gameOver = true;
        }
    }

    private Position randomEmptyPosition() {
        Position position;
        do {
            position = new Position(random.nextInt(Board.SIZE), random.nextInt(Board.SIZE));
        } while (!board.isEmpty(position));
        return position;
    }
}
