package Threads;

import Apps.AppAAMain.Components;
import Apps.AppSettings.ProgramStatus;
import GlobalResourses.App.CustomSongList;
import GlobalResourses.App.Globals;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVDB.ModPvDb;
import LogicAndObjects.Objects.Songs.SongLoader;

import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Collectors;


public class ThreadSongLoader implements Runnable {
    @Override
    public void run() {
        try {
            while (!ProgramStatus.MODS_UPDATED.get())
                Thread.sleep(10);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        long time = System.nanoTime();
        LogWorker.out(LogLevel.INFO, LogType.SONG, getClass(), "Running song loader...");
        Globals.SONG_LIST = SongLoader.loadAll(Globals.MOD_LIST);
        Globals.SONG_LIST = new CustomSongList(SongLoader.deleteFantomSongs(Globals.SONG_LIST));
        LogWorker.out(LogLevel.INFO, LogType.SONG, getClass(),
                String.format("Loading songs completed with %.3f ms.", (double) (System.nanoTime() - time)/1000000));
        ProgramStatus.SONG_UPDATED.set(true);
        tryUpdateTable();
    }

    public void tryUpdateTable() {
        try {
            Components.songBase.loadSongs();
        } catch (Exception e) {
            // No logging exception, because its normal
            e.printStackTrace();
        }
    }
}
