package Scenes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;

public class MainMenu {

    private final Scene scene;
    public MainMenu(Stage primaryStage) {
        Media media = new Media(getClass().getResource("/Musics/audio_Faster.mp3").toExternalForm());
        Main.MusicPlayer = new MediaPlayer(media);
        Main.MusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        if (Main.isSoundOn)
            Main.MusicPlayer.play();

        VBox buttonPanel = new VBox(50);
        buttonPanel.setAlignment(Pos.CENTER_LEFT);
        Button startButton = createMenuButton("SELECT LEVEL");
        startButton.setOnAction(e -> {
            SelectLevel selectLevel = new SelectLevel();
            selectLevel.start(((Stage) ((Button) e.getSource()).getScene().getWindow()));
            primaryStage.close();

        });
        Button loadButton = createMenuButton("LOAD GAME");
        loadButton.setOnAction(e -> {
            SavedGameScene saved = new SavedGameScene(checkNight());
            primaryStage.setScene(saved.getScene());
        });
        Button optionsButton = createMenuButton("OPTIONS");
        optionsButton.setOnAction(e -> {
            OptionsMenu optionsMenu = new OptionsMenu();
            optionsMenu.start(primaryStage);
        });
        Button exitButton = createMenuButton("EXIT");
        exitButton.setOnAction(e -> System.exit(0));
        buttonPanel.getChildren().addAll(startButton, loadButton, optionsButton, exitButton);
        // لوگو
        ImageView imageView = new ImageView(new Image(getClass().getResource("/Images/Backgrounds/Logo4.png").toExternalForm()));
        imageView.setFitHeight(700);
        imageView.setFitWidth(700);


        HBox centerLayout = new HBox(280); // فاصله بین دکمه‌ها و لوگو
        centerLayout.setAlignment(Pos.CENTER_LEFT);
        centerLayout.setPadding(new Insets(50));
        centerLayout.getChildren().addAll(buttonPanel, imageView);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #000000;");
        root.setCenter(centerLayout);
        this.scene = new Scene(root);
        primaryStage.setFullScreen(true);

    }


    public Scene getScene() {
        return scene;
    }

    private Button createMenuButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(400);
        btn.setPrefHeight(70);
        btn.setStyle("-fx-font-size: 45px; -fx-background-color: transparent; -fx-text-fill: #9a9797; -fx-font-weight: bold;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-font-size: 40px; -fx-background-color: transparent; -fx-text-fill: #ffffff; -fx-font-weight: bold;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-font-size: 45px; -fx-background-color: transparent; -fx-text-fill: #9a9797; -fx-font-weight: bold;"));
        return btn;
    }


    private boolean checkNight(){
        try (BufferedReader reader = new BufferedReader(new FileReader("savegame.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("GameTime=")) {
                } else if (line.startsWith("Money=")) {
                } else if (line.startsWith("Night=")) {
                    String pos = line.split("=")[1];
                    if(pos.equals("true")) {
                        return true;
                    }else if(pos.equals("false")) {
                    return false;}
                }
                    }

                }catch (Exception e) {
            System.out.println("Error reading file");
            e.printStackTrace();
        }
        return false;
    }
}
