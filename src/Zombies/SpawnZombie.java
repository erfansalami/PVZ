package Zombies;

import Details.TombStone;
import Scenes.GameScene;
import Socket.GameServer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class SpawnZombie {
    private Timeline spawnTimeline;
    private Timeline warTimeline;
    private final Random random;
    private double gameTime = 0;
    public GameScene gameScene;
    private boolean heIsServer = false;

    public SpawnZombie(GameScene gameScene) {
        this.gameScene = gameScene;
        this.random = new Random();

        startSpawnTimeline();
        startWarTimeline();
    }

    private void startSpawnTimeline() {
        spawnTimeline = new Timeline(new KeyFrame(Duration.seconds(5), e -> {
            gameTime += 5;

            if (gameTime > 120) {
                spawnTimeline.stop();
                checkIfWinConditionMet();
                return;
            }
            if(gameTime>=10){
                spawnFromTombstones();
            }

            spawnZombie();
        }));
        spawnTimeline.setCycleCount(Timeline.INDEFINITE);
        spawnTimeline.play();
    }

    private void startWarTimeline() {
        warTimeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> spawnZombieWar()));
        warTimeline.setCycleCount(Timeline.INDEFINITE);
        warTimeline.play();
    }

    private void spawnZombie() {
        int row = random.nextInt(5);
        Zombies zombie = null;

        if (gameTime <= 30) {
            zombie = new Normalzombie(row);
        } else if (gameTime>=32||gameTime <= 57) {
            zombie = (random.nextInt(2) == 0) ? new Coneheadzombie(row) : new Normalzombie(row);
        } else if (gameTime>=70||gameTime <=80) {
            int type = random.nextInt(3);
            zombie = switch (type) {
                case 0 -> new Shieldzombie(row);
                case 1 -> new Normalzombie(row);
                case 2 -> new Coneheadzombie(row);
                default -> null;
            };
        } else if (gameTime>=86||gameTime <=105) {
            int type = random.nextInt(4);
            zombie = switch (type) {
                case 0 -> new Shieldzombie(row);
                case 1 -> new Normalzombie(row);
                case 2 -> new Coneheadzombie(row);
                case 3 -> new Impzombie(row);
                default -> null;
            };
        }

        if (zombie != null) {
            gameScene.getZombie(zombie, row);
            if (heIsServer) GameServer.getZombies(zombie, row);
        }
    }

    private void spawnZombieWar() {
        if ((gameTime >=62 && gameTime <= 65) || (gameTime >= 115 && gameTime <= 120)) {
            for (int r = 0; r < 5; r++) {
                Zombies z1 = generateRandomZombie(r);
                Zombies z2 = generateRandomZombie(r);
                Zombies z3 = null;

                if (gameTime >= 105) {
                    z3 = generateStrongZombie(r);
                }

                gameScene.getZombie(z1, r);
                gameScene.getZombie(z2, r);
                if (z3 != null) gameScene.getZombie(z3, r);

                if (heIsServer) {
                    GameServer.getZombies(z1, r);
                    GameServer.getZombies(z2, r);
                    if (z3 != null) GameServer.getZombies(z3, r);
                }
            }
        }
    }


    private Zombies generateRandomZombie(int row) {
        return (random.nextInt(2) == 0) ? new Normalzombie(row) : new Coneheadzombie(row);
    }
    public void spawnFromTombstones() {
        List<int[]> toClear = new ArrayList<>();

        for (TombStone ts : gameScene.tmArray) {
            int row = ts.getRow();
            int col = ts.getCol();

            // ساخت زامبی
            Zombies zombie = new Normalzombie(row);

            // محاسبه مختصات قبر
            double tileX = 420 + col * 116;
            double tileY = 90 + row * 135;
            double offsetX = (116 - zombie.getImageView().getFitWidth()) / 2;
            double offsetY = (135 - zombie.getImageView().getFitHeight()) / 2;

            // ست کردن مختصات روی قبر
            zombie.getImageView().setLayoutX(tileX + offsetX);
            zombie.getImageView().setLayoutY(tileY + offsetY);
            zombie.getImageView().setTranslateX(0);

            // اضافه کردن به بازی
            gameScene.getZombie(zombie, row);

            if (heIsServer) {
                GameServer.getZombies(zombie, row);
            }

            toClear.add(new int[]{row, col});
        }

        // پاک کردن همه قبرها بعد از اسپاون
        for (int[] coords : toClear) {
            gameScene.clearTombStone(coords[0], coords[1]);
        }
    }

    private Zombies generateStrongZombie(int row) {
        return switch (random.nextInt(4)) {
            case 0 -> new Normalzombie(row);
            case 1 -> new Coneheadzombie(row);
            case 2 -> new Impzombie(row);
            case 3 -> new Shieldzombie(row);
            default -> null;
        };
    }

    private void checkIfWinConditionMet() {
        Timeline checkLoop = new Timeline(new KeyFrame(Duration.seconds(0.5), ev -> {
            System.out.println("Checking if zombies list is empty: size = " + gameScene.zombies.size());
            if (gameScene.zombies.isEmpty() && !gameScene.iswin && !gameScene.isGameOver ) {
                gameScene.iswin = true;

                Platform.runLater(() -> {
                    if (gameScene.getRoot() != null &&
                            gameScene.getRoot().getScene() != null &&
                            gameScene.getRoot().getScene().getWindow() instanceof Stage stage) {
                        gameScene.showWinStage(stage);
                    }
                });

            }
        }));
        checkLoop.setCycleCount(Timeline.INDEFINITE);
        checkLoop.play();

    }


    public void stop() {
        if (spawnTimeline != null) spawnTimeline.stop();
        if (warTimeline != null) warTimeline.stop();
    }

    public void setServer() {
        heIsServer = true;
    }

    public void setTimer(Double time) {
        this.gameTime = time;
    }

}
