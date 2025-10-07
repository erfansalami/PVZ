package Plants;

import Scenes.GameScene;
import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import Zombies.Zombies;

public class Iceshroom extends Bomber {
    private boolean hasExploded = false;


    public Iceshroom(int row, int col , GameScene gameScene) {
        super(row, col, "/gifs/Plants/Plants/IceShroom.gif", 100, 100,gameScene);
        this.isSleeping = !GameScene.hasNight;
        if(isSleeping) {
            view.setImage(new Image(getClass().getResource("/gifs/Plants/IceShroomSleep.gif").toExternalForm()));
        }
    }
    @Override
    public void update() {
        if (gameScene.hasNight && !hasExploded) {
            PauseTransition delay = new PauseTransition(Duration.seconds(delaySeconds));
            delay.setOnFinished(e -> {
                explode();

                gameScene.plantsGrid.removePlant(row, col);
            });
            delay.play();
        }
    }

    @Override
    protected void explode() {

        if (hasExploded) return;
        hasExploded = true;


        for (int targetRow = 0; targetRow < 5; targetRow++) {
            // همه زامبی‌های ردیف را بگیر
            for (Zombies zombie : gameScene.zombiesGrid.getZombiesInRow(targetRow)) {
                zombie.freeze();
            }
        }
        this.die();
        gameScene.plantsGrid.removePlant(row, col);

    }


    public void wakeUp() {
        if(isSleeping) {
            isSleeping = false;
            // تغییر تصویر به حالت فعال
            view.setImage(new Image(getClass().getResource("/gifs/Plants/IceShroom.gif").toExternalForm()));

            PauseTransition delay = new PauseTransition(Duration.seconds(1.7));
            delay.setOnFinished(e -> {
                explode();

            });
            delay.play();

        }
    }



}
