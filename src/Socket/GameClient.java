package Socket;

import java.io.*;
import java.net.*;

import Scenes.ChoseSeed;
import Scenes.GameScene;
import Scenes.MultiPlayerScene;
import javafx.application.Platform;
import javafx.stage.Stage;
import Zombies.*;


public class GameClient {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private MultiPlayerScene ui;
    private ChoseSeed choseSeedRef;
     GameScene gameScene;

    public GameClient(MultiPlayerScene ui) {
        this.ui = ui;
    }

    public void connectToServer(String host, int port) {
        try {
            Platform.runLater(() -> ui.setLevelInfoLabel("Searching " + host + ":" + port + "..."));

            socket = new Socket(host, port);

            in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            Platform.runLater(() -> {
                ui.setLevelInfoLabel("Connected to server: " + socket.getInetAddress());
                ui.playGameAsClient(this);  // ← مهم
            });

            listen(); // بعد از اینکه in ساخته شد

        } catch (IOException e) {
            Platform.runLater(() -> ui.setLevelInfoLabel("Failed: " + e.getMessage()));
        }
    }

    public void setChoseSeed(ChoseSeed seed) {
        this.choseSeedRef = seed;
    }

    public void sendReadyMessage() {
        sendMessage("READY");
    }

    public void sendMessage(String msg) {
        if (out != null) out.println(msg);
    }

    public void getGameScene(GameScene scene) {
        this.gameScene = scene;
        System.out.println("Client GameScene root: " +
                (gameScene != null && gameScene.getRoot() != null));
    }

    public void getSpawnZombie(String zombieName, int row) {
        Zombies Z = null;
        switch (zombieName) {
            case "NormalZombie":
                Z = new Normalzombie(row);
                break;
            case "Coneheadzombie":
                Z = new Coneheadzombie(row);
                break;
            case "Impzombie":
                Z = new Impzombie(row);
                break;
            case "Shieldzombie":
                Z = new Shieldzombie(row);
                break;
        }
        // استفاده از Platform.runLater برای اجرا در thread اصلی JavaFX
        if (Z != null) {
            Zombies finalZ = Z;
            Platform.runLater(() -> {
                    gameScene.getZombie(finalZ, row);
            });
        }
    }
    public void setLoser(){
        out.println("Im_Loser");
        System.out.println("Im_Loser and im client");
    }




    private void listen() {
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    if ("START_GAME".equals(msg) && choseSeedRef != null) {
                        Platform.runLater(() -> choseSeedRef.hereWeGo());
                    }else if(msg.startsWith("@")){
                        System.out.println("Im understand");
                        String[] parts = msg.split(":");
                        String ZombieName = parts[1];
                        int row = Integer.parseInt(parts[2]);
                        getSpawnZombie(ZombieName,row);
                    }else if ("Im_Loser".equals(msg)) {
                        Platform.runLater(() -> {
                            try {
                                Stage currentStage = (Stage) gameScene.root.getScene().getWindow();
                                gameScene.showWinStage(currentStage);
                            } catch (Exception e) {
                                System.err.println("Error handling loser message: " + e);
                            }
                        });
                        System.out.println("So im win");
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
