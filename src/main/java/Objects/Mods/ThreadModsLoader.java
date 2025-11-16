package Objects.Mods;

import CustomExceptions.ModsNotFound;
import Resourses.App.Globals;
import Settings.ProgramStatus;

import static Settings.ProgramSettings.DIVA_PATH;
import static java.lang.Thread.sleep;

public class ThreadModsLoader implements Runnable {
    @Override
    public void run() {
        while (!DIVA_PATH.exists()) {
            try {
                sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
        loadMods();

        Globals.MOD_LIST.get(0).getUpdateStatus();

    }

    private static void loadMods() {
        try {
            ModLoader.loader(DIVA_PATH.get());
            ProgramStatus.MODS_UPDATED.set(true);
        } catch (ModsNotFound e) {
            e.printStackTrace();
            throw new RuntimeException();
        }
    }
}
