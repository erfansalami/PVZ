package Plants;

import Scenes.GameScene;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class CoffeeBean extends Plants {
    private int row;
    private int col;

    public CoffeeBean(int row, int col, GameScene gameScene) {
        super(row, col, "/gifs/Plants/CoffeeBeanEat.gif", 90, 90, gameScene);
        this.row = row;
        this.col = col;
        update();
    }

    @Override
    public void update() {
        // چند ثلنیه صبر کنه بعد فعال بشه
        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        delay.setOnFinished(e -> {
            Plants plant = gameScene.plantsGrid.getPlant(row, col);
            plant.wakeUp();

            this.die();
        });
        delay.play();
    }



    @Override
    public void wakeUp() {
    }
}