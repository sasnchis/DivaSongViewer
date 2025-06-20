package Folders;

import Graphics.Apps.SettingsApp.SettingsApp;
import Graphics.Apps.SettingsApp.SettingsMain;
import Resourses.App.Globals;

import java.io.File;

public class DivaFolder {
    private final File path;
    public DivaFolder() {
        path = new File(SettingsMain.DivaPath.get()).getParentFile();
    }

    public File getPath() {
        return path;
    }

    public String getPathString() {
        return path.getAbsolutePath();
    }
}
