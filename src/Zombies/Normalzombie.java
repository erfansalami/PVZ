package Zombies;

import javafx.scene.image.Image;

public class Normalzombie extends Zombies {
    public Normalzombie(int row) {
        super(row,"/gifs/Zombies/normalzombie_walking.gif" ,160,180);
        this.speed = 90; // هر چی سرعت زامبی بیشتر باشه کند تر میشه
        this.health = 100;
    }

    @Override
    public void eatingGif() {
        Image eatImage = new Image(getClass().getResource("/gifs/Zombies/simplezombieEAT.gif").toExternalForm());
        view.setImage(eatImage);
    }
    @Override
    public void walkingGif() {
        Image walkImage = new Image(getClass().getResource("/gifs/Zombies/normalzombie_walking.gif").toExternalForm());
        view.setImage(walkImage);
    }
    @Override
    public void burningGif() {
        Image burnImage  = new Image(getClass().getResource("/gifs/Zombies/simplezombieBoomDie.gif").toExternalForm());
        view.setImage(burnImage);
        view.setFitWidth(220);
        view.setFitHeight(220);

    }
    @Override
    public void NormalDieGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/Zombies/ZombieDie.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(220);
        view.setFitHeight(220);
    }
    @Override
    public void HypnoWalkGif(){
        Image hypnoImage  = new Image(getClass().getResource("/gifs/Zombies/normalzombie_walking_flip.gif").toExternalForm());
        view.setImage(hypnoImage);
        view.setFitWidth(160);
        view.setFitHeight(160);
    }
    @Override
    public void HypnoEatGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/Zombies/normalzombie_eating_flip.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(160);
        view.setFitHeight(160);
    }

}


