package Plants;

import Scenes.GameScene;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public abstract class Nuts extends Plants {
    protected int maxHealth;

    public Nuts(int row, int col, String imagePath, int width, int height, int initialHealth , GameScene gameScene) {
        super(row, col, imagePath, width, height , gameScene);
        this.health = initialHealth;
        this.maxHealth = initialHealth;
    }

    public abstract void FullLife();
    public abstract void HalfLife();
    public abstract void deading();

    @Override
    public void takeDamage(int damage) {

        health -= damage;

        if (health <= 0) {
            isDie = true;
            deading();
            PauseTransition delay = new PauseTransition(Duration.seconds(0.85));
            delay.setOnFinished(e -> {
                die();
            });
            delay.play();
        } else if (health <= maxHealth / 2) {
            HalfLife();
        }
    }
    @Override
    public void wakeUp() {}
}
