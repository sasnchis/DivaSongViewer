package Apps.CustomUINodes.Updater;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import GlobalResourses.App.Globals;
import Apps.AppSettings.ProgramStatus;

import static Apps.AppAAMain.Base.ModsBase.modsTableView;
import static Apps.AppAAMain.Base.SongBase.songTableView;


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
            LogWorker.out(LogLevel.CRASH, LogType.GENERAL, getClass(), "Updater crashed." + e.getMessage());
            throw new RuntimeException();
        }
    }
}
