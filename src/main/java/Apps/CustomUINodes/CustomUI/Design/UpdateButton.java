package Apps.CustomUINodes.CustomUI.Design;

import Apps.AppLyric.GUI.LyricApp;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class UpdateButton extends Button {
    public UpdateButton(double sizeX, double sizeY) {
        ClassLoader classLoader = LyricApp.class.getClassLoader();
        String pathToImage = "assets/Icons/ProgramIcons/UpdateIcon.png";
        try {
            ImageView image = new ImageView();
            image.setImage(new Image(classLoader.getResource(pathToImage).toExternalForm()));
            image.setFitWidth(sizeX);
            image.setFitHeight(sizeY);
            this.setGraphic(image);
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRASH, LogType.GENERAL, getClass(), "Update Icon not loaded with asset: " + pathToImage, e);
        }
        setMinSize(sizeX, sizeY);
        setMaxSize(sizeX, sizeY);
        setId("UpdateIcon");
    }
}
