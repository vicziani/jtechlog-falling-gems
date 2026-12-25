package fallinggems.ui;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class FallingGemsFrame extends JFrame {

    public FallingGemsFrame(FallingGemsPanel panel) {
        super("Falling Gems");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(panel, BorderLayout.CENTER);
        pack();
    }
}
