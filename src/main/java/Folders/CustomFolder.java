package Folders;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Utility.Logs;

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
        } catch (IllegalArgumentException iae) {
            Logs.out(LogsTypes.CRITICAL, "Directory Not Found");
            iae.printStackTrace();
        }
    }
}
