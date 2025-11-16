package Objects.Songs.SongLogic.SongsInformation;

import CustomExceptions.LogsTypes;
import Utility.Logs;
import javafx.scene.image.Image;

public enum SongStatus {
    ENABLED("E", "assets/Icons/SONG_ENABLED.png"),
    DISABLED("D", "assets/Icons/SONG_DISABLED.png"),
    HIDED("H", "assets/Icons/SONG_HIDED.png");

    private final String shortName;
    private Image image;

    SongStatus(String shortName, String pathToImage) {
        this.shortName = shortName;

        try {
            ClassLoader classLoader = getClass().getClassLoader();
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
