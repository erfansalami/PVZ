package Details;

import Scenes.GameScene;
import Scenes.Main;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

import java.util.ArrayList;
import Zombies.Zombies;

public class LawnMower {
    private ImageView view;
    private int row;
    private boolean activated = false;
    private Timeline movement;
    private GameScene gameScene;

    public LawnMower(int row , GameScene gameScene) {
        this.row = row;
        this.gameScene = gameScene;
        Image image = new Image(getClass().getResource("/Images/Details/lawnmower.png").toExternalForm());
        view = new ImageView(image);
        view.setFitWidth(100);
        view.setFitHeight(100);
        view.setLayoutX(305);  // شروع از ابتدای ردیف
        view.setLayoutY(90 + row * 135 + 20); // وسط ردیف
    }

    public ImageView getView() {
        return view;
    }
    public void checkForZombieTrigger() {
        if (activated) return;

        double mowerX = view.getLayoutX();
        for (Zombies z : gameScene.zombiesGrid.getZombiesInRow(row)) {
            double zombieX = z.getImageView().getLayoutX() + z.getImageView().getTranslateX();

            if (Math.abs(mowerX - zombieX) < 5) {
                System.out.println("💥 LawnMower in row " + row + " activated!");
                activate(); // فقط LawnMower رو فعال کن
                break;
            }
        }
    }


    private void activate() {
        if(Main.isSoundOn){
            Media media1 = new Media(GameScene.class.getResource("/Musics/audiolawnmower.mp3").toExternalForm());
            Main.effectMusicPlayer = new MediaPlayer(media1);
            Main.effectMusicPlayer.play();
        }

        activated = true;
        movement = new Timeline(new KeyFrame(Duration.millis(20), e -> {
            view.setLayoutX(view.getLayoutX() + 10); // حرکت به راست

            // بررسی برخورد با زامبی‌ها
            // بررسی برخورد با زامبی‌ها
            ArrayList<Zombies> zombies = gameScene.zombiesGrid.getZombiesInRow(row);
            for (int i = 0; i < zombies.size(); i++) {
                Zombies z = zombies.get(i);
                if (z == null || z.isDying) continue;

                double mowerX = view.getLayoutX();
                double zombieX = z.getImageView().getLayoutX() + z.getImageView().getTranslateX();

                if (mowerX + 80 >= zombieX) {
                    System.out.println("💀 Zombie hit by LawnMower in row " + row + " at x=" + zombieX);
                    z.Normaldie();
                    gameScene.zombiesGrid.removeZombie(z, row);
                    gameScene.zombies.remove(z);
                    i--;
                }
            }


            // پایان حرکت اگر LawnMower از صفحه خارج شد
            if (view.getLayoutX() > 1600) {
                movement.stop();
                gameScene.root.getChildren().remove(view);
                System.out.println("✅ LawnMower finished and removed in row " + row);
            }

        }));
        movement.setCycleCount(Timeline.INDEFINITE);
        movement.play();
    }
}