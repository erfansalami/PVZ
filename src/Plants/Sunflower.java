package Plants;

import Details.Sun;
import Scenes.GameScene;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
public class Sunflower extends Plants {
    private Timeline sunProduction;

    public Sunflower(int row, int col , GameScene gameScene) {
        super(row, col, "/gifs/Plants/Sunflower.gif", 120, 140 , gameScene);
        this.health = 5;
        startSunProduction();
    }

    private void startSunProduction() {
        sunProduction = new Timeline(
                new KeyFrame(Duration.seconds(15), e -> createSun())
        );
        sunProduction.setCycleCount(Timeline.INDEFINITE);
        sunProduction.play();
    }

    private void createSun() {
        if (view.getParent() == null) return;

        double centerX = view.getLayoutX() + view.getFitWidth() / 2 - 20;
        double centerY = view.getLayoutY() + view.getFitHeight() / 2 - 20;

        Sun sun = new Sun(this::collectSun);
        sun.setPosition(centerX, centerY);

        Pane parent = getParentPane();
        ImageView sunImage = sun.getImageView();
        parent.getChildren().add(sunImage);

        // حذف خودکار بعد از 10 ثانیه، اگر هنوز در parent وجود دارد
        Timeline removalTimer = new Timeline(
                new KeyFrame(Duration.seconds(10), ev -> {
                    if (parent.getChildren().contains(sunImage)) {
                        parent.getChildren().remove(sunImage);
                    }
                })
        );
        removalTimer.setCycleCount(1);
        removalTimer.play();
    }
    private void collectSun() {
        gameScene.money += 25;
        gameScene.moneyLabel.setText("☀️ " + gameScene.money);
    }

    private Pane getParentPane() {
        return (Pane) view.getParent();
    }

    @Override
    public void update() {
    }
    @Override
    public void wakeUp() {}
}