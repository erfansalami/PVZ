package Scenes;

import javafx.application.Application;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import Scenes.MainMenu;

public class Main extends Application {
    public static MediaPlayer MusicPlayer;
    public static boolean isSoundOn = true;
    public static MediaPlayer effectMusicPlayer;
    public static MediaPlayer bulletMusicPlayer;

    @Override
    public void start(Stage primaryStage) {
        MainMenu menu = new MainMenu(primaryStage);
        primaryStage.setScene(menu.getScene());
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
