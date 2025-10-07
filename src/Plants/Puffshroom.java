package Plants;

import Scenes.GameScene;
import javafx.scene.image.Image;

public class Puffshroom extends Peashooter {
    public Puffshroom(int row, int col , GameScene gameScene) {
        super(row, col, "/gifs/Plants/PuffShroom.gif", 100, 100 ,gameScene );
        this.isSleeping = !GameScene.hasNight;
        if(isSleeping) {
            sleepGif();
        }
    }

    @Override
    public void update() {
        if (isSleeping) return;
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);
        shootCooldown -= 0.05;

        if (gameScene.zombiesGrid.hasZombieInRow(row) && shootCooldown <= 0) {
            shootCooldown = 1;
            shoot("/gifs/Details/ShroomBullet.gif", 35, 35, false, false,940);
        }
    }
    public void wakeUp() {
        if(isSleeping) {
            isSleeping = false;
            // تغییر تصویر به حالت فعال
            normalGif();
            update();

        }
    }


    public void sleepGif(){
        Image sleepImage = new Image(getClass().getResource("/gifs/Plants/PuffShroomSleep.gif").toExternalForm());
        view.setImage(sleepImage);
    }
    public void normalGif(){
        Image normalImage = new Image(getClass().getResource("/gifs/Plants/PuffShroom.gif").toExternalForm());
        view.setImage(normalImage);
    }


}
