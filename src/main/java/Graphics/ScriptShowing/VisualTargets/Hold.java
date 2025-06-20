package Graphics.ScriptShowing.VisualTargets;

import CustomExceptions.LogsTypes;
import Utility.Logs;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class Hold {
    private ImageView image;
    private ImageView imageSync;
    public Hold() {
        setImages();
    }
    protected void setImages() {
        ClassLoader classLoader = getClass().getClassLoader();
        try {
            Image image_path = new Image(classLoader.getResource("assets/Icons/Notes/Hold.png").toExternalForm());
            Image image_sync_path = new Image(classLoader.getResource("assets/Icons/Notes/Hold_sync.png").toExternalForm());
            this.image = new ImageView(image_path);
            this.imageSync = new ImageView(image_sync_path);
        } catch (Exception e) {
            Logs.out(LogsTypes.CRASH, "Can't find image for " + getClass());
            throw new RuntimeException();
        }

    }

    public void setSize(double sizeX, double sineY) {
        image.setFitHeight(sineY);
        image.setFitWidth(sizeX);
        imageSync.setFitHeight(sineY);
        imageSync.setFitWidth(sizeX);
    }

    public ImageView getImage() {
        return image;
    }

    public ImageView getImageSync() {
        return imageSync;
    }

    public void setScale(double v) {
        image.setScaleX(v);
        image.setScaleY(v);
        imageSync.setScaleX(v);
        imageSync.setScaleY(v);
    }

    public void setPosition(double bottom, double left) {
        AnchorPane.setBottomAnchor(image, bottom);
        AnchorPane.setBottomAnchor(imageSync, bottom);
        AnchorPane.setLeftAnchor(image, left);
        AnchorPane.setLeftAnchor(imageSync, left);
    }
}
