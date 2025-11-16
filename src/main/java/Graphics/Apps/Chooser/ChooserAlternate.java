package Graphics.Apps.Chooser;


import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Folders.BaseFile;
import Folders.PvDbFile;
import Utility.Logs;
import javafx.stage.FileChooser;

import java.io.File;

public class ChooserAlternate {

    private static BaseFile chooserBase(String title, FileChooser.ExtensionFilter[] filters) throws IncorrectFile {
        Logs.out(LogsTypes.INFO, "Opening fileExplorer with title \"" + title + "\"");
        FileChooser chooser = new FileChooser();
        chooser.setTitle(title);
        chooser.getExtensionFilters().addAll(filters);
        File selected = chooser.showOpenDialog(null);
        if (selected == null) throw new IncorrectFile("File not selected");
        Logs.out(LogsTypes.INFO, "File selected " + selected + " with title \"" + title + "\"");
        return new BaseFile(selected.toString());
    }

    private static BaseFile chooserSaveBase(String title, FileChooser.ExtensionFilter[] filters) throws IncorrectFile {
        FileChooser chooser = new FileChooser();
        chooser.setTitle(title);
        chooser.getExtensionFilters().addAll(filters);
        File selected = chooser.showSaveDialog(null);
        if (selected == null) throw new IncorrectFile("File not selected");
        return new BaseFile(selected.toString());
    }

    public static BaseFile chooseDivaFile() {
        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter(".EXE files", "*.exe"),
                new FileChooser.ExtensionFilter("MM+", "DivaMegaMix.exe")};
        try {
            BaseFile file = chooserBase("Choose DIVA", filters);
            if (file.getFileName().equals("DivaMegaMix.exe")) return file;
            Logs.out(LogsTypes.CRITICAL, "Incorrect file");
            return null;
        } catch (IncorrectFile e) {
            Logs.out(LogsTypes.CRITICAL, "Selected directory or somewhat else");
            return null;
        }
    }


    public static PvDbFile choosePvDbFile() {
        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter("PvDbTypes files", "*pv_db.txt"),
                new FileChooser.ExtensionFilter(".TXT files", "*.txt")};
        try {
            BaseFile file = chooserBase("Choose PvDbTypes", filters);
            return new PvDbFile(file);
        } catch (IncorrectFile e) {
            Logs.out(LogsTypes.CRITICAL, "Selected directory or somewhat else");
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
        return chooserBase("Choose Excel", filters);
    }

    public static BaseFile chooseSaveXLS() throws IncorrectFile {
        FileChooser.ExtensionFilter[] filters = {
//                new FileChooser.ExtensionFilter(".XLS files", "*.xls"),
                new FileChooser.ExtensionFilter(".XLSX files", "*.xlsx"),
//                new FileChooser.ExtensionFilter("All files", "*")
        };
        return chooserSaveBase("Choose Excel", filters);
    }

    public static BaseFile chooseDSC() throws IncorrectFile {
        FileChooser.ExtensionFilter[] filters = {
                new FileChooser.ExtensionFilter("PD FT Script file", "*.dsc")
        };
        return chooserBase("Project DIVA Future Tone PV Script", filters);
    }
}