package Plants;

import Scenes.GameScene;
import javafx.animation.PauseTransition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public abstract class Bomber extends Plants {
    protected int row;
    protected int col;
    protected double delaySeconds = 1; //بستگی به بمب
    public Bomber(int row, int col, String imagePath, double width, double height , GameScene gameScene) {
        super(row, col, imagePath, width, height, gameScene);
        this.row = row;
        this.col = col;
        this.health = 4;
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);
    }

    @Override
    public void update() {
        PauseTransition delay = new PauseTransition(Duration.seconds(delaySeconds));
        delay.setOnFinished(e -> {
            explode();

            if (getImageView().getParent() != null) {
                ((Pane) getImageView().getParent()).getChildren().remove(getImageView());
            }

            gameScene.plantsGrid.removePlant(row, col);
        });
        delay.play();
    }

    protected abstract void explode();
    @Override
    public void wakeUp() {}
}
