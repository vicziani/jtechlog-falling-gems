package fallinggems.ui;

import fallinggems.model.Game;
import java.awt.Image;
import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;
import javax.swing.ImageIcon;

record GameImages(List<Image> backgrounds, Image gameOver, List<Image> gems) {

    private static final List<String> BACKGROUND_NAMES = List.of(
            "/GemBack.gif", "/GemBack1.gif", "/GemBack2.gif", "/GemBack3.gif", "/GemBack4.gif");

    static GameImages load() {
        return new GameImages(
                BACKGROUND_NAMES.stream().map(GameImages::loadImage).toList(),
                loadImage("/YouLoose.gif"),
                IntStream.range(0, Game.GEM_COLORS).mapToObj(i -> loadImage("/" + i + ".gif")).toList());
    }

    Image gem(int gem) {
        return gems.get(gem - 1);
    }

    private static Image loadImage(String name) {
        URL url = Objects.requireNonNull(GameImages.class.getResource(name), "Hiányzó kép: " + name);
        return new ImageIcon(url).getImage();
    }
}
