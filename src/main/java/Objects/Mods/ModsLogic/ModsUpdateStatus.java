package Objects.Mods.ModsLogic;

import CustomExceptions.LogsTypes;
import Utility.Logs;
import javafx.scene.image.Image;

public enum ModsUpdateStatus {
    OLD("", ""),
    NEW("NEW", "assets/Icons/NEW.png"),
    UPDATE("UPD", "assets/Icons/UPDATE.png");

    private final String shortName;
    private Image image;

    ModsUpdateStatus(String shortName, String pathToImage) {
        this.shortName = shortName;
        try {
            ClassLoader classLoader = getClass().getClassLoader();
            if (pathToImage.isEmpty()) return;
            this.image = new Image(classLoader.getResource(pathToImage).toExternalForm());
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "Can't load image (" +pathToImage+")");
        }
    }

    public String getShortName() {
        return shortName;
    }

    public Image getImage() {
        return image;
    }
}
