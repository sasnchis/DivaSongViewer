package SPRDB;

import Graphics.Apps.Chooser.ChooserAlternate;
import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import CustomExceptions.NotLoaded;
import Folders.BaseFile;
import Graphics.Apps.SettingsApp.SettingsMain;
import Utility.Logs;

import java.io.File;

public class SprDbBinToXml {
    private static BaseFile DBConvertor;

    public static void DataBaseConvertor(String convertPath) {
        try {
            if (DBConvertor == null) throw new NotLoaded();
            Logs.out(LogsTypes.CONVERTOR, "Use DataBaseConvertor, program path = " + SettingsMain.DBConvertor + ", convert path = " + convertPath);
            parseDataBaseConvertor(convertPath);
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "DataBaseConvertor not loaded.");
            e.printStackTrace();
        }
    }

    public static void setDBConvertor() throws IncorrectFile {
        if (!SettingsMain.DBConvertor.exists()) {
            BaseFile file = ChooserAlternate.chooseExe("Choose DataBaseConvertor");
            if (!isDBConvertor(file.getFile()))
                throw new IncorrectFile("Not a DatabaseConvertor (name not equals DatabaseConverter.exe)");
            DBConvertor = file;
            SettingsMain.DBConvertor.write(file.getFullPath());
        }
        if (DBConvertor == null) DBConvertor = new BaseFile(SettingsMain.DBConvertor.get());
        if (!DBConvertor.getFile().exists()) throw new IncorrectFile("Can't find DatabaseConvertor");
    }

    private static void parseDataBaseConvertor(String convertPath) {
        DBConvertor.exec(convertPath);
        File checkedFile = new File(convertPath.replace(".bin", ".xml"));
        while (!checkedFile.exists()) {
            try {
                Thread.sleep(10);
            } catch (Exception ignored) {
            }
        }
    }

    public static void parse() { // TODO

    }

    private static boolean isDBConvertor(File file) {
        return file.exists() && file.getName().equalsIgnoreCase("DatabaseConverter.exe");
    }
}
