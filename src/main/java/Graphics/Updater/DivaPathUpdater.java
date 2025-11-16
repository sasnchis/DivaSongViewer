package Graphics.Updater;

import CustomExceptions.LogsTypes;
import Utility.Logs;
import Settings.ProgramStatus;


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
//        Platform.runLater(() -> {
//            try {
//                SettingsPaths divaSetting = SettingsPaths.DivaPath;
//                String path = Settings.getSetting(divaSetting);
//                if (!divaSetting.checker.check(path)) {
//                    Settings.setSetting(divaSetting, ChooserAlternate.AllChooser().getFullPath());
//                    if (!divaSetting.checker.check(path)) {
//                        throw new IncorrectFile("DivaPath not found");
//                    }
//                }
//
//                Globals.DML_CONFIG = new DivaModLoaderConfig();
//                ProgramStatus.DIVA_PATH_COMPLETE.set(true);
//            } catch (IncorrectFile | NullPointerException e) {
//                initDivaPath();
//            }
//        });
    }

}
