package Graphics.Updater;

import CustomExceptions.IncorrectFile;
import SPRDB.SprDbBinToXml;
import Resourses.App.ProgramStatus;
import javafx.application.Platform;

public class DatabaseConvertorPath extends Thread{

    @Override
    public void run() {
        try {
            while (!ProgramStatus.DIVA_PATH_COMPLETE.get()) {Thread.sleep(50);}
            initDatabaseConvertorPath();
        } catch (InterruptedException e) {
            start();
        }
    }

    public static void initDatabaseConvertorPath() {
        Platform.runLater( () -> {
            try {
                SprDbBinToXml.setDBConvertor();
            } catch (IncorrectFile e) {
                initDatabaseConvertorPath();
            }
        });

    }
}
