package fallinggems;

import fallinggems.controller.BoardMouseListener;
import fallinggems.model.Game;
import fallinggems.ui.FallingGemsFrame;
import fallinggems.ui.FallingGemsPanel;
import javax.swing.SwingUtilities;

public class FallingGemsApplication {

    static void main() {
        SwingUtilities.invokeLater(() -> {
            Game game = new Game();
            FallingGemsPanel panel = new FallingGemsPanel(game);
            panel.addMouseListener(new BoardMouseListener(game, panel));
            new FallingGemsFrame(panel).setVisible(true);
        });
    }
}
