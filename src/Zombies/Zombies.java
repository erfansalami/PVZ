package Zombies;
import Plants.Plants;
import Scenes.ChoseSeed;
import Scenes.GameScene;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import Socket.GameServer;

public abstract class Zombies {
    protected ImageView view;
    protected int row;
    private double x ;
    protected int speed;
    protected Timeline movement;
    public int health;
    public boolean isFrozen = false;
    protected Timeline eatingTimeline = null;
    public boolean isDying = false;
    public boolean isHypnotism = false;
    public boolean hypnoZombieEating = false;
    public GameScene gameScene;

    public abstract void eatingGif();
    public abstract void walkingGif();
    public abstract void burningGif(); // گیف سوختن
    public abstract void NormalDieGif();
    public abstract void HypnoWalkGif();
    public abstract void HypnoEatGif();

    public Zombies(int row, String imagePath, double width, double height) {
        this.row = row;
        this.health = 100;
        view = new ImageView(new Image(getClass().getResource(imagePath).toExternalForm()));
        view.setFitWidth(width);
        view.setFitHeight(height);

        double startX = 1530;
        double startY = 25 + row * 135 + (135 - height) / 2;
        view.setLayoutX(startX);
        view.setLayoutY(startY);

    }
    public void zombiegamesence(GameScene gameScene) {
        this.gameScene = gameScene;
    }


    public ImageView getImageView() {
        return view;
    }

    public void takeDamage(int damage) {

        if (isDying) return;

        health -= damage;
        if (health <= 0) {
            Normaldie();
        }
    }

    public void die() {
        if (isDying) return;
        isDying = true;

        if (eatingTimeline != null) {
            eatingTimeline.stop();
            eatingTimeline = null;
        }

        movement.stop();
        burningGif();
        for (Zombies z : gameScene.zombies) {
            if (z.eatingTimeline != null && !z.isHypnotism && z.row == this.row) {
                z.stopEating();
                z.walkingGif();
                if (z.movement != null) z.movement.play();
            }
        }


        PauseTransition delay = new PauseTransition(Duration.seconds(1.5));
        delay.setOnFinished(e -> {
            if (view.getParent() != null) {
                ((Pane) view.getParent()).getChildren().remove(view);
            }
            gameScene.zombiesGrid.removeZombie(this, row);
            gameScene.zombies.remove(this);
        });
        delay.play();
    }

    public void startMoving(Pane root) {
        if (isFrozen) speed /= 2;

        movement = new Timeline(new KeyFrame(Duration.millis(speed), e -> {
            if (isDying) return;
            view.setTranslateX(view.getTranslateX() - 2);

            checkPlantCollision();
            checkHypnoCollistion();
            updateVisibilityInFog();

            if (view.getLayoutX() + view.getTranslateX() <= 250) {
                if (view.getParent() != null) {
                    root.getChildren().remove(view);
                }
                movement.stop();
                if(ChoseSeed.getCurrentInstance().heIsServer && ChoseSeed.getCurrentInstance().gameServer!=null){
                    ChoseSeed.getCurrentInstance().gameServer.setLoser();}
                else if (!ChoseSeed.getCurrentInstance().heIsServer && ChoseSeed.getCurrentInstance().hasMultiPlayer)
                {
                    ChoseSeed.getCurrentInstance().gameClient.setLoser();
                }
                System.out.println("Zombies reached the end.");
                gameScene.showGameOverStage(
                        (Stage) root.getScene().getWindow()   // ← مرجع پنجرهٔ فعلی
                );
            }
        }));

        movement.setCycleCount(Timeline.INDEFINITE);
        movement.play();
    }

    public void freeze() {
        if (isFrozen || isDying) return;

        isFrozen = true;

        movement.pause();
        movement = new Timeline(new KeyFrame(Duration.millis(speed * 2), e -> {
            if (isDying) return;
            view.setTranslateX(view.getTranslateX() - 2);
            checkPlantCollision();
            checkHypnoCollistion();
            updateVisibilityInFog();

            if (view.getLayoutX() + view.getTranslateX() <= 250) {
                if (view.getParent() != null) {
                    ((Pane) view.getParent()).getChildren().remove(view);
                }
                movement.stop();
            }
        }));

        movement.setCycleCount(Timeline.INDEFINITE);
        movement.play();

        PauseTransition thaw = new PauseTransition(Duration.seconds(6));
        thaw.setOnFinished(ev -> unfreeze());
        thaw.play();
    }

    public void unfreeze() {
        if (isDying) return;

        isFrozen = false;
        movement.pause();
        movement = new Timeline(new KeyFrame(Duration.millis(speed), e -> {
            if (isDying) return;
            view.setTranslateX(view.getTranslateX() - 2);
            checkPlantCollision();
            checkHypnoCollistion();
            updateVisibilityInFog();

            if (view.getLayoutX() + view.getTranslateX() <= 250) {
                if (view.getParent() != null) {
                    ((Pane) view.getParent()).getChildren().remove(view);
                }
                movement.stop();
            }
        }));
        movement.setCycleCount(Timeline.INDEFINITE);
        movement.play();
    }

    public void checkPlantCollision() {
        double x = view.getLayoutX() + view.getTranslateX();
        int col = (int) ((x - 200) / 140);

        if (col >= 0 && col < 9 &&gameScene.plantsGrid.HasPlant(row, col)) {
            Plants plant = gameScene.plantsGrid.getPlant(row, col);
            eatingPlant(row, col);
        }
    }
    public void checkHypnoCollistion(){
        if (isHypnotism || isDying || eatingTimeline != null) return;

        for (Zombies zombie : gameScene.zombies) {
            if (zombie != this &&
                    !zombie.isDying &&
                    zombie.isHypnotism &&
                    zombie.getRow() == this.row &&
                    Math.abs(getColumn() - zombie.getColumn()) < 0.5) {

                eatingSameKind(zombie,false);
                break;
            }
        }
    }


    public void hypnotize() {
        if (isDying ) return;

        movement.stop();
        HypnoWalkGif();

        movement = new Timeline(new KeyFrame(Duration.millis(speed), e -> {
            if (isDying) return;

            view.setTranslateX(view.getTranslateX() + 2);

            double x = view.getLayoutX() + view.getTranslateX();
            if (x >= 1530) {
                if (view.getParent() != null) {
                    ((Pane) view.getParent()).getChildren().remove(view);
                    die();
                }
                movement.stop();
                gameScene.zombiesGrid.removeZombie(this, row);
                gameScene.zombies.remove(this);
            }
        }));
        movement.setCycleCount(Timeline.INDEFINITE);
        movement.play();
    }






    public void Normaldie() {
        if (isDying) return;
        isDying = true;

        if (eatingTimeline != null) {
            eatingTimeline.stop();
            eatingTimeline = null;
        }
        movement.stop();
        NormalDieGif();
        for (Zombies z : gameScene.zombies) {
            if (z.eatingTimeline != null && !z.isHypnotism && z.row == this.row) {
                z.stopEating();
                z.walkingGif();
                if (z.movement != null) z.movement.play();
            }
        }

        PauseTransition delay = new PauseTransition(Duration.seconds(1.5));
        delay.setOnFinished(e -> {
            if (view.getParent() != null) {
                ((Pane) view.getParent()).getChildren().remove(view);
            }
            gameScene.zombiesGrid.removeZombie(this, row);
            gameScene.zombies.remove(this);
        });
        delay.play();
    }


    public void eatingPlant(int row, int col) {
        if (eatingTimeline != null || isDying) return;
        Plants plant = gameScene.plantsGrid.getPlant(row, col);
        if (plant == null) return;

        // تغییر این خط:
        if (isHypnotism) HypnoEatGif(); // اگر هیپنوتیزم است، از گیف هیپنوتیزم شده استفاده کن
        else eatingGif(); // در غیر این صورت، گیف معمولی خوردن


        movement.pause();
        eatingTimeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            if (isDying) {
                eatingTimeline.stop();
                eatingTimeline = null;
                return;
            }
            if (!gameScene.plantsGrid.HasPlant(row, col)) {
                // تغییر این بخش:
                if (isHypnotism) HypnoWalkGif(); // اگر هیپنوتیزم است، به گیف راه رفتن هیپنوتیزم شده برگرد
                else walkingGif(); // در غیر این صورت، گیف معمولی راه رفتن

                movement.play();
                eatingTimeline.stop();
                eatingTimeline = null;
                return;
            }

            plant.takeDamage(1);
            if (plant.isDead()) {
                gameScene.plantsGrid.removePlant(row, col);
                // تغییر این بخش:
                if (isHypnotism) HypnoWalkGif();
                else walkingGif();

                movement.play();
                eatingTimeline.stop();
                eatingTimeline = null;
            }
        }));

        eatingTimeline.setCycleCount(Timeline.INDEFINITE);
        eatingTimeline.play();
    }
    public void eatingSameKind(Zombies zombie, boolean isHypno) {
        if (eatingTimeline != null || isDying || zombie == null || zombie.isDying) return;


        if(!isHypnotism) {
            eatingGif();
            zombie.HypnoEatGif();
        }

        if(movement.getStatus() != Animation.Status.PAUSED) {
            movement.pause();
            zombie.movement.pause();
        }

        if (!isHypnotism && !zombie.hypnoZombieEating) {
            zombie.eatingSameKind(this, true);
            zombie.hypnoZombieEating = true;
        }

        eatingTimeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            if (zombie.isDying) {
                stopEating();
                return;
            }

            zombie.takeDamage(20);

            if (zombie.isDying) {
                if (isHypnotism){
                    HypnoWalkGif();
                    hypnoZombieEating=false;
                }
                else walkingGif();
                movement.play();
                stopEating();
            }
        }));

        eatingTimeline.setCycleCount(Timeline.INDEFINITE);
        eatingTimeline.play();
    }

    private void stopEating() {
        if (eatingTimeline != null) {
            eatingTimeline.stop();
            eatingTimeline = null;
        }
    }



    public int getRow() {
        return row;
    }
    public double getColumn() {
        double x = view.getLayoutX() + view.getTranslateX();
        return ((x - 200) / 140);
    }
    public void setColumn(double col) {
        this.x=col;
        this.view.setLayoutX(x);
        this.view.setTranslateX(0);
    }
    public int getHealth(){return health;}
    public void setHealth(int health) {
        this.health = health;
    }
    private void updateVisibilityInFog() {
        if (!gameScene.hasNight) return;


        double x = view.getLayoutX() + view.getTranslateX();
        int col = (int) ((x - 320) / 116);
        int currentRow = row;

        String key = currentRow + "-" + col;

        if (gameScene.fogMap.containsKey(key)) {

            view.setOpacity(0.01);
        } else {

            view.setOpacity(1.0);
        }
    }
}
