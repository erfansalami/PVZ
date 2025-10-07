package Scenes;

import Zombies.Zombies;
import Plants.Plants;
import Details.Bullet;
import Details.LawnMower;
import Details.Sun;
import Details.TombStone;
import Grids.PlantsGrid;
import Grids.ZombiesGrid;
import Scenes.MainMenu;
import Zombies.SpawnZombie;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.*;

import static javafx.scene.paint.Color.TRANSPARENT;

public class GameScene {
    private  final Scene scene;
    public GameScene gameScene;
    private final Set<String> clearedFogCells = new HashSet<>();
    public  Map<String, ImageView> fogMap = new HashMap<>();
    public static final double DEFAULT_FOG_OPACITY = 0.5  ;

    //
    boolean hasMultiPlayer=false;
    public int money = 1000;
    public Pane root;
    private GridPane grid;
    public  Label moneyLabel;
    private Random random = new Random();
    public  double gameTime=0;
     TranslateTransition tt ;
    public static boolean hasNight =false;
    public SeedBank seedBank;

    //
    public  boolean iswin=false;
    public boolean isGameOver = false;
    protected boolean  fromSave = false;

    //
    public VBox sideBar;


    public  List<Zombies> zombies = new ArrayList<>();
    public  List<Bullet> bullets = new ArrayList<>();
//    public static List <Crater> craters = new ArrayList<>();
    public  boolean[][] burnedCells = new boolean[5][9];


    public  ArrayList<TombStone> tmArray  = new ArrayList<>();// آرایه ای برای ذخیره قبر ها
    public boolean hasReturned=false;

    public  PlantsGrid plantsGrid = new PlantsGrid(5, 10);//برای همه کلاس ها
    public  ZombiesGrid zombiesGrid = new ZombiesGrid(5 , this);

    //
    public Zombies Z = null;
    public Plants plant;

    //
    private Timeline sunSpawner;
    private Timeline plantsUpdater;
    private Timeline mowerChecker;;
    public  int tileWidth;
    public  int tileHeight;

    //







    public GameScene(boolean hasNight) {
        gameScene=this;
        this.hasNight = hasNight;
        root = new Pane();  // این خط را اضافه کنید
        String path = "/Images/Backgrounds/Background.jpg";
        if (hasNight) {
            path = "/Images/Backgrounds/Background2.jpg";
            money = 5000;
        }
        // پس‌زمینه
        ImageView bg = new ImageView(new Image(getClass().getResource(path).toExternalForm()));
        bg.setFitWidth(1530);
        bg.setFitHeight(800);
        root.getChildren().add(bg);


        // گرید بازی
        grid = new GridPane();
        int Lx=420 , Ly=90;
        if (hasNight) {
            Lx=380; Ly=90;
        }
        grid.setLayoutX(Lx);
        grid.setLayoutY(Ly);
         tileWidth = 116;
         tileHeight = 135;

         // چیدمان تایتل ها
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 11; col++) {
                StackPane tile = new StackPane();
                tile.setPrefSize(tileWidth, tileHeight);

                Rectangle rect = new Rectangle(tileWidth, tileHeight);
                rect.setFill(TRANSPARENT);
                rect.setStroke(TRANSPARENT);

                int r = row, c = col;
                if (!corrcetNums(r,c) ) {
                tile.setOnMouseClicked(e -> {
                    seedBank.plantOnTile(r, c, tile);
                });
                tile.getChildren().add(rect);

                    // بوجود اوردن مه
                    if (col >= 3 && hasNight) {
                        ImageView fog = new ImageView(new Image(getClass().getResource("/Images/Details/ffog.png").toExternalForm()));
                        fog.setFitWidth(120);
                        fog.setFitHeight(130);
                        fog.setOpacity(DEFAULT_FOG_OPACITY);

                        tile.getChildren().add(fog);
                        fogMap.put(r + "-" + c, fog);

                    }
                grid.add(tile, col, row);
            }}
        }

        // ماشین چمن زنی
        for (int r = 0; r < 5; r++) {
            LawnMower mower = new LawnMower(r , this);
           root.getChildren().add(mower.getView());

            Timeline mowerChecker = new Timeline(new KeyFrame(Duration.millis(50), e -> mower.checkForZombieTrigger()));
            mowerChecker.setCycleCount(Timeline.INDEFINITE);
            mowerChecker.play();
        }

        if (hasNight && this.getClass() == GameScene.class) InitializeTombStone();






        // لیبل پول
        moneyLabel = new Label("☀ "+ money);
        moneyLabel.setStyle("-fx-font-size: 42px; -fx-text-fill: yellow;");

        // نوار انتخاب گیاهان
        VBox sideBar = new VBox(20);
        sideBar.setLayoutX(10);
        sideBar.setLayoutY(6);
         seedBank = new SeedBank(this , false);
        sideBar.getChildren().addAll(moneyLabel, seedBank.getCardContainer());

        root.getChildren().addAll(grid, sideBar);




        // تولید خورشید
         sunSpawner = new Timeline(new KeyFrame(Duration.seconds(10), e -> spawnSun(tileWidth, tileHeight)));
        sunSpawner.setCycleCount(Timeline.INDEFINITE);
        sunSpawner.play();



        // آپدیت پلنتز در هر فریم
         plantsUpdater = new Timeline(new KeyFrame(Duration.millis(50), e -> {
            gameTime+=0.05;
            for (int r = 0; r < 5; r++) {
                for (int c = 0; c < 9; c++) {
                    Plants plant = plantsGrid.getPlant(r, c);
                    if (plant != null) {
                        plant.update();
                    }

                }
            }
        }));
        plantsUpdater.setCycleCount(Timeline.INDEFINITE);
        plantsUpdater.play();

        this.scene = new Scene(root, 1530, 800);
        // تنظیم دکمه ای برای سیو
        if(!hasMultiPlayer){
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case S:
                    saveGame();
                    break;
                case ESCAPE:
                    Main.MusicPlayer.stop();
                    Stage cur = (Stage) scene.getWindow(); // گرفتن استیج فعلی
                    cur.close();

                    Stage menuStage = new Stage();
                    MainMenu mainMenu = new MainMenu(menuStage);
                    menuStage.setScene(mainMenu.getScene());
                    menuStage.setTitle("Main Menu");
                    menuStage.show();
                    break;
            }

        });}

    }
    // تابع سیو
    public void saveGame() {
        try (FileWriter writer = new FileWriter("savegame.txt")) {

            // ذخیره زمان و پول
            writer.write("GameTime=" + gameTime + "\n");
            writer.write("Money=" + money + "\n");
            writer.write("Night="+ hasNight + "\n");

            // ذخیره گیاهان
            writer.write("Plants:\n");
            for (int r = 0; r < 5; r++) {
                for (int c = 0; c < 10; c++) {
                    Plants plant = plantsGrid.getPlant(r, c);
                    if (plant != null) {

                        writer.write(r + "," + c + "," + plant.getHealth() + "," + plant.getClass().getSimpleName() + ","+ plant.isSleeping()+ "\n");
                    }
                }
            }

            // ذخیره زامبی‌ها
            writer.write("Zombies:\n");
            for (Zombies z : zombies) {
                int row = z.getRow();
                double x = z.getImageView().getLayoutX() + z.getImageView().getTranslateX();
                writer.write(row + "," + x + "," + z.getHealth() + "," + z.getClass().getSimpleName() + "\n");
            }

            // ذخیره گیاهان انتخاب‌شده
            writer.write("SelectedPlants:\n");
            for (String plantName : ChoseSeed.selectedPlants) {
                writer.write(plantName + "\n");
            }
            writer.write("TombStone:\n");
            for (TombStone tombStone : tmArray) {
                writer.write(tombStone.getRow() + ","+ tombStone.getCol() + "\n");
            }
            writer.write("Crater:\n");
            for(int i = 0 ; i<5 ; i++){
                for(int j = 0 ;j<9 ; j++){
                    if (plantsGrid.burnedCells[i][j])
                        writer.write(i + "," + j + "\n");
                }
            }

            System.out.println("Game saved");
        } catch (IOException e) {
            System.out.println("Game save failed");
        }
    }


    public  void getZombie(Zombies Z, int row) {
        if(root == null) {
            System.err.println("Error: root is null!");
            return;
        }
        gameScene.Z = Z;
        if(gameTime>140 && zombies==null) {
            showWinStage(
                    (Stage) root.getScene().getWindow()
            );
        }

        root.getChildren().add(Z.getImageView());
        Z.zombiegamesence(gameScene);
        Z.startMoving(root);
        zombies.add(Z);
        zombiesGrid.addZombie(Z, row);

    }
    public void spawnSun(int tileWidth, int tileHeight) {
        int randomRow = random.nextInt(5);
        int randomCol = random.nextInt(9);
        double x = 420 + randomCol * tileWidth;
        double y = 90 + randomRow * tileHeight;

        final Sun[] sunHolder = new Sun[1];
        sunHolder[0] = new Sun(() -> {
            money += 25;
            moneyLabel.setText("☀ " + money);
            sunHolder[0].getImageView().setVisible(false);
        });
        Sun sun = sunHolder[0];
        sun.setPosition(x + (tileWidth - 80) / 2, 0);
        root.getChildren().add(sun.getImageView());

         tt = new TranslateTransition(Duration.seconds(2), sun.getImageView());
        double finalY = y + (tileHeight - 80) / 2;
        tt.setToY(finalY);
        tt.setOnFinished(ev -> {
            sun.getImageView().setLayoutY(finalY);
            sun.getImageView().setTranslateY(0);
            PauseTransition delay = new PauseTransition(Duration.seconds(10));
            delay.setOnFinished(e -> sun.getImageView().setVisible(false));
            delay.play();
        });
        tt.play();
    }

//    public static void showGameOverStage(Stage currentStage) {
//
//        // مطمئن شویم روی JavaFX Application Thread اجرا می‌شود
//        Main.MusicPlayer.stop();
//        currentStage.close();
//        StopEntities();
//        Platform.runLater(() -> {
//
//            /* ---------- Stage & Root ---------- */
//            Stage stage = new Stage();
//            StackPane root = new StackPane();
//            root.setPrefSize(800, 600);
//
//            /* ---------- پس‌زمینه‌ی تمام‌صفحه ---------- */
//            BackgroundImage bgImage = new BackgroundImage(
//                    new Image(GameScene.class.getResource("/Images/Loss.jpg").toExternalForm()),
//                    BackgroundRepeat.NO_REPEAT,
//                    BackgroundRepeat.NO_REPEAT,
//                    BackgroundPosition.CENTER,
//                    new BackgroundSize(
//                            100, 100,   // درصد
//                            true, true, // نسبت‌به ریشه
//                            true, false // کاور کامل
//                    )
//            );
//            root.setBackground(new Background(bgImage));
//
//            /* ---------- دکمه‌ی بازگشت ---------- */
//            Button backButton = new Button("↩ بازگشت به منو");
//            backButton.setStyle("""
//                    -fx-font-size: 22px;
//                    -fx-font-weight: bold;
//                    -fx-background-radius: 15;
//                    -fx-background-color: rgba(0,0,0,0.75);
//                    -fx-text-fill: #ffffff;
//                    -fx-padding: 10 25 10 25;
//                    """);
//
//            backButton.setOnAction(e -> {
//                // تمام پنجره‌های بازی فعلی را ببند
//                Stage cur = (Stage) backButton.getScene().getWindow();
//                cur.close();
//
//                /* اگر بازی پنجره‌های دیگری دارد می‌توان اینجا نیز cur.getOwner() یا
//                   StageHelper.getStages()‎ را بست – بسته به معماری پروژه‌ات */
//
//                /* ---------- بازگشت به منو ---------- */
//                Stage menuStage = new Stage();
//                MainMenu mainMenu = new MainMenu(menuStage);   // سازندهٔ MainMenu، استیج را می‌گیرد
//                menuStage.setScene(mainMenu.getScene());
//                menuStage.setTitle("Main Menu");
//                menuStage.show();
//            });
//
//            StackPane.setAlignment(backButton, Pos.CENTER);
//            root.getChildren().add(backButton);
//
//            /* ---------- نهایی‌سازی ---------- */
//            stage.setScene(new Scene(root));
//            stage.setTitle("Game Over");
//            stage.show();
//        });
//    }

    public  void showGameOverStage(Stage currentStage) {
        isGameOver=true;
        Main.MusicPlayer.stop();
        if (Main.isSoundOn) {
            Media media1 = new Media(GameScene.class.getResource("/Musics/audiolosemusic.mp3").toExternalForm());
            Main.MusicPlayer = new MediaPlayer(media1);
            Main.MusicPlayer.play();
        }
        currentStage.close();
        StopEntities();
        Platform.runLater(() -> {

            Stage stage = new Stage();
            StackPane root = new StackPane();
            root.setPrefSize(800, 600);

            BackgroundImage bgImage = new BackgroundImage(
                    new Image(GameScene.class.getResource("/Images/Backgrounds/Loss.jpg").toExternalForm()),
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(
                            100, 100,
                            true, true,
                            true, false
                    )
            );
            root.setBackground(new Background(bgImage));

            Button backButton = new Button("↩️ بازگشت به منو");
            backButton.setStyle("""
                    -fx-font-size: 22px;
                    -fx-font-weight: bold;
                    -fx-background-radius: 15;
                    -fx-background-color: rgba(0,0,0,0.75);
                    -fx-text-fill: #ffffff;
                    -fx-padding: 10 25 10 25;
                    """);

            backButton.setOnAction(e -> {

                Stage cur = (Stage) backButton.getScene().getWindow();
                cur.close();


                Stage menuStage = new Stage();
                MainMenu mainMenu = new MainMenu(menuStage);
                menuStage.setScene(mainMenu.getScene());
                menuStage.setTitle("Main Menu");
                menuStage.show();
            });

            StackPane.setAlignment(backButton, Pos.CENTER);
            root.getChildren().add(backButton);


            stage.setScene(new Scene(root));
            stage.setTitle("Game Over");
            stage.show();
        });
    }
//    public static void showWinStage(Stage currentStage) {
//
//        Main.MusicPlayer.stop();
//
//
//
//
//
//        currentStage.close();
//        StopEntities();
//        Platform.runLater(() -> {
//            currentStage.close();
//
//            /* ---------- Stage & Root ---------- */
//            Stage stage = new Stage();
//            StackPane root = new StackPane();
//            root.setPrefSize(800, 600);
//
//            /* ---------- پس‌زمینه‌ی تمام‌صفحه ---------- */
//            BackgroundImage bgImage = new BackgroundImage(
//                    new Image(GameScene.class.getResource("/Images/Win.jpg").toExternalForm()),
//                    BackgroundRepeat.NO_REPEAT,
//                    BackgroundRepeat.NO_REPEAT,
//                    BackgroundPosition.CENTER,
//                    new BackgroundSize(
//                            100, 100,   // درصد
//                            true, true, // نسبت‌به ریشه
//                            true, false // کاور کامل
//                    )
//            );
//            root.setBackground(new Background(bgImage));
//
//            /* ---------- دکمه‌ی بازگشت ---------- */
//            Button backButton = new Button("↩ بازگشت به منو");
//            backButton.setStyle("""
//                    -fx-font-size: 22px;
//                    -fx-font-weight: bold;
//                    -fx-background-radius: 15;
//                    -fx-background-color: rgba(0,0,0,0.75);
//                    -fx-text-fill: #ffffff;
//                    -fx-padding: 10 25 10 25;
//                    """);
//
//            backButton.setOnAction(e -> {
//                // تمام پنجره‌های بازی فعلی را ببند
//                Stage cur = (Stage) backButton.getScene().getWindow();
//                cur.close();
//
//                /* اگر بازی پنجره‌های دیگری دارد می‌توان اینجا نیز cur.getOwner() یا
//                   StageHelper.getStages()‎ را بست – بسته به معماری پروژه‌ات */
//
//                /* ---------- بازگشت به منو ---------- */
//                Stage menuStage = new Stage();
//                MainMenu mainMenu = new MainMenu(menuStage);   // سازندهٔ MainMenu، استیج را می‌گیرد
//                menuStage.setScene(mainMenu.getScene());
//                menuStage.setTitle("Main Menu");
//                menuStage.show();
//            });
//
//            StackPane.setAlignment(backButton, Pos.CENTER);
//            root.getChildren().add(backButton);
//
//            /* ---------- نهایی‌سازی ---------- */
//            stage.setScene(new Scene(root));
//            stage.setTitle("Game Over");
//            stage.show();
//        });
//    }

public  void showWinStage(Stage currentStage) {

    Main.MusicPlayer.stop();
    if (Main.isSoundOn) {
        Media media1 = new Media(GameScene.class.getResource("/Musics/audiowinmusic.mp3").toExternalForm());
        Main.MusicPlayer = new MediaPlayer(media1);
        Main.MusicPlayer.play();
    }
    currentStage.close();
    StopEntities();
    Platform.runLater(() -> {
        currentStage.close();


        Stage stage = new Stage();
        StackPane root = new StackPane();
        root.setPrefSize(800, 600);


        BackgroundImage bgImage = new BackgroundImage(
                new Image(GameScene.class.getResource("/Images/Backgrounds/Win.jpg").toExternalForm()),
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(
                        100, 100,
                        true, true,
                        true, false
                )
        );
        root.setBackground(new Background(bgImage));


        Button backButton = new Button("↩️ بازگشت به منو");
        backButton.setStyle("""
                    -fx-font-size: 22px;
                    -fx-font-weight: bold;
                    -fx-background-radius: 15;
                    -fx-background-color: rgba(0,0,0,0.75);
                    -fx-text-fill: #ffffff;
                    -fx-padding: 10 25 10 25;
                    """);
        backButton.setOnAction(e -> {

            Stage cur = (Stage) backButton.getScene().getWindow();
            cur.close();

            Stage menuStage = new Stage();
            MainMenu mainMenu = new MainMenu(menuStage);
            menuStage.setScene(mainMenu.getScene());
            menuStage.setTitle("Main Menu");
            menuStage.show();
        });

        StackPane.setAlignment(backButton, Pos.CENTER);
        root.getChildren().add(backButton);


        stage.setScene(new Scene(root));
        stage.setTitle("win");
        stage.show();
    });
}

    public  void clearFogArea(int centerRow, int centerCol, int rowRadiusBefore, int rowRadiusAfter, int colRadiusBefore, int colRadiusAfter) {
        for (int dr = -rowRadiusBefore; dr <= rowRadiusAfter; dr++) {
            for (int dc = -colRadiusBefore; dc <= colRadiusAfter; dc++) {
                int r = centerRow + dr;
                int c = centerCol + dc;

                if (r >= 0 && r < 5 && c >= 3 && c < 10) {
                    String key = r + "-" + c;
                    ImageView fog = fogMap.get(key);
                    if (fog != null) {
                        FadeTransition fade = new FadeTransition(Duration.seconds(1), fog);
                        fade.setToValue(0);

                        fade.setOnFinished(e -> {
                            if (fog.getParent() instanceof Pane parent) {
                                parent.getChildren().remove(fog);
                            }
                            fogMap.remove(key);
                        });
                        fade.play();
                    }
                }
            }
        }
    }

    public  void refillFog() {
        if (!hasNight) return;

        for (Node node : gameScene.grid.getChildren()) {
            if (node instanceof StackPane tile) {
                Integer row = GridPane.getRowIndex(tile);
                Integer col = GridPane.getColumnIndex(tile);

                if (row == null || col == null) continue;

                if (col >= 3) {
                    String key = row + "-" + col;
                    if (!fogMap.containsKey(key)) {
                        ImageView fog = new ImageView(new Image(GameScene.class.getResource("/Images/Details/ffog.png").toExternalForm()));
                        fog.setFitWidth(120);
                        fog.setFitHeight(130);
                        fog.setOpacity(DEFAULT_FOG_OPACITY);
                        tile.getChildren().add(fog);
                        fogMap.put(key, fog);
                    }
                }
            }
        }
    }


    public  void StopEntities(){

        tt.stop();
        zombies.clear();
        sunSpawner.stop();
        ChoseSeed.selectedPlants.clear();

        ChoseSeed current = ChoseSeed.getCurrentInstance();
        if(current != null) {
            SpawnZombie sz = current.getSpawnZombie();
            if(sz != null) sz.stop();
        }


        for(int i = 0 ; i<5 ; i++){
            for(int j = 0 ; j<5 ; j++){
                if(plantsGrid.grid[i][j] != null) plantsGrid.removePlant(i , j);
            }
        }
        for (ArrayList<Zombies> zom : zombiesGrid.rows) {
            for (Zombies z : zom) {
                z.die();
            }
        }
    }

    public  boolean corrcetNums(int a, int b){
        for(TombStone ts  : tmArray) {
            if(ts.getRow() == a && ts.getCol() == b) return true;
        }
        return false;
    }

//    public static boolean correctNums2(int a, int b){
//        for (Crater crater : craters) {
//            if (crater.getRow() == a && crater.getCol() == b) return false;
//        }
//        return true;
//    }


    public void clearTombStone(int row, int col) {
        Iterator<TombStone> iterator = tmArray.iterator();
        while (iterator.hasNext()) {
            TombStone ts = iterator.next();
            if (ts.getRow() == row && ts.getCol() == col) {
                iterator.remove(); // حذف امن
                ts.removing();
            }
        }
    }

//    public static void addCrater(Crater crater) {
//        craters.add(crater);
//        System.out.println("Crater added by" + ":" + crater.getRow() + "," + crater.getCol());
//    }
//    public void burnCell(int row, int col) {
//        if (plantsGrid.isValidPosition(row, col)) {
//            burnedCells[row][col] = true;
//        }
//    }


    public void InitializeTombStone() {
        if (hasNight && tmArray.isEmpty()) {

            int Imax=5;
            for (int i = 0; i < Imax; i++) {
                int tombRow = random.nextInt(4);
                int tombCol = random.nextInt(5) + 4;
                if(!corrcetNums(tombRow,tombCol)){
                    TombStone tombStone = new TombStone(tombRow, tombCol,this); // `root` = پنجره اصلی
                    tmArray.add(tombStone);
                }else {
                    Imax++;
                }

            }
        }
    }

    public Scene getScene() {
        return scene;
    }

    public GridPane getGrid() {
        return grid;
    }


    public Pane getRoot() {
        return root;
    }

}
