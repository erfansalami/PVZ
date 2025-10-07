package Socket;
import Zombies.*;

import java.io.*;
import java.net.*;

import Scenes.ChoseSeed;
import Scenes.GameScene;
import Scenes.MultiPlayerScene;
import Zombies.SpawnZombie;
import javafx.application.Platform;
import javafx.stage.Stage;

public class GameServer {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private BufferedReader in;
    private static PrintWriter out;
    private MultiPlayerScene ui;
    private boolean serverReady = false;
    private boolean clientReady = false;
    private ChoseSeed choseSeedRef; // از بیرون مقدار دهی میشه
    GameScene gc ;
    public GameServer(MultiPlayerScene ui) {
        this.ui = ui;
    }

    public void startServer(int port) {
        try {
            serverSocket = new ServerSocket(port);
            Platform.runLater(() -> ui.setLevelInfoLabel("Server started. Waiting for client..."));

            clientSocket = serverSocket.accept();
            Platform.runLater(() -> {
                ui.setLevelInfoLabel("Client connected: " + clientSocket.getInetAddress());
                ui.playGameAsServer(this); // ← این یکی مهمه
            });

            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);

            new Thread(() -> {
                String line;
                try {
                    while ((line = in.readLine()) != null) {
                        handleMessage(line);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();


        } catch (IOException e) {
            Platform.runLater(() -> ui.setLevelInfoLabel("Error: " + e.getMessage()));
        }
    }

    public void setChoseSeed(ChoseSeed seed) {
        this.choseSeedRef = seed;
    }

    public void setServerReady() {
        serverReady = true;
        System.out.println("Server ready");
        checkStartGame();
    }

    public void handleMessage(String msg) {
        if ("READY".equals(msg)) {
            clientReady = true;
            checkStartGame();
        }
    }

    private void checkStartGame() {
        System.out.println("serverReady=" + serverReady + ", clientReady=" + clientReady + ", choseSeedRef=" + (choseSeedRef!=null));
        if (serverReady && clientReady && choseSeedRef != null) {
            // سرور وارد بازی بشه
            Platform.runLater(() -> choseSeedRef.hereWeGo());
            // به کلاینت بگو بازی را شروع کنه
            sendMessage("START_GAME");
            System.out.println("Game started!");
        }
    }

    public void sendMessage(String msg) {
        if (out != null) out.println(msg);
    }

    public static void startSpawnZombie(GameScene gc) {
        new SpawnZombie(gc).setServer();
    }
    public void setGameScene(GameScene gc) {
        this.gc = gc;
        if(gc != null && gc.getRoot() != null) {
            System.out.println("Server successfully set GameScene with root");
            startSpawnZombie(this.gc);
        } else {
            System.err.println("Failed to set GameScene in Server");
        }
    }

    public static void getZombies(Zombies zm, int row) {
        if(out!=null) {
            out.println("@:" + zm.getClass().getSimpleName() + ":" + row);
            System.out.println("@:" + zm.getClass().getSimpleName() + ":" + row);
        }
    }
    public void initialServerInGameScene(GameScene gc) {

    }
    public void setLoser (){
        out.println("Im_Loser");
        System.out.println("Im_Loser and im server");
    }



    public void stopServer() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (clientSocket != null) clientSocket.close();
            if (serverSocket != null) serverSocket.close();
            System.out.println("Server stopped.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void listen() {
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                   if ("Im_Loser".equals(msg)) {
                        Platform.runLater(() -> {
                            try {
                                Stage currentStage = (Stage) gc.root.getScene().getWindow();
                                gc.showWinStage(currentStage);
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
