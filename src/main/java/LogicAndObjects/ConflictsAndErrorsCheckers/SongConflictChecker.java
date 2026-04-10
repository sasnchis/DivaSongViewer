package LogicAndObjects.ConflictsAndErrorsCheckers;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Songs.Songs;
import GlobalResourses.App.Globals;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SongConflictChecker extends Checker {
    @Override
    public ArrayList<String> check() {
        ArrayList<String> output = new ArrayList<>();
        LogWorker.out(LogLevel.INFO, LogType.CHECKER, getClass(), "Starting checking songs for conflicts.");
        HashSet<Integer> songIDs = new HashSet<>();
        for (Songs song : Globals.SONG_LIST) {
            songIDs.add(song.getId());
        }

        songIDs.forEach(songID -> {
            HashSet<Songs> songs = Globals.SONG_LIST.getByIdAll(songID)
                    .collect(Collectors.toCollection(HashSet::new));
            HashSet<String> names = new HashSet<>();
            if (songs.size() >= 2) {
                for (Songs song : songs) {
                    names.addAll(getNamesFromSong(song).collect(Collectors.toList()));
                }
                if (names.size() > 3) {
                    output.add("Conflicted song ID: " + songID + ", names = " + names);
                }
            }
        });

        return output;
    }
    private static Stream<String> getNamesFromSong(Songs song) {
        return song.getPvDb().getNames().
                stream().map(pvDbUnit -> pvDbUnit.toString().toLowerCase());
    }


}

// OLD
//        Logs.out(LogsTypes.INFO_CHECKER, "Start checker");
//        Globals.SONG_LIST.stream().forEach(song -> {
//            if (song.isConflicted()) {
//                HashSet<String> names = new HashSet<>();
//                for (LogicAndObjects.Objects.PVDB pvdb : song.getPvDbList()) {
//                    if (pvdb.getPvDb(DivaInfo.SONG_NAME_EN) != null)
//                        names.add(pvdb.getPvDb(DivaInfo.SONG_NAME_EN).getText());
//                    else
//                        names.add(pvdb.getPvDb(DivaInfo.SONG_NAME_READING).getText());
//                }
//                Logs.out(LogsTypes.SONG_CONFLICT, "LogicAndObjects.Objects.Mods " + song.getModsList() + " conflicts, at same ID different song names, " + names);
//            }
//        });
//        Logs.out(LogsTypes.INFO_CHECKER, "End checker");