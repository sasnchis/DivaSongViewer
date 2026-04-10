package LogicAndObjects.Folders;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class BaseFile {
    private final String fullPath;
    private final String fileName;
    private final String pathToFile;
    private final File file;

    public BaseFile(String fullPath) throws IncorrectFile {
        this.fullPath = fullPath;
        file = new File (fullPath);
        if (file.isDirectory()) throw new IncorrectFile(fullPath + " is directory");
        fileName = file.getName();
        pathToFile = file.getParent();
//        Logs.out(LogsTypes.INFO, "File + " + file.getAbsolutePath());
    }

    public BaseFile(File file) {
        this.file = file;
        fullPath = file.getPath();
        fileName = file.getName();
        pathToFile = file.getParent();
    }

    public String getFullPath() {
        return fullPath;
    }

    public String getFileName() {
        return fileName;
    }

    public String getPath() {
        return pathToFile;
    }

    public File getFile() {
        return file;
    }

    public void openFile() throws IncorrectFile {
        if (file != null && !file.exists()) throw new IncorrectFile(file + " not exists");
        Desktop desktop = Desktop.getDesktop();
        try {
            desktop.open(file);
        } catch (IllegalArgumentException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.FILE_IO, this.getClass(), "File not found.", e);
        } catch (IOException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.FILE_IO, this.getClass(), "Reading file error.", e);
        }
    }

    public boolean exists() {
        return file.exists();
    }

    public void exec(String... args) {
        try {
            Runtime rt = Runtime.getRuntime();
            ArrayList<String> commandArgs = new ArrayList<>();
            commandArgs.add(fullPath);
            commandArgs.addAll(Arrays.asList(args));
            args = new String[commandArgs.size()];
            for (int i = 0; i < args.length; i++) {
                args[i] = commandArgs.get(i);
            }
            rt.exec(args);
        } catch (IOException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.FILE_IO, this.getClass(), "Can't exec " + fullPath, e);
        }
    }

    public static boolean isExtension(String path, String extension) {
        return !path.equalsIgnoreCase(getExtension(path));
    }

    public static String getExtension(String path) {
        return path.substring(path.lastIndexOf("."));
    }

    @Override
    public String toString() {
        return "BaseFile{" +
                "fullPath='" + fullPath + '\'' +
                '}';
    }
}
