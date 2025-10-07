package Zombies;

import javafx.scene.image.Image;

public class Impzombie extends Zombies {
    public Impzombie(int row) {
        super(row,"/gifsZombies//impzombie.gif" ,160,180);
        this.speed = 50;//سرعت هر چی بیشتر باشه کند تر میشه
        this.health = 80; // یا هر مقدار دلخواه
    }

    @Override
    public void eatingGif() {
        Image eatImage = new Image(getClass().getResource("/gifs/Zombies/impzombieEAT.gif").toExternalForm());
        view.setImage(eatImage);
    }
    @Override
    public void walkingGif() {
        Image walkImage = new Image(getClass().getResource("/gifs/Zombies/impzombie.gif").toExternalForm());
        view.setImage(walkImage);
    }
    @Override
    public void burningGif() {
        Image burnImage  = new Image(getClass().getResource("/gifs/Zombies/impzombieBoomDie.gif").toExternalForm());
        view.setImage(burnImage);
    }
    @Override
    public void NormalDieGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/Zombies/impzombie_die.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(220);
        view.setFitHeight(220);


    }
    public void HypnoWalkGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/Zombies/ImpZombieWalk_flip.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(160);
        view.setFitHeight(160);
    }
    @Override
    public void HypnoEatGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/Zombies/ImpZombieEating_flip.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(160);
        view.setFitHeight(160);
    }

}
