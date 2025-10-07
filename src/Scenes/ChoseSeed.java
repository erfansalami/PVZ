package Scenes;

import Socket.GameClient;
import Socket.GameServer;

import Zombies.SpawnZombie;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class ChoseSeed {
    private static ChoseSeed currentInstance;
    public static List<String> selectedPlants = new ArrayList<>();
    private List<String> finalPlants = new ArrayList<>();
    private final Button playButton = new Button("▶ PLAY");
    public boolean hasMultiPlayer = false;
    public boolean hasReady = false;
    public boolean heIsServer = false;
    public static boolean hatNicht;
     public GameServer  gameServer;
     public GameClient gameClient;
    Stage primaryStage;
    MultiPlayerScene mps = new MultiPlayerScene();
    GameScene game ;
    SpawnZombie sz;
    public ChoseSeed() {
        currentInstance = this;

    }

    public void show(Stage primaryStage) {
        selectedPlants.clear();
        finalPlants.clear();
        this.primaryStage = primaryStage;
        Main.MusicPlayer.stop();
        if (Main.isSoundOn) {
            Media media1 = new Media(getClass().getResource("/Musics/audio_Look_up_at_the_Sky.mp3").toExternalForm());
            Main.MusicPlayer = new MediaPlayer(media1);
            Main.MusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            Main.MusicPlayer.play(); }
        BorderPane root = new BorderPane();
        BackgroundImage bgImage = new BackgroundImage(
                new Image(getClass().getResource("/Images/Backgrounds/seedchose.jpg").toExternalForm(),
                        1920, 1080, false, true), // اندازه کامل و بدون preserveRatio
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true)
        );


        root.setBackground(new Background(bgImage));
        root.setPadding(new Insets(50));


        // کانتینر اصلی
        VBox mainContainer = new VBox(60); // قبلاً 100 بود، خیلی فاصله زیاد می‌داد
        mainContainer.setPadding(new Insets(0, 0, 0, 0));
        mainContainer.setAlignment(Pos.TOP_CENTER);


        // گیاهای انتخاب شده
        HBox selectedPanel = new HBox(10);
        selectedPanel.setPrefHeight(110);
        selectedPanel.setAlignment(Pos.CENTER);
        selectedPanel.setPadding(new Insets(10, 0, -15, 0)); // کمی پایین‌ترش رو تنظیم کن




        //گیاهای موجود
        HBox availablePanel = new HBox(20);
        availablePanel.setAlignment(Pos.CENTER_LEFT);

        HBox availablePanel2 = new HBox(20);
        availablePanel2.setAlignment(Pos.CENTER_LEFT);
        addPlantTo(availablePanel, "Gravebuster", "/Images/Cards/GraveBuster.png", selectedPanel);
        if (!hatNicht) {
            addPlantTo(availablePanel, "CoffeeBean", "/Images/Cards/CoffeeBean.png", selectedPanel);
        }

        addPlantTo(availablePanel, "Hypnoshroom", "/Images/Cards/HypnoShroom.png", selectedPanel);
        addPlantTo(availablePanel, "Puffshroom", "/Images/Cards/PuffShroom.png", selectedPanel);
        addPlantTo(availablePanel, "Scaredyshroom", "/Images/Cards/ScaredyShroom.png", selectedPanel);
        addPlantTo(availablePanel, "Doomshroom", "/Images/Cards/DoomShroom.png", selectedPanel);
        addPlantTo(availablePanel, "Iceshroom", "/Images/Cards/IceShroom.png", selectedPanel);
        addPlantTo(availablePanel, "Blover", "/Images/Cards/Blover.png", selectedPanel);
        addPlantTo(availablePanel, "Plantern", "/Images/Cards/Plantern.png", selectedPanel);

        addPlantTo(availablePanel2, "NormalPeashooter", "/Images/Cards/PeashoterCard.png" , selectedPanel);
        addPlantTo(availablePanel2, "SunFlower", "/Images/Cards/FlowerCard.png" , selectedPanel);
        addPlantTo(availablePanel2, "Repeater", "/Images/Cards/RepeaterCard.png", selectedPanel);
        addPlantTo(availablePanel2, "SnowPea", "/Images/Cards/SnowshoterCard.png", selectedPanel);

        addPlantTo(availablePanel2, "cherrybombCard", "/Images/Cards/cherrybombCard.png", selectedPanel);
        addPlantTo(availablePanel2, "jalapenoCard", "/Images/Cards/jalapenoCard.png", selectedPanel);
        addPlantTo(availablePanel2, "tallNutCard", "/Images/Cards/tallNutCard.png", selectedPanel);
        addPlantTo(availablePanel2, "wallnutCard", "/Images/Cards/wallnutCard.png", selectedPanel);

        mainContainer.getChildren().addAll(selectedPanel, availablePanel, availablePanel2);
        root.setCenter(mainContainer);

        // باتن های پایین
        HBox buttonBar = new HBox(20);
        buttonBar.setAlignment(Pos.CENTER_RIGHT);
        buttonBar.setPadding(new Insets(0, 30, 30, 0)); // محل قرار گیریشون

        // تنظیم باتن ها
        playButton.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-background-color: #000000; -fx-text-fill: #ffffff;");
        playButton.setDisable(true);
        playButton.setOnAction(e -> {
            if (!hasMultiPlayer) {
                hereWeGo();
            }else {
                readyToPlay();
            }

        });
        Button refreshButton = new Button("🔁");
        refreshButton.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-background-color: #000000; -fx-text-fill: #ff5050;");
        refreshButton.setOnAction(e -> {
            selectedPlants.clear();
            finalPlants.clear();
            selectedPanel.getChildren().clear();
            playButton.setDisable(true);
        });
        Button RandButton = new Button("\uD83C\uDFB2");
        RandButton.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-background-color: #000000; -fx-text-fill: #ff5050;");
        RandButton.setOnAction(e -> {
            fillRandom();
        });

        // لیبل بالا
        Label infoTopLabel = new Label("Select Your Seed");
        infoTopLabel.setStyle(
                "-fx-text-fill: linear-gradient(to right, #fbfb88, #f5f5dc);" +
                        "-fx-font-size: 36px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 6, 0, 2, 2);" +
                        "-fx-background-color: rgb(126,66,0);" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-color: #f5f5dc;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-padding: 6 20 6 20;"
        );
        infoTopLabel.setAlignment(Pos.CENTER);
        ;

        HBox topBox = new HBox(infoTopLabel);
        topBox.setAlignment(Pos.TOP_CENTER);
        topBox.setPadding(new Insets(-20, 0, 0, 0)); // فاصله از بالا (قبلاً نداشت)
        root.setTop(topBox);




        buttonBar.getChildren().addAll(RandButton ,refreshButton, playButton );
        root.setBottom(buttonBar);
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Plants vs Zombies");
        primaryStage.show();

// اینجا بذار
        Platform.runLater(() -> {
            primaryStage.setMaximized(true);
            primaryStage.centerOnScreen();
        });


    }

    private void addPlantTo(HBox panel, String name, String imgPath, HBox selectedPanel) {
        ImageView imageView = new ImageView(new Image(getClass().getResource(imgPath).toExternalForm()));
        imageView.setFitWidth(100);
        imageView.setFitHeight(120);
        imageView.setOnMouseClicked(e -> {
            if (finalPlants.size() < 6 && !finalPlants.contains(name)) {
                selectedPlants.add(name);
                finalPlants.add(name);

                ImageView selectedView = new ImageView(imageView.getImage());
                selectedView.setFitWidth(80);
                selectedView.setFitHeight(100);
                selectedPanel.getChildren().add(selectedView);
                if (finalPlants.size() == 6) {
                    playButton.setDisable(false);
                }
            }
        });
        panel.getChildren().add(imageView);
    }

    // بزن بریم برای پردازش بازی
    public void hereWeGo(){
        Main.MusicPlayer.stop();
        if (Main.isSoundOn) {
            Media media1 = new Media(getClass().getResource("/Musics/game.mp3").toExternalForm());
            Main.MusicPlayer = new MediaPlayer(media1);
            Main.MusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            Main.MusicPlayer.play();
        }

        game = new GameScene(hatNicht);
        if (game.getRoot() == null) System.err.println("Error: GameScene root is null!");

        if (!hasMultiPlayer) {
            // وقتی مولتی پلی نیست
             this.sz = new SpawnZombie(game);
        } else if(heIsServer && gameServer != null) {
            // برای سرور
            gameServer.setGameScene(game);
            System.out.println("Server received GameScene");
        } else if(!heIsServer && gameClient != null) {
            // برای کلاینت
            gameClient.getGameScene(game);
            System.out.println("Client received GameScene");
        }

        primaryStage.setScene(game.getScene());
        primaryStage.show();
    }
    // ست کردن بازی برای سرور
    public void setGameServer(GameServer server) {
        if (server == null) {System.out.println("server is null");}
        else{System.out.println("server is " + server);}
        this.gameServer = server;
        gameServer.setGameScene(this.game);
        this.hasMultiPlayer = true;
        this.heIsServer = true;
    }

    //ست کردن کلاینت
    public void setGameClient(GameClient client) {
        if (client == null) {System.out.println("client is null");}
        else{System.out.println("client is "+client);}
        this.gameClient = client;
        gameClient.getGameScene(this.game);
        this.hasMultiPlayer = true;
    }


    public void readyToPlay() {
        playButton.setText("READY");
        playButton.setOnAction(e -> {}); // دیگه غیر فعال بشه
        hasReady = true;

        if (heIsServer && gameServer != null) {
            gameServer.setServerReady(); // سرور خودش رو اماده کنه
        } else if (!heIsServer && gameClient != null) {
            gameClient.sendReadyMessage();  // به سرور اطلاع میده آماده‌ست
        }
        else {
            System.out.println("EmpfangsFehler!");
            System.out.println("heIsServer = " + heIsServer);
            System.out.println("MultiPlayer = " + hasMultiPlayer);
            System.out.println("gameServer = " + gameServer);
            System.out.println("gameClient = " + gameClient);

        }
    }
    public void fillRandom() {
        // پاک کردن گیاهای قبلی
        selectedPlants.clear();
        finalPlants.clear();

        List<String> availablePlants = new ArrayList<>();

        // گیاهان پنل بالا
        availablePlants.add("Gravebuster");
        if (!hatNicht) {
            availablePlants.add("CoffeeBean");
        }
        availablePlants.add("Hypnoshroom");
        availablePlants.add("Puffshroom");
        availablePlants.add("Scaredyshroom");
        availablePlants.add("Doomshroom");
        availablePlants.add("Iceshroom");
        availablePlants.add("Blover");
        availablePlants.add("Plantern");

        // گیاهان پنل پایین
        availablePlants.add("NormalPeashooter");
        availablePlants.add("SunFlower");
        availablePlants.add("Repeater");
        availablePlants.add("SnowPea");
        availablePlants.add("cherrybombCard");
        availablePlants.add("jalapenoCard");
        availablePlants.add("tallNutCard");
        availablePlants.add("wallnutCard");

        // انتخاب تصادفی 6 گیاه
        Random random = new Random();
        while (finalPlants.size() < 6 && !availablePlants.isEmpty()) {
            int randomIndex = random.nextInt(availablePlants.size());
            String randomPlant = availablePlants.get(randomIndex);

            if (!finalPlants.contains(randomPlant)) {
                finalPlants.add(randomPlant);
                selectedPlants.add(randomPlant);
            }
        }

        // اپدیت کردن دوباره گیاها
        HBox selectedPanel = (HBox) ((VBox) ((BorderPane) primaryStage.getScene().getRoot()).getCenter()).getChildren().get(0);
        selectedPanel.getChildren().clear();

        // دوباره قرار دادنشون
        for (String plant : finalPlants) {
            String imgPath = getImagePathForPlant(plant);
            ImageView selectedView = new ImageView(new Image(getClass().getResource(imgPath).toExternalForm()));
            selectedView.setFitWidth(80);
            selectedView.setFitHeight(100);
            selectedPanel.getChildren().add(selectedView);
        }
        playButton.setDisable(finalPlants.size() != 6);
    }

    private String getImagePathForPlant(String plantName) {
        switch (plantName) {
            case "Gravebuster": return "/Images/Cards/GraveBuster.png";
            case "CoffeeBean": return "/Images/Cards/CoffeeBean.png";
            case "Hypnoshroom": return "/Images/Cards/HypnoShroom.png";
            case "Puffshroom": return "/Images/Cards/PuffShroom.png";
            case "Scaredyshroom": return "/Images/Cards/ScaredyShroom.png";
            case "Doomshroom": return "/Images/Cards/DoomShroom.png";
            case "Iceshroom": return "/Images/Cards/IceShroom.png";
            case "Blover": return "/Images/Cards/Blover.png";
            case "Plantern": return "/Images/Cards/Plantern.png";
            case "NormalPeashooter": return "/Images/Cards/PeashoterCard.png";
            case "SunFlower": return "/Images/Cards/FlowerCard.png";
            case "Repeater": return "/Images/Cards/RepeaterCard.png";
            case "SnowPea": return "/Images/Cards/SnowshoterCard.png";
            case "cherrybombCard": return "/Images/Cards/cherrybombCard.png";
            case "jalapenoCard": return "/Images/Cards/jalapenoCard.png";
            case "tallNutCard": return "/Images/Cards/tallNutCard.png";
            case "wallnutCard": return "/Images/Cards/wallnutCard.png";
            default: return "";
        }
    }
    public static ChoseSeed getCurrentInstance() {
        return currentInstance;
    }

    public SpawnZombie getSpawnZombie() {
        return sz;
    }
}
