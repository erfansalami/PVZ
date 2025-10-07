package Plants;

import Scenes.GameScene;
import javafx.animation.PauseTransition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import Zombies.Zombies;
public class Cherrybomb extends Plants {
    private int row;
    private int col;

    public Cherrybomb(int row , int col, GameScene gameScene) {
        this.row = row;
        this.col = col;
        super(row,col,"gifs/Plants/powie.gif",150,150 ,gameScene);
    }
    public void update() {
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);
        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        delay.setOnFinished(e -> {
            for (int u = -1; u <= 1; u++) {
                for (int v = -1; v <= 1; v++) {
                    int targetRow = row + u;
                    int targetCol = col + v;

                    if (targetRow >= 0 && targetRow < 5 && targetCol >= 0 && targetCol < 10) {
                        for (Zombies zombie : gameScene.zombiesGrid.getZombiesInRow(targetRow)) {
                            int zombieCol = (int) ((zombie.getImageView().getLayoutX() + zombie.getImageView().getTranslateX() - 200) / 140);

                            if (zombieCol == targetCol) {
                                zombie.die();
                            }
                        }
                    }
                }
            }

            if (getImageView().getParent() != null) {
                ((Pane) getImageView().getParent()).getChildren().remove(getImageView());
            }
            gameScene.plantsGrid.removePlant(row, col);
        });

        delay.play();
    }

@Override
    public void wakeUp() {}

}
