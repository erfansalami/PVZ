package Plants;

import Scenes.GameScene;
import javafx.scene.image.Image;

public class TallNut extends Nuts{
    public TallNut(int row, int col , GameScene gameScene){
        super(row, col, "/gifs/Plants/TallNut.gif", 120, 130,36 , gameScene);
        this.health = 36;
    }

    @Override
    public void update() {
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);

    }

    @Override
    public void HalfLife() {
        Image burnImage  = new Image(getClass().getResource("/gifs/Plants/walnut_half_life.gif").toExternalForm());
        view.setImage(burnImage);
    }

    @Override
    public void deading (){
        Image burnImage  = new Image(getClass().getResource("/gifs/Plants/walnut_dying.gif").toExternalForm());
        view.setImage(burnImage);
    }

    @Override
    public void FullLife() {
        Image burnImage  = new Image(getClass().getResource("/gifs/Plants/WallNut.gif").toExternalForm());
        view.setImage(burnImage);
    }
}
