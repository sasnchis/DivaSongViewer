package Graphics.Updater;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import DivaModManagerJSON.DMMJsonLoader;
import Graphics.Apps.Chooser.ChooserAlternate;
import Resourses.App.Globals;
import Utility.Logs;
import javafx.application.Platform;

import java.io.File;

public class DMMUpdater extends Thread {
    @Override
    public void run() {
        Platform.runLater(() -> {
            initDMM();
            initGlobal();
        });
    }

    public void initDMM() {
//        if (SettingsPaths.DivaModManager.exists()) return;
//        try {
//            File DMMJsonPath = ChooserAlternate.chooseExe("Choose DivaModManager").getFile();
//            if (SettingsPaths.DivaModManager.getChecker().check(DMMJsonPath.getAbsolutePath())) {
//                Settings.setSetting(SettingsPaths.DivaModManager, DMMJsonPath.getAbsolutePath());
//            } else throw new IncorrectFile("Not DMM");
//        } catch (IncorrectFile e) {
//            Logs.out(LogsTypes.WARNING, "Your choose not DivaModManagerJSON.exe");
//        }
    }

    public void initGlobal() {
//        Logs.out(LogsTypes.INFO, "Starting init Globals.DIVA_MOD_MANAGER");
//        if (SettingsPaths.DivaModManager.exists()) {
//            try {
//                String str = SettingsPaths.DivaModManager.get();
//                File json = toJson(str);
//                Globals.DIVA_MOD_MANAGER = new DMMJsonLoader(json);
//                Globals.DIVA_MOD_MANAGER.parse();
//            } catch (Exception e) {
//                Logs.out(LogsTypes.CRASH, "DMM Updater crash." + e.getMessage());
//                throw new RuntimeException(e);
//            }
//        }
//        Logs.out(LogsTypes.INFO, "Init Globals.DIVA_MOD_MANAGER complete");
    }
    private File toJson(String path) {
        return new File( new File(path).getParent() + "\\config.json");
    }

    public static boolean isDMM(String path) {
        try {
            return path.endsWith("DivaModManager.exe");
        } catch (Exception e) {
            return false;
        }
    }
}
