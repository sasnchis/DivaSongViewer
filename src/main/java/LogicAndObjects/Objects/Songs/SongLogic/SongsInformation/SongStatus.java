package LogicAndObjects.Objects.Songs.SongLogic.SongsInformation;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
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
            LogWorker.out(LogLevel.CRITICAL, LogType.GENERAL, getClass(), "Can't load image (" +pathToImage+")", e);
        }
    }

    public String getShortName() {
        return shortName;
    }

    public Image getImage() {
        return image;
    }
}
