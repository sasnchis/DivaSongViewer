package Apps.WindowsChooser;


import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Folders.BaseFile;
import Apps.AppAAMain.Components;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import javafx.stage.FileChooser;

import java.io.File;

public class ChooserAlternate {
    private static final FileChooser chooser = new FileChooser();
    private static boolean opened = false;
    private static BaseFile chooserBase(String title, FileChooser.ExtensionFilter[] filters) throws IncorrectFile {
        if (opened) throw new IncorrectFile("Another dialog already opened.");
        opened = true;
        LogWorker.out(LogLevel.INFO, LogType.CHOOSER, ChooserAlternate.class, "Opening fileExplorer with title \"" + title + "\"");
        chooser.setTitle(title);
        chooser.getExtensionFilters().addAll(filters);
        File selected = chooser.showOpenDialog(Components.scene.getWindow());
        if (selected == null) {
            opened = false;
            throw new IncorrectFile("File not selected");
        }
        LogWorker.out(LogLevel.INFO, LogType.CHOOSER, ChooserAlternate.class, "File selected " + selected + " with title \"" + title + "\"");
        opened = false;
        return new BaseFile(selected.toString());
    }

    private static BaseFile chooserSaveBase(String title, FileChooser.ExtensionFilter[] filters) throws IncorrectFile {
        if (opened) throw new IncorrectFile("Another dialog already opened.");
        opened = true;
        chooser.setTitle(title);
        chooser.getExtensionFilters().addAll(filters);
        File selected = chooser.showSaveDialog(Components.scene.getWindow());
        if (selected == null) {
            opened = false;
            throw new IncorrectFile("File not selected");
        }
        opened = false;
        return new BaseFile(selected.toString());
    }

    public static BaseFile chooseDivaFile() {
        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter(".EXE files", "*.exe"),
                new FileChooser.ExtensionFilter("MM+", "DivaMegaMix.exe")};
        try {
            BaseFile file = chooserBase("Choose DIVA", filters);
            if (file.getFileName().equals("DivaMegaMix.exe")) return file;
            LogWorker.out(LogLevel.CRITICAL, LogType.CHOOSER, ChooserAlternate.class, "Incorrect file");
            return null;
        } catch (IncorrectFile e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.CHOOSER, ChooserAlternate.class, "Selected directory or somewhat else");
            return null;
        }
    }

    public static BaseFile chooseExe(String name) throws IncorrectFile {

        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter(".EXE files", "*.exe")};
        return chooserBase(name, filters);
    }

//    public static BaseFile AllChooser() throws IncorrectFile {
//        FileChooser.ExtensionFilter[] filters = {
//                new FileChooser.ExtensionFilter(".EXE files", "*.exe"),
//                new FileChooser.ExtensionFilter(".TXT files", "*.txt"),
//                new FileChooser.ExtensionFilter("All files", "*")};
//        BaseFile file = chooserBase("Choose DIVA", filters);
//        if (DivaMegaMixExe.isMegaMixFile(file.getFullPath()))
//            return new DivaMegaMixExe(file);
//
//        if (PvDbFile.isPvDb(file.getFullPath())) return new PvDbFile(file);
//        Logs.out(LogsTypes.CRITICAL, "Incorrect file");
//        return null;
//    }

    public static BaseFile chooseXLS() throws IncorrectFile {
        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter(".XLS files", "*.xls"),
//                new FileChooser.ExtensionFilter(".XLSX files", "*.xlsx"),
//                new FileChooser.ExtensionFilter("All files", "*")
        };
        return chooserBase("Choose Apps.AppExcel.Excel", filters);
    }

    public static BaseFile chooseSaveXLS() throws IncorrectFile {
        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter(".XLS files", "*.xls"),
//                new FileChooser.ExtensionFilter(".XLSX files", "*.xlsx"),
//                new FileChooser.ExtensionFilter("All files", "*")
        };
        return chooserSaveBase("Choose Apps.AppExcel.Excel", filters);
    }

    public static BaseFile chooseDSC() throws IncorrectFile {
        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter("PD FT Script file", "*.dsc")
        };
        return chooserBase("Project DIVA Future Tone PV Script", filters);
    }

    public static BaseFile chooseJson() throws IncorrectFile {
        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter("JSON files", "*.json"),
                new FileChooser.ExtensionFilter("All files", "*")
        };
        return chooserBase("Choose Json file", filters);
    }
}