package Apps.AppSpriteDatabase.SpriteDatabaseLogic;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.CustomExceptions.NotLoaded;
import LogicAndObjects.Folders.BaseFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

import java.io.File;

import static Apps.AppSettings.ProgramSettings.DATABASE_CONVERTOR;
public class SprDbBinToXml {
    public static void DataBaseConvertor(String convertPath) {
        try {
            if (!DATABASE_CONVERTOR.exists()) throw new NotLoaded();
            LogWorker.out(LogLevel.INFO, LogType.DB_CONVERTOR, SprDbBinToXml.class,
                    "Use DataBaseConvertor, program path = " + DATABASE_CONVERTOR.get() + ", convert path = " + convertPath);
            parseDataBaseConvertor(convertPath);
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.DB_CONVERTOR, SprDbBinToXml.class, "DataBaseConvertor not loaded.", e);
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
