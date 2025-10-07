package Plants;

import Scenes.GameScene;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class Gravebuster extends Plants {
    int row ;
    int col ;

    public Gravebuster(int row, int col , GameScene gameScene) {
        this.row=row;
        this.col=col;
        super(row, col, "/gifs/Plants/GraveBuster.gif", 100, 100,gameScene);
    }

    @Override
    public void update() {
        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        delay.setOnFinished(event -> {
            gameScene.clearTombStone(row, col);
            this.die();
        });
        delay.play();
    }

    @Override
    public void wakeUp(){}


}
