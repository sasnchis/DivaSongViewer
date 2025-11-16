package SPRDB;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import CustomExceptions.NotLoaded;
import Folders.BaseFile;
import Utility.Logs;

import java.io.File;

import static Settings.ProgramSettings.DATABASE_CONVERTOR;
public class SprDbBinToXml {
    public static void DataBaseConvertor(String convertPath) {
        try {
            if (!DATABASE_CONVERTOR.exists()) throw new NotLoaded();
            Logs.out(LogsTypes.CONVERTOR, "Use DataBaseConvertor, program path = " + DATABASE_CONVERTOR.get() + ", convert path = " + convertPath);
            parseDataBaseConvertor(convertPath);
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "DataBaseConvertor not loaded.");
            e.printStackTrace();
        }
    }



    private static void parseDataBaseConvertor(String convertPath) throws IncorrectFile {
        BaseFile dbconvFile = new BaseFile(DATABASE_CONVERTOR.get());
        dbconvFile.exec(convertPath);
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
}
