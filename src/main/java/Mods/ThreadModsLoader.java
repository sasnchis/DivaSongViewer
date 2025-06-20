package Mods;

import CustomExceptions.IncorrectFile;
import CustomExceptions.ModsNotFound;
import Folders.DivaMegaMixExe;
import Graphics.Apps.SettingsApp.SettingsMain;
import Mods.ModsLogic.ModStatusJsonWriter;
import Resourses.App.Globals;
import Resourses.App.ProgramStatus;

import static java.lang.Thread.sleep;

public class ThreadModsLoader implements Runnable {
    @Override
    public void run() {
        while (!SettingsMain.DivaPath.exists()) {
            try {
                sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
        loadMods();


        ModStatusJsonWriter out = new ModStatusJsonWriter();
        Globals.MOD_LIST_FROM_JSON = out.getFromJson();
        out.writeJsonFile(Globals.MOD_LIST);
        Globals.MOD_LIST.get(0).getUpdateStatus();

    }

    private static void loadMods() {
        try {
            DivaMegaMixExe megamix = new DivaMegaMixExe(SettingsMain.DivaPath.get());
            ModLoader.loader(megamix);
            ProgramStatus.MODS_UPDATED.set(true);
        } catch (ModsNotFound e) {
            e.printStackTrace();
            throw new RuntimeException();
        } catch (IncorrectFile e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
