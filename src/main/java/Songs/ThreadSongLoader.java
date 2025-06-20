package Songs;

import Graphics.Updater.StarterUpdaters;
import CustomExceptions.LogsTypes;
import Songs.SongLoader;
import Mods.Mods;
import Songs.Songs;
import Utility.Logs;
import Resourses.App.Globals;
import Main.Starter;
import Resourses.App.ProgramStatus;

import static Resourses.App.Globals.MOD_LIST;


public class ThreadSongLoader implements Runnable {
    @Override
    public void run() {
        Logs log = new Logs(LogsTypes.SONG_LOADER);
        log.out("Starting song loader");
        try {
            Starter.modsListThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        try {
            long time = System.currentTimeMillis();
            Globals.SONG_LIST = SongLoader.loadAll(Globals.MOD_LIST);
            log.out("Sort songs after " + (System.currentTimeMillis() - time) + " ms");
            Globals.SONG_LIST.parallelStream()
                    .forEach(Songs::setName);
            log.out("Song loading complete, time - " + (System.currentTimeMillis() - time) + " ms");
            MOD_LIST.parallelStream().forEach(Mods::setTypes);
            ProgramStatus.SONG_UPDATED.set(true);
            Globals.selection = true;
            StarterUpdaters.updater.run();

//            Checker.start();
        } catch (Exception e) {
            Logs.out(LogsTypes.CRASH, "Error to load songs, error: " + e);
            e.printStackTrace();
            throw new RuntimeException("[CRASH] Error to load songs");
        }
    }
}
