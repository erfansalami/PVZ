package Plants;

import Scenes.GameScene;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

public class Blover extends Plants {
    private int row;
    private int col;

    public Blover(int row, int col, GameScene gameScene) {
        super(row, col, "/gifs/Plants/Blover.gif", 100, 100, gameScene);
        this.row = row;
        this.col = col;
        bloverF();
    }

    @Override
    public void update() {

    }
    public void bloverF(){
        gameScene.clearFogArea(getRow(), getCol(), 10, 10, 10, 10);
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), e -> {

            die();
            gameScene.plantsGrid.removePlant(row, col);
            if (getImageView().getParent() != null) {
                ((StackPane) getImageView().getParent()).getChildren().remove(getImageView());
            }
        }));
        timeline.setCycleCount(1);
        timeline.play();
    }
    @Override
    public void wakeUp(){}



    public void normalGif(){
        Image normalImage = new Image(getClass().getResource("/gifs/simplezombie.gif").toExternalForm());
        view.setImage(normalImage);
    }


}