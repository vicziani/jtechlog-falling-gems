package fallinggems.controller;

import fallinggems.model.Game;
import fallinggems.model.Position;
import java.awt.Component;
import java.util.List;
import javax.swing.Timer;

class GemMoveAnimation {

    private static final int STEP_DELAY_MS = 50;

    private final Game game;
    private final Component view;
    private final List<Position> path;
    private final Timer timer = new Timer(STEP_DELAY_MS, _ -> step());
    private int index = 0;

    GemMoveAnimation(Game game, Component view, List<Position> path) {
        this.game = game;
        this.view = view;
        this.path = path;
    }

    void start() {
        timer.start();
    }

    private void step() {
        game.moveGem(path.get(index), path.get(index + 1));
        index++;
        if (index == path.size() - 1) {
            timer.stop();
            game.finishMove();
        }
        view.repaint();
    }
}
