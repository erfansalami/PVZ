package Zombies;

import javafx.scene.image.Image;

public class Coneheadzombie extends Zombies {
    public Coneheadzombie(int row) {
        super(row, "/gifs/Zombies/coneheadzombie_walking.gif",190,200);
        this.speed=90;
        this.health = 200;
    }
    @Override
    public void eatingGif() {
        Image eatImage = new Image(getClass().getResource("/gifs/Zombies/coneheadzombieEAT.gif").toExternalForm());
        view.setImage(eatImage);
    }
    @Override
    public void walkingGif() {
        Image walkImage = new Image(getClass().getResource("/gifs/Zombies/coneheadzombie_walking.gif").toExternalForm());
        view.setImage(walkImage);
    }
    @Override
    public void burningGif() {
        Image burnImage  = new Image(getClass().getResource("/gifs/Zombies/simplezombieBoomDie.gif").toExternalForm());
        view.setImage(burnImage);
    }
    @Override
    public void NormalDieGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/Zombies/ZombieDie.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(220);
        view.setFitHeight(220);


    }
    public void HypnoWalkGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/Zombies/ConeHeadZombieWalking_flip.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(160);
        view.setFitHeight(160);
    }
    @Override
    public void HypnoEatGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/Zombies/ConeHeadZombieEating_flip.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(160);
        view.setFitHeight(160);
    }


}
