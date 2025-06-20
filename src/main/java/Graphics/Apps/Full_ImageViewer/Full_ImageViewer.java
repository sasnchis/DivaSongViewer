package Graphics.Apps.Full_ImageViewer;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import static Graphics.Apps.Main.UI_Base.SCREEN_BOUNDS;

public class Full_ImageViewer {
    private ImageView imageView;
    private static Stage stage;
    public void start(Stage stage, Image image) throws Exception {
        try {
            Full_ImageViewer.stage.close();
        } catch (Exception ignored) {}
        Full_ImageViewer.stage = stage;
        imageView = new ImageView(image);
        AnchorPane root = new AnchorPane(imageView);
        Scene scene = new Scene(root);


        stage.setTitle("");
        stage.initStyle(StageStyle.DECORATED);
        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);
        imageView.setPreserveRatio(true);

        double width = Math.min(image.getWidth(), SCREEN_BOUNDS.getWidth());
        double height = Math.min(image.getHeight(), SCREEN_BOUNDS.getHeight());
        setSize(width, height);
        scene.getWindow().setX(0);
        scene.getWindow().setY(0);
    }

    public void setSize(double width, double height) {
        imageView.setFitHeight(height);
    }
}
