package Plants;

import Scenes.GameScene;
import javafx.scene.image.Image;
import Zombies.Zombies;

public class HypnoShroom extends Plants {
    int col;
    int row;

    public HypnoShroom(int row, int col , GameScene gameScene) {
        super(row, col, "/gifs/Plants/HypnoShroom.gif", 80, 80, gameScene);
        this.row = row;
        this.col = col;
        this.health = 4;
        this.isSleeping = !GameScene.hasNight;
        if(isSleeping) {
            view.setImage(new Image(getClass().getResource("/gifs/Plants/HypnoShroomSleep.gif").toExternalForm()));
        }
    }

    @Override
    public void update() {
        if (isSleeping) {return; }
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);
        if (health < 4) {
            // پیدا کردن زامبی که در حال خوردن قارچ است
            Zombies eatingZombie = findEatingZombie();
            if (eatingZombie != null && !eatingZombie.isHypnotism) {
                eatingZombie.isHypnotism = true;
                eatingZombie.hypnotize();
            }
            this.die();
        }
    }

    private Zombies findEatingZombie() {
        for (Zombies zombie : gameScene.zombies) {
            if (Math.abs(zombie.getColumn() - this.col) < 1 &&
                    zombie.getRow() == this.row) {
                return zombie;
            }
        }
        return null;
    }
        public void wakeUp() {
            if(isSleeping) {
                isSleeping = false;
                // تغییر تصویر به حالت فعال
                view.setImage(new Image(getClass().getResource("/gifs/Plants/HypnoShroom.gif").toExternalForm()));
                update();
            }
        }



}
