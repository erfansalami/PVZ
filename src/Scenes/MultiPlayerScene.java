package Scenes;

import Socket.GameClient;
import Socket.GameServer;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MultiPlayerScene  {

    public Label levelInfoLabel ;
    private boolean selectedServer = false;
    private boolean selectedClient = false;
    public boolean heIsServer = false;
    Stage primaryStage ;
     GameServer server;
     GameClient client;

    public void start(Stage primaryStage) {
        Stage playStage = new Stage();
        this.primaryStage = primaryStage;
        playStage.setTitle("Multi Player");

        BorderPane root = new BorderPane();

        root.setPadding(new Insets(50));

        // لیبل راهنما

        levelInfoLabel = new Label(" ");
        levelInfoLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");
        levelInfoLabel.setWrapText(true);
        levelInfoLabel.setMaxWidth(400);

        VBox buttonPanel = new VBox(60);
        buttonPanel.setAlignment(Pos.CENTER);
        buttonPanel.setPadding(new Insets(30));

        Button clientButton = createLevelButton("JOIN GAME","Your client and should find for server" , levelInfoLabel);
        Button serverButton = createLevelButton("CREATE GAME","Your Server and should waitng for client" , levelInfoLabel);


        // --- CLIENT ---
        clientButton.setOnAction(e -> {
            if (selectedClient || selectedServer) return; // یکی رو بیشتر اجازه نده
            selectedClient = true;

            levelInfoLabel.setText("Connecting as client...");
            this.client = new GameClient(this);            // ← FIX: مقداردهی به فیلد
            new Thread(() -> client.connectToServer("185.105.102.189", 80)).start();//192.168.134.214
        });

        // --- SERVER ---
        serverButton.setOnAction(e -> {
            if (selectedServer || selectedClient) return;
            selectedServer = true;

            levelInfoLabel.setText("Starting server...");
            this.server = new GameServer(this);            // ← FIX: مقداردهی به فیلد
            new Thread(() -> server.startServer(80)).start();
        });
        buttonPanel.getChildren().addAll(clientButton, serverButton);
        HBox centerBox = new HBox(200);
        centerBox.setAlignment(Pos.CENTER_LEFT);
        centerBox.getChildren().addAll(buttonPanel, levelInfoLabel);
        root.setCenter(centerBox);
        Scene scene = new Scene(root);
        BackgroundImage bgImage = new BackgroundImage(
                new Image(getClass().getResource("/Images/Backgrounds/Menubackground2.png").toExternalForm(),
                        1530, 800, false, true),
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(100, 100, true, true, true, false) // ← تمام صفحه
        );
        root.setBackground(new Background(bgImage));
        playStage.setFullScreen(true);//اما این فول اسکینه
        playStage.setScene(scene);
        playStage.show();
    }
    private Button createLevelButton(String text, String info, Label infoLabel) {
        Button button = new Button(text);
        button.setStyle("-fx-font-size: 45px; -fx-background-color: transparent; -fx-text-fill: #707070; -fx-font-weight: bold;");

        button.setOnMouseEntered(e -> {
            if (!selectedClient && !selectedServer) {
                levelInfoLabel.setText(info);
               }
            button.setStyle("-fx-font-size: 40px; -fx-background-color: transparent; -fx-text-fill: #ffffff; -fx-font-weight: bold;");

        });
        button.setOnMouseExited(e -> {
            if (!selectedClient && !selectedServer)
                            levelInfoLabel.setText(" ");

            button.setStyle("-fx-font-size: 45px; -fx-background-color: transparent; -fx-text-fill: #707070; -fx-font-weight: bold;");
        });
        return button;
    }
    public void setLevelInfoLabel(String text) {
        Platform.runLater(() -> levelInfoLabel.setText(text));
    }
    public void playGame() {
        Platform.runLater(() -> {
            Stage stage = new Stage();
            ChoseSeed choseSeed = new ChoseSeed();
            System.out.println("server ist "+server);
            System.out.println("client ist "+client);

            // اگر سروری یا کلاینتی، بهش اطلاع بده:
            if (selectedServer) {
                this.client = new GameClient(this);
            } else if (selectedClient) {
                this.server = new GameServer(this);
            }

            choseSeed.show(stage);
        });}
    public void playGameAsServer(GameServer server) {
        Platform.runLater(() -> {
            Stage stage = new Stage();
            ChoseSeed choseSeed = new ChoseSeed();
            choseSeed.hasMultiPlayer = true;
            choseSeed.setGameServer(server);           // به ChoseSeed بگو سروری
            server.setChoseSeed(choseSeed);           // تا بعداً checkStartGame نال نباشه
            choseSeed.show(stage);
        });
    }
    public void SetGameSceneServer(GameScene gc) {
        server.setGameScene(gc);
    }

    /** وقتی کلاینت وصل شد و باید UI انتخاب سید را برای کلاینت باز کنیم */
    public void playGameAsClient(GameClient client) {
        Platform.runLater(() -> {
            Stage stage = new Stage();
            ChoseSeed choseSeed = new ChoseSeed();
            choseSeed.hasMultiPlayer = true;
            choseSeed.setGameClient(client);          // به ChoseSeed بگو کلاینتی
            client.setChoseSeed(choseSeed);           // تا وقتی START_GAME رسید، null نباشه
            choseSeed.show(stage);
        });
    }
    }

