package ProgramStarter;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import Testers.ThreadCheckerCurrentPVID;
import Apps.AppAAMain.UI_Base;
import Threads.ThreadModsLoader;
import Threads.ThreadSongLoader;
import Apps.AppSettings.ProgramSettings;

public class Starter {
    public static Thread modsListThread = new Thread(new ThreadModsLoader());
    public static Thread songListThread = new Thread(new ThreadSongLoader());
    public static Thread checkerIDThread = new Thread(new ThreadCheckerCurrentPVID());

    public static void main(String[] args) {
        if (ProgramSettings.LOGS_FILE_OUTPUT.get() == null || !ProgramSettings.LOGS_FILE_OUTPUT.exists())
            ProgramSettings.LOGS_FILE_OUTPUT.create();
        LogWorker.out(LogLevel.INFO, LogType.GENERAL, Starter.class, "Starting program...");
//        Settings.init();
        modsListThread.setName("ModsThread");
        songListThread.setName("SongThread");
        modsListThread.start();
        songListThread.start();
//        checkerIDThread.start();
        UI_Base.StartFX();
    }


}
