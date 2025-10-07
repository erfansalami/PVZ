package Plants;

import Details.Bullet;
import Scenes.GameScene;

public abstract class Peashooter extends Plants {
    protected int row;
    protected int col;
    protected double shootCooldown = 0;

    public Peashooter(int row, int col, String imagePath, double width, double height , GameScene gameScene) {
        super(row, col, imagePath, width, height , gameScene);
        this.row = row;
        this.col = col;
        this.health = 4;
    }

    protected void shoot(String bulletImagePath, int bulletWidth, int bulletHeight, boolean isSnow, boolean isDouble ,int range) {
        double sceneX = getImageView().localToScene(0, 0).getX();
        double sceneY = getImageView().localToScene(0, 0).getY();

        double rootX = sceneX - gameScene.root.localToScene(0, 0).getX();
        double rootY = sceneY - gameScene.root.localToScene(0, 0).getY();

        double startX = rootX + getImageView().getFitWidth() - 20;
        double startY = rootY + getImageView().getFitHeight() / 6;

        Bullet bullet1 = new Bullet(startX, startY, row, bulletImagePath, bulletWidth, bulletHeight,range,gameScene);
        bullet1.hasSnow = isSnow;
        gameScene.bullets.add(bullet1);
        gameScene.root.getChildren().add(bullet1.getImageView());

        if (isDouble) {
            javafx.animation.PauseTransition delay = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(0.4));
            delay.setOnFinished(e -> {
                Bullet bullet2 = new Bullet(startX, startY, row, bulletImagePath, bulletWidth, bulletHeight,range,gameScene);
                bullet2.hasSnow = isSnow;
                gameScene.bullets.add(bullet2);
                gameScene.root.getChildren().add(bullet2.getImageView());
            });
            delay.play();
        }
    }

    @Override
    public abstract void update();
    @Override
    public void wakeUp() {}
}
