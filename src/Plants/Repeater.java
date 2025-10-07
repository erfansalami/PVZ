package Plants;

import Plants.Peashooter;
import Scenes.GameScene;

public class Repeater extends Peashooter {

    public Repeater(int row , int col , GameScene gameScene) {

        super(row, col, "/gifs/Plants/repeater.gif", 100, 120 , gameScene);
    }

    @Override
    public void update() {
        shootCooldown -= 0.05;
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);
        if (gameScene.zombiesGrid.hasVisibleZombieInRow(row) && shootCooldown <= 0) {
            shootCooldown = 1;
            shoot("/Images/Details/pea.png", 35, 35, false, true,1600); // double shoot
        }
    }
}
