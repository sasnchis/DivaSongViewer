package Apps.CustomUINodes.CustomUI.Design;

import Apps.AppFull_Image_Viewer.Full_ImageViewer;
import LogicAndObjects.Interfaces.Resizeable;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class CustomImageViewer extends ImageView implements Resizeable {
    private static long lastClick = -1;
    Thread mouseChecker;

    public CustomImageViewer() {
        eventOpenFullSize();
    }

    public CustomImageViewer(String url) {
        super(url);
        eventOpenFullSize();
    }

    public CustomImageViewer(Image image) {
        super(image);
        eventOpenFullSize();
    }

    private void eventOpenFullSize() {
        this.addEventHandler(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
            if (mouseEvent.isPrimaryButtonDown()) {
                if ((lastClick > 0) && (System.currentTimeMillis() - lastClick < 200)) {
                    try {
                        (new Full_ImageViewer()).start(new Stage(), getImage());
                    } catch (Exception e) {
                        LogWorker.out(LogLevel.CRITICAL, LogType.GENERAL, getClass(), "Can't open image.", e);
                    }
                } else {
                    lastClick = System.currentTimeMillis();
                }
            }
        });
    }

    @Override
    public void setSize(double width, double height) {
        super.setFitHeight(height / 2);
        super.setFitWidth(width / 3);
    }
}
