package Plants;
import Zombies.Zombies;


import Scenes.GameScene;
import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class Doomshroom extends Bomber {
    private boolean hasExploded = false;

    public Doomshroom(int row, int col, GameScene gameScene) {
        super(row, col, "/gifs/Plants/BeginBoom.gif", 100, 100, gameScene);
        this.isSleeping = !GameScene.hasNight;
        if(isSleeping) {
            view.setImage(new Image(getClass().getResource("/gifs/Sleep.gif").toExternalForm()));
        }
    }

    @Override
    protected void explode() {
        if (hasExploded) return;
        hasExploded = true;

        // کشتن همه زامبی‌ها
        for (int targetRow = 0; targetRow < 5; targetRow++) {
            for (Zombies zombie : gameScene.zombiesGrid.getZombiesInRow(targetRow)) {
                if (zombie != null) {
                    zombie.die();
                }
            }
        }
    }

    @Override
    public void update() {
        if (gameScene.hasNight && !hasExploded) {
            PauseTransition delay = new PauseTransition(Duration.seconds(delaySeconds));
            delay.setOnFinished(e -> {
                explode();

                // حذف Doomshroom و اضافه کردن گودال
                if (getImageView().getParent() instanceof Pane parent) {
                    parent.getChildren().remove(getImageView());
                    addCraterEffect(parent);
                }

                gameScene.plantsGrid.removePlant(row, col);
                gameScene.plantsGrid.burnCell(row, col);
            });
            delay.play();
        }
    }

    private void addCraterEffect(Pane parent) {
        try {
            double tileX = 420 + col * 116;
            double tileY = 90 + row * 135;
            double offsetX = (116 - 100) / 2;
            double offsetY = (135 - 120) / 2;

            ImageView crater = new ImageView(new Image(getClass().getResource("/Images/crater10.png").toExternalForm()));
            crater.setFitWidth(100);
            crater.setFitHeight(120);
            crater.setLayoutX(tileX + offsetX);
            crater.setLayoutY(tileY + offsetY);

            parent.getChildren().add(crater);
        } catch (Exception e) {
            System.out.println("Error loading crater image: " + e.getMessage());
        }
    }

    public void wakeUp() {
        if(isSleeping) {
            isSleeping = false;
            // تغییر تصویر به حالت فعال
            view.setImage(new Image(getClass().getResource("/gifs/BeginBoom.gif").toExternalForm()));

            // شروع فرآیند انفجار با تأخیر
            PauseTransition delay = new PauseTransition(Duration.seconds(1.7));
            delay.setOnFinished(e -> {
                explode();
                if (getImageView().getParent() instanceof Pane parent) {
                    parent.getChildren().remove(getImageView());
                    addCraterEffect(parent);
                }
                gameScene.plantsGrid.removePlant(row, col);
                gameScene.plantsGrid.burnCell(row, col);

            });
            delay.play();
        }
    }
}