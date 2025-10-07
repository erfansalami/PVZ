package Plants;

import Scenes.GameScene;
import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import Zombies.Zombies;

public class Jalapeno extends Bomber {
    int col;
    int row;

    public Jalapeno(int row, int col , GameScene gameScene) {
        super(row, col, "/gifs/Plants/Jalapeno.gif", 80, 100 , gameScene);
        this.row = row;
        this.col = col;
        this.health = 999;
    }

    @Override
    public void explode() {
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);
        // 🔥 نابودسازی زامبی‌های هم‌ردیف
        for (Zombies zombie : gameScene.zombiesGrid.getZombiesInRow(row)) {
            zombie.die();
        }

        // 🔥 ایجاد افکت آتش
        Image fireImage = new Image(getClass().getResource("/gifs/Details/JalapenoAttack.gif").toExternalForm());
        ImageView fireView = new ImageView(fireImage);
        fireView.setFitHeight(135);
        fireView.setFitWidth(116 * 10);
        fireView.setLayoutX(420);
        fireView.setLayoutY(90 + row * 135);

        gameScene.root.getChildren().add(fireView);

        PauseTransition delay = new PauseTransition(Duration.seconds(1));
        delay.setOnFinished(e -> gameScene.root.getChildren().remove(fireView));
        delay.play();
    }
}
