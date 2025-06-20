package Graphics.Updater;

import CustomExceptions.LogsTypes;
import Utility.Logs;
import Resourses.App.Globals;
import Resourses.App.ProgramStatus;

import static Graphics.CustomUI.Base.ModsBase.modsTableView;
import static Graphics.CustomUI.Base.SongBase.songTableView;


public class Updater implements Runnable {
    @Override
    public void run() {
        try {
            while (!ProgramStatus.GRAPHICS_INIT.get()) {Thread.sleep(50);}
            do {
                modsTableView.load(Globals.MOD_LIST);
                songTableView.load(Globals.SONG_LIST);
                Thread.sleep(100);
            } while (!ProgramStatus.SONG_UPDATED.get());
        } catch (InterruptedException | IllegalStateException ignored) {
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "CRASHED UPDATER " + e.getMessage());
            throw new RuntimeException();
        }
    }
}
