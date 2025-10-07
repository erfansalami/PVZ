package Scenes;

import Scenes.Main;
import Scenes.MainMenu;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class OptionsMenu {

    public void start(Stage primaryStage) {
        Stage optionStage = new Stage();
        optionStage.setTitle("Options");

        BorderPane root = new BorderPane();
        BackgroundImage bgImage = new BackgroundImage(
                new Image(getClass().getResource("/Images/Backgrounds/Menubackground2.png").toExternalForm(),
                        1530, 800, false, true),
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(110, 100, true, true, true, true)
        );
        root.setBackground(new Background(bgImage));
        root.setPadding(new Insets(50));

        // متن بالا
        Label infoTopLabel = new Label("OPTIONS");
        infoTopLabel.setStyle("-fx-font-size: 45px; -fx-text-fill: #b5b1b1; -fx-font-weight: bold;");
        infoTopLabel.setAlignment(Pos.CENTER);
        BorderPane.setAlignment(infoTopLabel, Pos.CENTER);

        HBox topBox = new HBox(infoTopLabel);
        topBox.setAlignment(Pos.CENTER);
        root.setTop(topBox);

        // توضیحات سمت راست
        Label optionInfoLabel = new Label(" ");
        optionInfoLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");
        optionInfoLabel.setWrapText(true);
        optionInfoLabel.setMaxWidth(400);

        // پنل دکمه‌ها
        VBox buttonPanel = new VBox(60);
        buttonPanel.setAlignment(Pos.CENTER);
        buttonPanel.setPadding(new Insets(30));

        // دکمه قطع/وصل صدا
        Button soundButton = createOptionButton(
                Main.isSoundOn ? "Sound: ON" : "Sound: OFF",
                "Toggle background music on/off",
                optionInfoLabel
        );
        soundButton.setOnAction(e -> {
            Main.isSoundOn = !Main.isSoundOn;
            if (Main.isSoundOn) {
                Main.MusicPlayer.play();
            } else {
                Main.MusicPlayer.pause();
            }
            soundButton.setText(Main.isSoundOn ? "Sound: ON" : "Sound: OFF");
        });

        // دکمه برگشت
        Button backButton = createOptionButton("BACK", "Return to Main Menu", optionInfoLabel);
        backButton.setOnAction(e -> {
            Main.MusicPlayer.stop();
            MainMenu menu = new MainMenu(primaryStage);
            primaryStage.setScene(menu.getScene());
            optionStage.close();
        });

        buttonPanel.getChildren().addAll(soundButton, backButton);

        HBox centerBox = new HBox(200);
        centerBox.setAlignment(Pos.CENTER_LEFT);
        centerBox.getChildren().addAll(buttonPanel, optionInfoLabel);

        root.setCenter(centerBox);

        Scene scene = new Scene(root);
        optionStage.setMaximized(true);
        optionStage.setScene(scene);
        optionStage.show();
    }

    private Button createOptionButton(String text, String info, Label infoLabel) {
        Button button = new Button(text);
        button.setStyle("-fx-font-size: 45px; -fx-background-color: transparent; -fx-text-fill: #707070; -fx-font-weight: bold;");

        button.setOnMouseEntered(e -> {
            infoLabel.setText(info);
            button.setStyle("-fx-font-size: 40px; -fx-background-color: transparent; -fx-text-fill: #ffffff; -fx-font-weight: bold;");
        });
        button.setOnMouseExited(e -> {
            infoLabel.setText(" ");
            button.setStyle("-fx-font-size: 45px; -fx-background-color: transparent; -fx-text-fill: #707070; -fx-font-weight: bold;");
        });
        return button;
    }
}