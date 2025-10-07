package Plants;

import Scenes.GameScene;

public class NormalPeashooter extends Peashooter {

    public NormalPeashooter(int row , int col , GameScene gameScene) {

        super(row, col, "/gifs/Plants/normalpeashooter.gif", 100, 120 , gameScene);
    }

    @Override
    public void update() {
        shootCooldown -= 0.05;

        if (gameScene.zombiesGrid.hasVisibleZombieInRow(row) && shootCooldown <= 0) {
            shootCooldown = 1;
            shoot("/Images/Details/pea.png", 35, 35, false, false,1600);
        }
    }
}
