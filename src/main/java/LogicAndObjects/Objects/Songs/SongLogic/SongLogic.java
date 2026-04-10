package LogicAndObjects.Objects.Songs.SongLogic;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.CustomExceptions.SongIdNotFound;
import LogicAndObjects.Folders.BaseFile;
import LogicAndObjects.ConflictsAndErrorsCheckers.BackUp;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Songs.SongLoader;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.SongInfo.SongInfo;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import LogicAndObjects.Objects.Songs.SongLogic.SongsInformation.DivaFind;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVScript;
import LogicAndObjects.Objects.Songs.Songs;
import LogicAndObjects.Objects.PVDB.PvDbFile;
import Utility.ReadersAndWriters.TxtWriter;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SongLogic {
    private final Songs song;

    public SongLogic(Songs song) {
        this.song = song;
    }

    public static Collection<? extends Songs> findSongs(ArrayList<Songs> songs,ArrayList<Mods> outMods) {
        return songs.parallelStream().filter(song -> outMods.contains(song.getMod())).collect(Collectors.toCollection(ArrayList::new));
    }

    // TODO
    public Songs changeHide(boolean setHide) {
        if (!BackUp.backupPVDB(Collections.singleton(song.getMod()))) return null;
//        try {
//            PvDbFile reader = new PvDbFile(song.getPvDb().getPvDbFile());
//            TxtWriter writer = new TxtWriter(song.getPvDb().getPvDbFile());
//            ArrayList<String> output;
//            if (reader.read() == null) return null;
//            output = reader.read().stream()
//                    .map(str -> {
//                        if (str.startsWith("pv_" + song.getIdToString()) || str.startsWith("#hide#pv_" + song.getIdToString())) { // find our song
//                            if (str.startsWith("#hide#")) str = str.substring(6); // if hided - delete
//                            if (setHide) return "#hide#" + str; // Set hide if need
//                            else return str; // no change hide
//                        }
//                        return str; // return any other song
//                    }).collect(Collectors.toCollection(ArrayList::new));
//            writer.writingToFile(output);
//            SongLoader.reloadPvDb(song.getMod(), song);
//        } catch (IncorrectFile e) {
//            LogWorker.out(LogLevel.CRITICAL, LogType.SONG, getClass(), "Something happening when reading PvDb file.", e);
//        } catch (IOException e) {
//            LogWorker.out(LogLevel.CRITICAL, LogType.SONG, getClass(), "Something happening when writing to PvDb file.", e);
//        }
        return song;
    }


    public static Collection<Songs> findSongs(Collection<Songs> listToFind, DivaFind info, String s) throws SongIdNotFound {
        if (listToFind.isEmpty()) return null;
        if (s.length() < 1) return listToFind;
        if (info == null) return listToFind;
        if (info == DivaFind.MODS)
            return listToFind.stream().filter(song -> song.getMod().toString().toLowerCase().contains(s.toLowerCase())).collect(Collectors.toList());
        return listToFind.parallelStream()
                .filter(song -> {
                    if (info.get() == PvDb_2_Type.songinfo)
                        if (SongInfo.getSongInfo(song.getPvDb()) != null) {
                            return SongInfo.getSongInfo(song.getPvDb()).stream().filter(unit -> unit != null && unit.getText() != null).anyMatch(unit -> unit.getText().toLowerCase().contains(s.toLowerCase()));
                        } else return false;
                    else if (info.get() == PvDb_2_Type.song_name) {
                        return song.getPvDb().getNames().stream().filter(unit -> unit != null && unit.getText() != null).anyMatch(unit -> unit.getText().toLowerCase().contains(s.toLowerCase()));
                    }
                    return false;
                }).collect(Collectors.toList());
    }

    public static Stream<Songs> findSongs(Collection<Songs> listToFind, Mods mod) {
        return listToFind.stream()
                .parallel()
                .filter(song -> song.getMod().equals(mod));
    }


    public void openComfy(PVScript script) { // TODO testing
        try {
//            if (Globals.COMFY_PATH != null) {
                TxtWriter writer = new TxtWriter("TEMP", script.getFile().getName());
                writer.tempFile();
                writer.writingToFile(script.toString());
                writer.getFile().renameTo(new File(writer.getFile().getPath().replace(".txt", ".csfm")));

                BaseFile toOpen = new BaseFile(new File(writer.getFile().getPath().replace(".txt", ".csfm")));
                toOpen.getFile().deleteOnExit();
//                toOpen.openFile();


//                Globals.COMFY_PATH.exec(toOpen.getAbsolutePath());
//            }
        } catch (Exception e) {

        }
    }

}
