package Scenes;

import Plants.*;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;


import java.util.ArrayList;
import java.util.List;

public class SeedBank {
    private  final List<Button> plantButtons = new ArrayList<>();
    private  final java.util.Map<String, Integer> plantCosts = new java.util.HashMap<>();
    private  final java.util.Map<String, Long> plantLastUsed = new java.util.HashMap<>();
    private  String selectedPlant = null;
    private  Button currentButton = null;
    private  boolean selectedShovel = false;
    private  final Button shovelBtn = new Button();
    private final VBox column1 = new VBox(10);
    private final VBox column2 = new VBox(10);
    private final HBox cardContainer = new HBox(10);
    public GameScene gameScene;


    public SeedBank(GameScene gameScene , boolean isLoadedGame) {
        this.gameScene = gameScene;
        cardContainer.getChildren().clear();
        plantButtons.clear();
        column1.getChildren().clear();
        column2.getChildren().clear();
        for (String plant : ChoseSeed.selectedPlants) {
            switch (plant) {
                case "Gravebuster":
                    addPlantTo(column1,"Gravebuster","/Images/Cards/GraveBuster.png");
                    break;
                case "CoffeeBean":
                    addPlantTo(column2,"CoffeeBean","/Images/Cards/CoffeeBean.png");
                    break;
                case "Hypnoshroom":
                    addPlantTo(column1,"Hypnoshroom","/Images/Cards/HypnoShroom.png");
                    break;
                case "Puffshroom":
                    addPlantTo(column2,"Puffshroom","/Images/Cards/PuffShroom.png");
                    break;
                case "Scaredyshroom":
                    addPlantTo(column1, "Scaredyshroom","/Images/Cards/ScaredyShroom.png");
                    break;
                case "Doomshroom":
                    addPlantTo(column2,"Doomshroom","/Images/Cards/DoomShroom.png");
                    break;
                case "Iceshroom":
                    addPlantTo(column1,"Iceshroom","/Images/Cards/IceShroom.png");
                    break;
                case "Blover":
                    addPlantTo(column2,"Blover","/Images/Cards/Blover.png");
                    break;
                case "Plantern":
                    addPlantTo(column1,"Plantern","/Images/Cards/Plantern.png");
                    break;
                case "NormalPeashooter":
                    addPlantTo(column2, "NormalPeashooter", "/Images/Cards/PeashoterCard.png");
                    break;
                case "SunFlower":
                    addPlantTo(column1, "SunFlower", "/Images/Cards/FlowerCard.png");
                    break;
                case "Repeater":
                    addPlantTo(column2, "Repeater", "/Images/Cards/RepeaterCard.png");
                    break;
                case "SnowPea":
                    addPlantTo(column1, "SnowPea", "/Images/Cards/SnowshoterCard.png");
                    break;
                case "cherrybombCard":
                    addPlantTo(column2, "cherrybombCard", "/Images/Cards/cherrybombCard.png");
                    break;
                case "jalapenoCard":
                    addPlantTo(column1, "jalapenoCard", "/Images/Cards/jalapenoCard.png");
                    break;
                case "tallNutCard":
                    addPlantTo(column2, "tallNutCard", "/Images/Cards/tallNutCard.png");
                    break;
                case "wallnutCard":
                    addPlantTo(column1, "wallnutCard", "/Images/Cards/wallnutCard.png");
                    break;
            }
        }
        if(!isLoadedGame){ addShovelTo(column1);}

        cardContainer.getChildren().addAll(column2, column1);

        plantCosts.put("SunFlower", 50);
        plantCosts.put("NormalPeashooter", 100);
        plantCosts.put("Repeater", 200);
        plantCosts.put("SnowPea", 175);
        plantCosts.put("wallnutCard", 50);
        plantCosts.put("tallNutCard", 125);
        plantCosts.put("jalapenoCard", 125);
        plantCosts.put("cherrybombCard", 150);
        plantCosts.put("Gravebuster",75);
        plantCosts.put("CoffeeBean", 75);
        plantCosts.put("Hypnoshroom", 125);
        plantCosts.put("Puffshroom", 0);
        plantCosts.put("Scaredyshroom", 25);
        plantCosts.put("Doomshroom", 125);
        plantCosts.put("Iceshroom", 75);
        plantCosts.put("Blover", 50);
        plantCosts.put("Plantern", 25);
    }


    public HBox getCardContainer() {
        return cardContainer;
    }

    private void addPlantTo(VBox targetBox, String name, String imagePath) {
        ImageView imageView = new ImageView(new Image(getClass().getResource(imagePath).toExternalForm()));
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);

        Button btn = new Button();
        btn.setGraphic(imageView);
        btn.setStyle("-fx-background-color: transparent;");

        // مستطیل برای افکت تیره‌شدن کارت در حالت cooldown
        Rectangle overlay = new Rectangle(120, 120);
        overlay.setFill(javafx.scene.paint.Color.color(0, 0, 0, 0.5)); // رنگ خاکستری نیمه شفاف
        overlay.setVisible(false); // اولش مخفیه

        StackPane cardStack = new StackPane();
        cardStack.getChildren().addAll(btn, overlay); // دکمه و پوشش روی هم
        targetBox.getChildren().add(cardStack); // بجای اضافه کردن فقط دکمه

        btn.setOnAction(e -> {
            // اگر هنوز در حالت cooldown باشه، از انیمیشن استفاده کن
            if (overlay.isVisible()) return; // کلیک بی‌اثر اگر در حالت cooldown

            if (currentButton == btn) {
                resetButton(btn, 120);
                currentButton = null;
                selectedPlant = null;
                return;
            }

            selectedPlant = name;
            currentButton = btn;

            for (Button b : plantButtons) {
                if (b != btn) {
                    resetButton(b, 120);
                }
            }

            imageView.setFitWidth(100);
            imageView.setFitHeight(100);

            if (selectedShovel) {
                selectedShovel = false;
                resetButton(shovelBtn, 100);
            }
            // بررسی پول کافی
            int cost = plantCosts.getOrDefault(name, Integer.MAX_VALUE);
            if (gameScene.money < cost) {
                System.out.println("Not enough sun to select " + name);
                return; // بدون cooldown و بدون انتخاب
            }


            // فعال‌سازی cooldown با انیمیشن تیره شدن
            overlay.setVisible(true);
            btn.setDisable(true); // غیرفعال کردن کلیک برای مدت cooldown

            Timeline fadeOut = new Timeline(
                    new KeyFrame(Duration.ZERO, ev -> overlay.setOpacity(0.5)),
                    new KeyFrame(Duration.seconds(10), ev -> overlay.setOpacity(0))
            );

            fadeOut.setOnFinished(ev -> {
                overlay.setVisible(false);
                btn.setDisable(false); // فعال‌سازی دوباره کلیک
            });

            fadeOut.play();
        });

        plantButtons.add(btn);
    }


    public void addShovelTo(VBox targetBox) {
        ImageView shovelImage = new ImageView(new Image(getClass().getResource("/Images/Details/Shovel.jpg").toExternalForm()));
        shovelImage.setFitWidth(120);
        shovelImage.setFitHeight(120);

        shovelBtn.setGraphic(shovelImage);
        shovelBtn.setStyle("-fx-background-color: transparent;");

        shovelBtn.setOnAction(e -> {
            selectedShovel = !selectedShovel;
            selectedPlant = null;

            if (selectedShovel) {
                shovelImage.setFitWidth(100);
                shovelImage.setFitHeight(100);
                resetCurrentPlantButtons();
                System.out.println("Shovel selected");
            } else {
                shovelImage.setFitWidth(120);
                shovelImage.setFitHeight(120);
                System.out.println("Shovel deselected");
            }

            currentButton = null;
        });

        targetBox.getChildren().add(shovelBtn);
        plantButtons.add(shovelBtn);
    }

    private void resetCurrentPlantButtons() {
        for (Button b : plantButtons) {
            if (b != shovelBtn) {
                resetButton(b, 120);
            }
        }
    }


    public  void plantOnTile(int row, int col, StackPane tile) {
        if (selectedPlant == null && !selectedShovel) {
            System.out.println("No plant or shovel selected");
            return;
        }


        if ("Gravebuster".equals(selectedPlant) && !gameScene.corrcetNums(row, col)) {
            return;
        }

        if (selectedPlant != null && !"Gravebuster".equals(selectedPlant) && gameScene.corrcetNums(row, col)) {
            return; // قبر → کاری نکن
        }
        if (selectedShovel) {
            if (gameScene.plantsGrid.isBurned(row, col)) {
                System.out.println("Burned tile - nothing to remove.");
                return;
            }

            // حذف بررسی selectedPlant.equals("CoffeeBean") که ممکن است null باشد
            if (gameScene.plantsGrid.HasPlant(row, col)) {
                Plants plantToRemove = gameScene.plantsGrid.getPlant(row, col);
                if (plantToRemove != null) {
                    plantToRemove.die();
                    gameScene.plantsGrid.removePlant(row, col);
                    tile.getChildren().remove(plantToRemove.getImageView());
                }
            }
            selectedShovel = false;
            return;
        }
        if (gameScene.plantsGrid.isBurned(row, col)) {
            System.out.println("This tile is burned and cannot be planted on.");
            return;
        }

        // اگر گیاه در خانه هست، فقط اجازه بده CoffeeBean کاشته بشه
        if (gameScene.plantsGrid.HasPlant(row, col) && !selectedPlant.equals("CoffeeBean")) {
                System.out.println("Can't plant here, already has a plant!");
                return;

        }
        if (col >= 9) {
            System.out.println("Invalid column");
            return;
        }


        if (!plantCosts.containsKey(selectedPlant)) {
            System.out.println("Plant not found in price list.");
            return;
        }

        int cost = plantCosts.get(selectedPlant);
        if (gameScene.money < cost) {
            System.out.println("Not enough sun! Need " + cost + ", you have " + gameScene.money);
            return;
        }


//        if (!selectedPlant.equals("CoffeeBean")) {
//            tile.getChildren().clear(); // فقط برای گیاهان عادی پاک کن
//        }

        Plants plant = null;
        switch (selectedPlant) {
            case "SunFlower":
                plant = new Sunflower(row, col , gameScene);
                break;
            case "NormalPeashooter":
                plant = new NormalPeashooter(row, col , gameScene);
                break;
            case "Repeater":
                plant = new Repeater(row, col , gameScene);
                break;
            case "SnowPea":
                plant = new Peasnow(row, col, gameScene);
                break;
            case "wallnutCard":
                plant = new WallNut(row, col , gameScene);
                break;
            case "tallNutCard":
                plant = new TallNut(row, col , gameScene);
                break;
            case "jalapenoCard":
                plant = new Jalapeno(row, col , gameScene);
                break;
            case "cherrybombCard":
                plant = new Cherrybomb(row, col , gameScene);
                break;
            case "CoffeeBean":
                plant = new CoffeeBean(row, col , gameScene);
                break;



            case "Gravebuster":
                if (gameScene.corrcetNums(row, col)) {
                    plant = new Gravebuster(row, col, gameScene);
                } else {
                    System.out.println("Gravebuster can only be planted on a tombstone!");
                    return; // از ادامه متد خارج شو چون نمی‌خواهیم هیچ‌کاری انجام شود
                }
                break;

            case "Hypnoshroom":
                plant = new HypnoShroom(row, col,gameScene);
                break;
            case "Puffshroom":
                plant = new Puffshroom(row, col,gameScene);
                break;
            case "Scaredyshroom":
                plant = new Scaredyshroom(row, col,gameScene);
                break;
            case "Doomshroom":
                plant = new Doomshroom(row, col,gameScene);
                break;
            case "Iceshroom":
                plant = new Iceshroom(row, col,gameScene);
                break;
            case "Blover":
                plant = new Blover(row, col,gameScene);
                break;
            case "Plantern":
                plant = new Plantern(row, col,gameScene);
                break;

        }

        if (plant != null) {
            tile.getChildren().add(plant.getImageView());
            gameScene.plantsGrid.addPlant(plant, row, col);
            gameScene.money -= cost;
            gameScene.moneyLabel.setText("☀️ " + gameScene.money);
            plantLastUsed.put(selectedPlant, System.currentTimeMillis());

            for (int i = 0; i < plantButtons.size(); i++) {
                Button b = plantButtons.get(i);
                if (b.getGraphic() instanceof ImageView && b == currentButton) {
                    StackPane parent = (StackPane) b.getParent();

                    for (javafx.scene.Node node : parent.getChildren()) {
                        if (node instanceof Rectangle overlay) {
                            overlay.setVisible(true);
                            b.setDisable(true);
                            int cooldownTime = switch (selectedPlant) {
                                case "SunFlower"       -> 9;
                                case "NormalPeashooter"-> 13;
                                case "Repeater"        -> 15;
                                case "SnowPea"         -> 14;
                                case "wallnutCard"         -> 9;
                                case "tallNutCard"         -> 12;
                                case "jalapenoCard"        -> 12;
                                case "cherrybombCard"      -> 13;
                                case "CoffeeBean"      -> 10;
                                case "Gravebuster"     -> 10;
                                case "Hypnoshroom"     -> 12;
                                case "Puffshroom"      -> 1;
                                case "Scaredyshroom"   -> 5;
                                case "Doomshroom"      -> 17;
                                case "Iceshroom"       -> 10;
                                case "Blover"          -> 6;
                                case "Plantern"        -> 10;
                                default -> 5;
                            };


                            Timeline cooldown = new Timeline(
                                    new KeyFrame(Duration.ZERO, e -> overlay.setOpacity(0.5)),
                                    new KeyFrame(Duration.seconds(cooldownTime), e -> overlay.setOpacity(0))
                            );

                            cooldown.setOnFinished(e -> {
                                overlay.setVisible(false);
                                b.setDisable(false);
                            });
                            cooldown.play();
                        }
                    }
                }
            }


            if (currentButton != null) resetButton(currentButton, 120);
        }

        selectedPlant = null;
        currentButton = null;
    }

    private  void resetButton(Button btn, int size) {
        ImageView iv = (ImageView) btn.getGraphic();
        iv.setFitWidth(size);
        iv.setFitHeight(size);
    }
}
