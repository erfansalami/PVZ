package Plants;


import Scenes.GameScene;

public class Plantern extends Plants {

    public Plantern(int row, int col , GameScene gameScene) {
        super(row, col, "/gifs/Plants/Plantern.gif", 100, 100 , gameScene);

    }

    @Override
    public void update() {
        gameScene.clearFogArea(getRow(), getCol(), 1, 1, 1, 1);

    }
    @Override
    public void wakeUp(){}









}