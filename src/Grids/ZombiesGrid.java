package Grids;

import Scenes.GameScene;

import java.util.ArrayList;
import Zombies.Zombies;
import Plants.Plants;

public class ZombiesGrid {
    public ArrayList<Zombies>[] rows;
    private GameScene gameScene;


    public ZombiesGrid(int numRows ,GameScene gameScene) {
        rows = new ArrayList[numRows];
        this.gameScene = gameScene;
        for (int i = 0; i < numRows; i++) {
            rows[i] = new ArrayList<>();
        }
    }
    public  boolean hasVisibleZombieInRow(int row) {
        for (Zombies z : gameScene.zombiesGrid.getZombiesInRow(row)) {
            if (z.isDying) continue;

            double x = z.getImageView().getLayoutX() + z.getImageView().getTranslateX();
            int col = (int) ((x - 320) / 116);


            String key = row + "-" + col;


            if (!gameScene.fogMap.containsKey(key) && z.getImageView().getOpacity() >= 0.95) {
                return true;
            }
        }
        return false;
    }

    public boolean hasZombieInRow(int row) {
        return !rows[row].isEmpty();
    }
    public void addZombie(Zombies zombie, int row) {
        if (isValidRow(row)) {
            rows[row].add(zombie);
        }
    }

    public void removeZombie(Zombies zom, int row) {
        if (isValidRow(row)) {
            rows[row].remove(zom);
        }
    }
    public Zombies getZombie(int row , double col) {
        for (ArrayList<Zombies> r : rows) {
            for (Zombies zom : r) {
                if (zom.getColumn() == col && zom.getRow() == row) {
                    return zom;
                }
            }
        }
        return null;

    }

    public ArrayList<Zombies> getZombiesInRow(int row) {
        return isValidRow(row) ? rows[row] : new ArrayList<>();
    }

    private boolean isValidRow(int row) {
        return row >= 0 && row < rows.length;
    }
}
