package Zombies;

import javafx.scene.image.Image;

public class Shieldzombie extends Zombies {
    public Shieldzombie(int row) {
        super(row,"/gifs/Zombies/screendoorzombie.gif" ,170,190);
        this.speed = 100;//سرعت هر چی بیشتر باشه کند تر میشه
        this.health = 300; // یا هر مقدار دلخواه
    }

    @Override
    public void eatingGif() {
        Image eatImage = new Image(getClass().getResource("/gifs/Zombies/screendoorzombieEAT.gif").toExternalForm());
        view.setImage(eatImage);
    }
    @Override
    public void walkingGif() {
        Image walkImage = new Image(getClass().getResource("/gifs/Zombies/screendoorzombie.gif").toExternalForm());
        view.setImage(walkImage);
    }
    @Override
    public void burningGif() {
        Image burnImage  = new Image(getClass().getResource("/gifs/Zombies/impzombieBoomDie.gif").toExternalForm());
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
        Image DieImage  = new Image(getClass().getResource("/gifs/ShieldZombiewalking_flip.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(160);
        view.setFitHeight(160);
    }
    @Override
    public void HypnoEatGif(){
        Image DieImage  = new Image(getClass().getResource("/gifs/ShieldZombieEating_flip.gif").toExternalForm());
        view.setImage(DieImage);
        view.setFitWidth(160);
        view.setFitHeight(160);
    }

}
