package Plants;

import Scenes.GameScene;
import javafx.scene.image.Image;

public class WallNut extends Nuts {
    public WallNut(int row, int col, GameScene gameScene) {

        super(row, col, "/gifs/Plants/WallNut.gif", 80, 100, 30 , gameScene);
        this.health = 30;
    }

    @Override
    public void update() {
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);

    }

    @Override
    public void HalfLife() {
        view.setImage(new Image(getClass().getResource("/gifs/Plants/walnut_half_life.gif").toExternalForm()));
    }

    @Override
    public void deading() {
        view.setImage(new Image(getClass().getResource("/gifs/Plants/walnut_dying.gif").toExternalForm()));
    }

    @Override
    public void FullLife() {
        view.setImage(new Image(getClass().getResource("/gifs/Plants/WallNut.gif").toExternalForm()));
    }
}

