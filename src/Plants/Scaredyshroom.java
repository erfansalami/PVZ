package Plants;

import Scenes.GameScene;
import javafx.scene.image.Image;
import Zombies.Zombies;


public class Scaredyshroom extends Peashooter {
    private boolean hasExploded = false;
    private boolean isScared = false;
    private final double SCARED_DISTANCE = 100;
    private boolean wasNightMode = false;
    public Scaredyshroom(int row, int col, GameScene gameScene) {

        super(row, col, "/gifs/Plants/ScaredyShroom.gif", 100, 100 , gameScene);
        this.isSleeping = !GameScene.hasNight;
        if(isSleeping) {
            view.setImage(new Image(getClass().getResource("/gifs/Plants/ScaredyShroomSleep.gif").toExternalForm()));
        }
    }




    @Override
    public void update() {
        if (isSleeping) return;
        gameScene.clearFogArea(getRow(), getCol(), 0, 0, 0, 0);


        shootCooldown -= 0.025;
        boolean foundScaryZombie = false;

        double plantX = getImageView().localToScene(0, 0).getX();

        for (Zombies z : gameScene.zombiesGrid.getZombiesInRow(row)) {
            if (z.isDying) continue;

            double zombieX = z.getImageView().localToScene(0, 0).getX();

            double distance = Math.abs(zombieX - plantX);

            if (distance <= SCARED_DISTANCE) {
                foundScaryZombie = true;
                if (!isScared) {
                    isScared = true;
                    tarsGif();
                }
                break;
            }
        }

        if (!foundScaryZombie) {
            if (isScared) {
                isScared = false;
                normalGif();
            }

            if (shootCooldown <= 0 && gameScene.zombiesGrid.hasVisibleZombieInRow(row)) {
                shootCooldown = 1;
                shoot("/gifs/Details/ShroomBullet.gif", 70, 70, false, false, 1600);
            }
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
        Image sleepImage = new Image(getClass().getResource("/gifs/Plants/ScaredyShroomSleep.gif").toExternalForm());
        view.setImage(sleepImage);
    }
    public void normalGif(){
        Image normalImage = new Image(getClass().getResource("/gifs/Plants/ScaredyShroom.gif").toExternalForm());
        view.setImage(normalImage);
    }
    public void tarsGif(){
        Image tarsImage = new Image(getClass().getResource("/gifs/Plants/ScaredyShroomCry.gif").toExternalForm());
        view.setImage(tarsImage);
    }
}