package Details;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

public class Sun {
    private final ImageView imageView;
    private Runnable onCollectedAction;

    public Sun(Runnable onCollectedAction) {
        this.onCollectedAction = onCollectedAction;


        // بارگذاری تصویر خورشید با مدیریت خطا
        Image sunImage = new Image(getClass().getResource("/gifs/Details/Sun.gif").toExternalForm());
        imageView = new ImageView(sunImage);
        imageView.setFitWidth(80);
        imageView.setFitHeight(80);
        imageView.setOnMouseClicked(this::handleClick);

    }
    public ImageView getImageView() {
        return imageView;
    }
    public void setPosition(double x, double y) {
        imageView.setLayoutX(x);
        imageView.setLayoutY(y);
        imageView.setVisible(true);
    }

    private void handleClick(MouseEvent event) {
        if (onCollectedAction != null) {
            onCollectedAction.run();
        }
        imageView.setVisible(false);
    }

}