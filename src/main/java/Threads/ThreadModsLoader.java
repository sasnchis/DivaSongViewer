package Threads;

import LogicAndObjects.Objects.Mods.Exceptions.ModsNotFound;
import LogicAndObjects.JsonAndConfigs.DivaModLoaderConfig.DivaModLoaderConfig;
import LogicAndObjects.JsonAndConfigs.DivaModManagerJSON.DMMJsonLoader;
import LogicAndObjects.JsonAndConfigs.ModsJson.ModsJson;
import LogicAndObjects.JsonAndConfigs.ModsJson.ModsJsonFile;
import GlobalResourses.App.Globals;
import Apps.AppSettings.ProgramStatus;
import LogicAndObjects.JsonAndConfigs.Updaters.SVJsonUpdatePriority;
import LogicAndObjects.Objects.Mods.ModLoader;
import LogicAndObjects.Objects.Mods.Mods;

import java.util.ArrayList;

import static Apps.AppSettings.ProgramSettings.DIVA_PATH;
import static java.lang.Thread.sleep;

public class ThreadModsLoader implements Runnable {
    @Override
    public void run() {
        while (!DIVA_PATH.exists() || !ProgramStatus.GRAPHICS_INIT.get()) {
            try {
                sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
        Globals.DML_CONFIG = new DivaModLoaderConfig();
        loadMods();

        while (!ProgramStatus.SONG_UPDATED.get()) {
            try {
                sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }

        Globals.MOD_LIST.parallelStream().forEach(Mods::setTypes);
//        ArrayList<ModsJson> test = new ArrayList<>();
//        for (Mods mod : Globals.MOD_LIST) {
//            test.add(new ModsJson(mod));
//        }
//        ModsJsonFile file = new ModsJsonFile();
//        file.generateJson(test);
        try {
            SVJsonUpdatePriority.updateSVJsonWithDMM(new DMMJsonLoader().getParsed().getCurrentConfig().getCurrentLoadout().getMods());
        } catch (Exception e) { e.printStackTrace(); }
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
