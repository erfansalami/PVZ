package Details;

import Scenes.GameScene;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class TombStone {
    private int row;
    private int col;
    private double tileX;
    private double tileY;
    private ImageView view;
    public GameScene gameScene;
    public TombStone(int row, int col, GameScene gameScene) {
        this.row = row;
        this.col = col;
        this.gameScene = gameScene;
        view = new ImageView(new Image(getClass().getResource("/Images/Details/TombStone.png").toExternalForm()));
        view.setFitWidth(100);
        view.setFitHeight(100);


        tileX = 420 + col * 116;
        tileY = 90 + row * 135;

        double offsetX = (116 - 100) / 2;
        double offsetY = (135 - 120) / 2;

        view.setLayoutX(tileX + offsetX);
        view.setLayoutY(tileY + offsetY);

        gameScene.getRoot().getChildren().add(view);
        System.out.println("TombStone " + row + "," + col);
    }

    public TombStone() {

    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }


    public void removing() {
        gameScene.getRoot().getChildren().remove(view);
    }
}
