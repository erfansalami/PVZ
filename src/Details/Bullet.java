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
import Zombies.Zombies;

public class Bullet {
    public ImageView view;
    public int row;
    public Timeline movement;
    public boolean hasSnow = false;
    public int range;
    public GameScene gameScene;
    public Bullet(double startX, double startY, int row,String imagePath,int W,int H,int range,GameScene gameScene) {
        this.row = row;
        this.range = range;
        this.gameScene = gameScene;
        view = new ImageView(new Image(getClass().getResource(imagePath).toExternalForm()));
        view.setFitWidth(W);
        view.setFitHeight(H);
        view.setLayoutX(startX);
        view.setLayoutY(startY);

        movement = new Timeline(new KeyFrame(Duration.millis(41), e -> move()));
        movement.setCycleCount(Timeline.INDEFINITE);
        movement.play();
    }

    private void move() {
        view.setTranslateX(view.getTranslateX() + 5);

        double bulletX = view.getLayoutX() + view.getTranslateX();


        double bulletCenterX = view.getLayoutX() + view.getTranslateX() + view.getFitWidth() / 2;

        for (Zombies z : gameScene.zombiesGrid.getZombiesInRow(row)) {
            double zombieCenterX = z.getImageView().getLayoutX() + z.getImageView().getTranslateX() + z.getImageView().getFitWidth() / 2;

            if (Math.abs(bulletCenterX - zombieCenterX) < 35) {

                Media media1 = new Media(GameScene.class.getResource("/Musics/audio_grassstep .mp3").toExternalForm());
                Main.bulletMusicPlayer = new MediaPlayer(media1);
                Main.bulletMusicPlayer.play();

                if(hasSnow) {
                    z.freeze();
                    z.takeDamage(10);}
                else {z.takeDamage(20);}
                gameScene.getRoot().getChildren().remove(view);
                gameScene.bullets.remove(this);
                movement.stop();

                break;
            }
        }


        if (bulletX > range) {
            gameScene.getRoot().getChildren().remove(view);
            gameScene.bullets.remove(this);
            movement.stop();
        }
    }

    public ImageView getImageView() {
        return view;
    }
}
