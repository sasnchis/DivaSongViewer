package LogicAndObjects.Folders;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class CustomFolder {
    private final File file;

    public CustomFolder(String path) throws IncorrectFile {
        File file = new File(path);
        if (file.exists() && file.isDirectory())
            this.file = file;
        else throw new IncorrectFile(path + " isn't a directory");
    }

    public void open() throws IOException {
        Desktop desktop = Desktop.getDesktop();
        try {
            desktop.open(file);
        } catch (IllegalArgumentException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.FILE_IO, this.getClass(), "Directory not found. ", e);
        }
    }
}
