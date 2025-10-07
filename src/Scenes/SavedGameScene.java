package Scenes;

import Details.TombStone;
import Plants.*;
import Zombies.*;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import static javafx.scene.paint.Color.TRANSPARENT;

public class SavedGameScene extends GameScene {

    public List<String>savedSeeds ;

        public SavedGameScene (boolean hasNight){

                    super(hasNight); // ساخت صحنه
            this.savedSeeds = new ArrayList<>();
            this.fromSave = true;
            this.tmArray.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader("savegame.txt"))) {
            String line;
            boolean readPlants = false;
            boolean readZombies = false;
            boolean readSelectedPlants = false;
            boolean readTombStone = false;
            boolean readCraters = false;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("GameTime=")) {
                    double time = Double.parseDouble(line.split("=")[1]);
                    this.setGameTime(time);
                    SpawnZombie sp = new SpawnZombie(this);
                    sp.setTimer(time);


                } else if (line.startsWith("Money=")) {
                   money = Integer.parseInt(line.split("=")[1]);
                    moneyLabel.setText("☀ " + money);
                } else if (line.startsWith("Night=")) {
                    String pos = line.split("=")[1];
                    if(pos.equals("true")) {
                        hasNight = true;
                    }

                } else if (line.equals("Plants:")) {
                    readPlants = true;
                    readZombies = false;
                    readSelectedPlants = false;
                } else if (line.equals("Zombies:")) {
                    readPlants = false;
                    readZombies = true;
                    readSelectedPlants = false;
                } else if (line.equals("SelectedPlants:")) {
                    readPlants = false;
                    readZombies = false;
                    readSelectedPlants = true;
                }else if (line.startsWith("TombStone:")) {
                    readPlants = false;
                    readZombies = false;
                    readSelectedPlants = false;
                    readTombStone = true;

                } else if (line.startsWith("Crater:")) {
                    readPlants = false;
                    readZombies = false;
                    readSelectedPlants = false;
                    readTombStone = false;
                    readCraters = true;

                }


                else if (readPlants) {
                    String[] parts = line.split(",");
                    int row = Integer.parseInt(parts[0]);
                    int col = Integer.parseInt(parts[1]);
                    int health = Integer.parseInt(parts[2]);
                    String plantType = parts[3];

                    boolean isSleeping = parts[4].equals("true");
                    Plants plant = createPlantFromType(plantType, row, col, health);
                    if (plant != null) {
                        if(!isSleeping) {plant.wakeUp();}
                        StackPane tile = (StackPane) this.getGrid().getChildren().get(row * 11 + col); // توجه: 11 ستون در گرید
                        tile.getChildren().clear();

                        // اضافه کردن Rectangle شفاف برای تعامل
                        Rectangle rect = new Rectangle(tileWidth, tileHeight);
                        rect.setFill(TRANSPARENT);
                        rect.setStroke(TRANSPARENT);
                        tile.getChildren().add(rect);

                        // تنظیم مختصات گیاه مطابق کلاس Plants
                        plant.getImageView().setLayoutX(420 + col * 116 + (116 - plant.getImageView().getFitWidth()) / 2);
                        plant.getImageView().setLayoutY(90 + row * 135 + (135 - plant.getImageView().getFitHeight()) / 2);

                        tile.getChildren().add(plant.getImageView());
                        plantsGrid.addPlant(plant, row, col);
                    }
                } else if (readZombies) {
                    String[] parts = line.split(",");
                    int row = Integer.parseInt(parts[0]);
                    double x = Double.parseDouble(parts[1]);
                    int health = Integer.parseInt(parts[2]);
                    String zombieType = parts[3];

                    Zombies zombie = createZombieFromType(zombieType, row);
                    if (zombie != null) {
                        zombie.setColumn(x);
                        zombie.getImageView().setLayoutX(x);// دقیقا کجاست
                        zombie.setHealth(health);

                        double height = zombie.getImageView().getFitHeight();
                        double startY = 25 + row * 135 + (135 - height) / 2;
                        zombie.getImageView().setLayoutY(startY);
                        root.getChildren().add(zombie.getImageView());
                        zombie.zombiegamesence(gameScene);
                        zombie.startMoving(root);
                        zombies.add(zombie);
                       zombiesGrid.addZombie(zombie, row);



                    }

                } else if (readSelectedPlants) {
                    savedSeeds.add(line.trim());
                    ChoseSeed.selectedPlants.add(line.trim());
                }else if (readTombStone) {
                    String[] parts = line.split(",");
                    int row = Integer.parseInt(parts[0]);
                    int col = Integer.parseInt(parts[1]);
                    TombStone tombStone = new TombStone(row , col , this);
                    tmArray.add(tombStone);
                }else if (readCraters) {
                    String[] parts = line.split(",");
                    int row = Integer.parseInt(parts[0]);
                    int col = Integer.parseInt(parts[1]);
                    double tileX = 420 + col * 116;
                    double tileY = 90 + row * 135;
                    double offsetX = (116 - 100) / 2;
                    double offsetY = (135 - 120) / 2;

                    ImageView crater = new ImageView(new Image(getClass().getResource("/Images/Details/crater10.png").toExternalForm()));
                    crater.setFitWidth(100);
                    crater.setFitHeight(120);
                    crater.setLayoutX(tileX + offsetX);
                    crater.setLayoutY(tileY + offsetY);
                    root.getChildren().add(crater);
                    plantsGrid.burnCell(row, col);

                }

            }
            if (hasNight) {ChoseSeed.hatNicht=true;}
            savedSeeds.addAll(ChoseSeed.selectedPlants);
            seedBank = new SeedBank(this , true);
            VBox sideBar = new VBox(20);
            sideBar.setLayoutX(10);
            sideBar.setLayoutY(6);
            sideBar.getChildren().addAll(moneyLabel, seedBank.getCardContainer());
            root.getChildren().add(sideBar);
        } catch (Exception e) {
            System.out.println("Error reading file");
            e.printStackTrace();
        }
    }
    private Plants createPlantFromType(String type, int row, int col, int health) {
        switch (type) {
            case "Sunflower": return new Sunflower(row, col, this);
            case "NormalPeashooter": return new NormalPeashooter(row, col,this);
            case "Repeater": return new Repeater(row, col , this);
            case "HypnoShroom": return new HypnoShroom(row, col, this);
            case "Peasnow": return new Peasnow(row, col ,this);
            case "WallNut":
            case "wallnutCard": return new WallNut(row, col, this);
            case "TallNut":
            case "tallNutCard": return new TallNut(row, col , this);
            case "Puffshroom": return new Puffshroom(row, col, this);
            case "jalapenoCard": return new Jalapeno(row, col , this);
            case "Blover": return new Blover(row, col, this);
            case "cherrybombCard": return new Cherrybomb(row, col , this);
            case "Scaredyshroom":return new Scaredyshroom(row , col , this) ;
            case "Plantern": return new Plantern(row, col, this);
            case "Iceshroom": return new Iceshroom(row, col, this);
            case "Gravebuster": return new Gravebuster(row, col, this);
            case "Doomshroom" : return new Doomshroom(row, col, this);
            default: return null;
        }
    }
    private Zombies createZombieFromType(String type, int row) {
        switch (type) {
            case "Normalzombie": return new Normalzombie(row);
            case "Coneheadzombie": return new Coneheadzombie(row);
            case "Shieldzombie": return new Shieldzombie(row);
            case "Impzombie": return new Impzombie(row);
            default: return null;
        }
    }

    public Scene getScene() {
        return super.getScene();
    }

    public void setGameTime(double t) {
        try {
            java.lang.reflect.Field field = GameScene.class.getDeclaredField("gameTime");
            field.setAccessible(true);
            field.set(this, t);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
