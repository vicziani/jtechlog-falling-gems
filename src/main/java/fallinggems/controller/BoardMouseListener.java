package fallinggems.controller;

import fallinggems.model.Game;
import fallinggems.model.Position;
import fallinggems.ui.FallingGemsPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BoardMouseListener extends MouseAdapter {

    private static final Logger LOGGER = LoggerFactory.getLogger(BoardMouseListener.class);

    private final Game game;
    private final FallingGemsPanel panel;

    public BoardMouseListener(Game game, FallingGemsPanel panel) {
        this.game = game;
        this.panel = panel;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Optional<Position> position = panel.positionAt(e.getX(), e.getY());
        if (position.isEmpty()) {
            panel.nextBackground();
        }
        if (game.isMoving()) {
            return;
        }
        if (game.isGameOver()) {
            game.restart();
            panel.repaint();
        }
        position.ifPresent(this::cellPressed);
    }

    private void cellPressed(Position position) {
        LOGGER.debug("Megnyomott cella: {}", position);
        Position selected = game.getSelected().orElse(null);
        if (selected == null) {
            if (!game.isEmpty(position)) {
                game.select(position);
                panel.repaint();
            }
        } else if (selected.equals(position)) {
            game.clearSelection();
            panel.repaint();
        } else if (game.isEmpty(position)) {
            moveSelectedTo(position);
        }
    }

    private void moveSelectedTo(Position target) {
        List<Position> path = game.startMove(target);
        LOGGER.debug("Útvonal: {}", path);
        if (!path.isEmpty()) {
            new GemMoveAnimation(game, panel, path).start();
        }
    }
}
