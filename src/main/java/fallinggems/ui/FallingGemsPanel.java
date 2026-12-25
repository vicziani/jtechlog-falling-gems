package fallinggems.ui;

import fallinggems.model.Board;
import fallinggems.model.Game;
import fallinggems.model.Position;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.util.Optional;
import javax.swing.JPanel;

public class FallingGemsPanel extends JPanel {

    private static final int PANEL_WIDTH = 600;
    private static final int PANEL_HEIGHT = 200;
    private static final int BOARD_OFFSET = 10;
    private static final int CELL_SIZE = 20;
    private static final Font SCORE_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 16);

    private final Game game;
    private final GameImages images = GameImages.load();
    private int backgroundIndex = 0;

    public FallingGemsPanel(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
    }

    public Optional<Position> positionAt(int x, int y) {
        int column = Math.floorDiv(x - BOARD_OFFSET, CELL_SIZE);
        int row = Math.floorDiv(y - BOARD_OFFSET, CELL_SIZE);
        if (column < 0 || column >= Board.SIZE || row < 0 || row >= Board.SIZE) {
            return Optional.empty();
        }
        return Optional.of(new Position(column, row));
    }

    public void nextBackground() {
        backgroundIndex = (backgroundIndex + 1) % images.backgrounds().size();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(images.backgrounds().get(backgroundIndex), 0, 0, this);
        if (game.isGameOver()) {
            g.drawImage(images.gameOver(), BOARD_OFFSET, BOARD_OFFSET, this);
        } else {
            paintGems(g);
            game.getSelected().ifPresent(position -> paintSelection(g, position));
        }
        g.setFont(SCORE_FONT);
        g.drawString("Pontszám: " + game.getScore(), 220, 180);
    }

    private void paintGems(Graphics g) {
        for (int column = 0; column < Board.SIZE; column++) {
            for (int row = 0; row < Board.SIZE; row++) {
                Position position = new Position(column, row);
                if (!game.isEmpty(position)) {
                    g.drawImage(images.gem(game.gemAt(position)), toPixel(column) + 3, toPixel(row) + 3, this);
                }
            }
        }
    }

    private void paintSelection(Graphics g, Position position) {
        g.drawRect(toPixel(position.column()) + 16, toPixel(position.row()) + 16, 2, 2);
    }

    private static int toPixel(int index) {
        return BOARD_OFFSET + index * CELL_SIZE;
    }
}
