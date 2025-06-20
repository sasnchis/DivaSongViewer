package Graphics.Updater;

import Graphics.Apps.Chooser.ChooserAlternate;
import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Graphics.Apps.SettingsApp.SettingsMain;
import Utility.Logs;
import Utility.ReadersAndWriters.DivaModLoaderConfig;
import Resourses.App.Globals;
import Resourses.App.ProgramStatus;
import javafx.application.Platform;


public class DivaPathUpdater extends Thread {

    public void run() {
        try {
            while (!ProgramStatus.GRAPHICS_INIT.get()) {
                Logs.out(LogsTypes.INFO, "Wait for " + ProgramStatus.GRAPHICS_INIT + " in " + getClass());
                Thread.sleep(50);
            }
            initDivaPath();
        } catch (InterruptedException e) {
            run();
        }
    }

    public static void initDivaPath() {
        Platform.runLater(() -> {
            try {
                if (!SettingsMain.DivaPath.exists()) {
                    SettingsMain.DivaPath.write(ChooserAlternate.AllChooser().getFullPath());
                    if (!SettingsMain.DivaPath.exists()) throw new IncorrectFile("DivaPath not found");
                }
                Globals.DML_CONFIG = new DivaModLoaderConfig();
                ProgramStatus.DIVA_PATH_COMPLETE.set(true);
            } catch (IncorrectFile e) {
                initDivaPath();
            }
        });

    }

//    private static void updateConfig(ProgramConfig config) throws IOException {
//        if (config.exists()) config.createConfig();
//        config.writeDivaPath(DIVA_PATH.getFullPath());
//    }

}
