package Plants;

import Scenes.GameScene;

public class Peasnow extends Peashooter {

    public Peasnow(int row, int col, GameScene gameScene) {
        super(row, col, "/gifs/Plants/SnowPea.gif", 100, 120 , gameScene);
    }

    @Override
    public void update() {
        shootCooldown -= 0.05;
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);

        if (gameScene.zombiesGrid.hasVisibleZombieInRow(row) && shootCooldown <= 0) {
            shootCooldown = 1;
            shoot("/Images/Details/SnowPea.png", 50, 50, true, false,1600); // hasSnow
        }
    }
}