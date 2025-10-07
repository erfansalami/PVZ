package Plants;

import Scenes.GameScene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public abstract class Plants  {
    protected ImageView view;
    public int health;
    public boolean isDie = false;
    public boolean isSleeping = false;
    private int row ;
    private int col;
    public GameScene gameScene;


    public abstract void wakeUp();


    public Plants(int row, int col, String imagePath, double width, double height ,GameScene gameScene) {
        this.row = row;
        this.col = col;
        this.gameScene = gameScene;

        Image img = new Image(getClass().getResource(imagePath).toExternalForm());
        view = new ImageView(img);
        view.setFitWidth(width);
        view.setFitHeight(height);


        double tileX = 420 + col * 116;
        double tileY = 90 + row * 135;
        double offsetX = (116 - 100) / 2;
        double offsetY = (135 - 120) / 2;

        view.setLayoutX(tileX + offsetX);
        view.setLayoutY(tileY + offsetY);
    }
    public void die() {

        if (view.getParent() instanceof Pane parent) {
            parent.getChildren().remove(view);
        } else {
            System.out.println("view.getParent() is null or not a Pane.");
        }
        gameScene.refillFog();

    }
    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            die();
            isDie=true;
        }
    }
    public boolean isDead() {
        return isDie;
    }
    public abstract void update();

    public ImageView getImageView() {
        return view;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public boolean isSleeping() {
        return isSleeping;
    }
}

