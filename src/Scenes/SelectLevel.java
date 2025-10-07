package Scenes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SelectLevel {

    public void start(Stage primaryStage) {
        Stage playStage = new Stage();
        playStage.setTitle("Select Level");

        BorderPane root = new BorderPane();
        BackgroundImage bgImage = new BackgroundImage(
                new Image(getClass().getResource("/Images/Backgrounds/Menubackground2.png").toExternalForm(),
                        1599, 900, false, true),
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(110, 100, true, true, true, true) // ← تمام صفحه
        );


        root.setBackground(new Background(bgImage));
        root.setPadding(new Insets(50));

        // لیبل راهنما
        Label levelInfoLabel = new Label(" ");
        levelInfoLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");
        levelInfoLabel.setWrapText(true);
        levelInfoLabel.setMaxWidth(400);

        VBox buttonPanel = new VBox(30);
        buttonPanel.setAlignment(Pos.CENTER);
        buttonPanel.setPadding(new Insets(30));

        Button classicButton = createLevelButton("CLASSIC MODE",
                "Perfect for beginners. Classic Plants vs Zombies experience with sunny days and slow-paced gameplay",
                levelInfoLabel
        );

        Button nightButton = createLevelButton("NIGHT MODE",
                "Advanced challenge! Limited sun production with foggy nights - only for skilled commanders",
                levelInfoLabel
        );

        Button multiPlayButton = createLevelButton("MULTIPLAYER",
                "Compete with friend in epic zombie battles. Team up or go head-to-head!",
                levelInfoLabel
        );

        classicButton.setOnAction(e -> {
         ChoseSeed ch = new ChoseSeed();
            ch.show(((Stage) ((Button) e.getSource()).getScene().getWindow()));
        });

        nightButton.setOnAction(e -> {
            ChoseSeed ch = new ChoseSeed();
            ch.hatNicht=true;
            ch.show(((Stage) ((Button) e.getSource()).getScene().getWindow()));
        });
        // اکشن مولتی پلی
        multiPlayButton.setOnAction(e -> {
            MultiPlayerScene mcs = new MultiPlayerScene();
            mcs.start(primaryStage);
            playStage.close();
        });
        buttonPanel.getChildren().addAll(classicButton, nightButton, multiPlayButton);

        HBox centerBox = new HBox(200);
        centerBox.setAlignment(Pos.CENTER_LEFT);
        centerBox.getChildren().addAll(buttonPanel, levelInfoLabel);
        root.setCenter(centerBox);


        Label infoTopLabel = new Label("Side buttons: Press S to Save   –   Press ESC to return to Menu");
        infoTopLabel.setStyle("-fx-text-fill: rgba(90,210,10,0.61); -fx-font-size: 24px; -fx-font-weight: bold;");
        infoTopLabel.setAlignment(Pos.CENTER);

        HBox topBox = new HBox(infoTopLabel);
        topBox.setAlignment(Pos.CENTER);
        root.setTop(topBox);

        Scene scene = new Scene(root);
        playStage.setFullScreen(true);
        playStage.setScene(scene);
        playStage.show();
    }

    private Button createLevelButton(String text, String info, Label infoLabel) {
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
