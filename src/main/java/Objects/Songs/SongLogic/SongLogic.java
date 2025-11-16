package Objects.Songs.SongLogic;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import CustomExceptions.SongIdNotFound;
import Folders.BaseFile;
import ErrorChecker.BackUp;
import Objects.Songs.SongLoader;
import Objects.Mods.Mods;
import Objects.PVDB.PvDbOtherTypes.SongInfo.SongInfo;
import Objects.PVDB.PvDbTypes.PvDb_2_Type;
import Objects.Songs.SongLogic.SongsInformation.DivaFind;
import Utility.Logs;
import Objects.PVScript.PVScriptDecriptor.PVScript;
import Objects.Songs.Songs;
import Utility.ReadersAndWriters.PvDbReader;
import Utility.ReadersAndWriters.TxtWriter;


import java.io.File;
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

    public Songs changeHide(boolean setHide) {
        if (!BackUp.backupPVDB(Collections.singleton(song.getMod()))) return null;
        try {
            PvDbReader reader = new PvDbReader(song.getPvDb().getPvDbFile());
            TxtWriter writer = new TxtWriter(song.getPvDb().getPvDbFile());
            ArrayList<String> output;
            if (reader.read() == null) return null;
            output = reader.read().stream()
                    .map(str -> {
                        if (str.startsWith("pv_" + song.getIdToString()) || str.startsWith("#hide#pv_" + song.getIdToString())) { // find our song
                            if (str.startsWith("#hide#")) str = str.substring(6); // if hided - delete
                            if (setHide) return "#hide#" + str; // Set hide if need
                            else return str; // no change hide
                        }
                        return str; // return any other song
                    }).collect(Collectors.toCollection(ArrayList::new));
            writer.writingToFile(output);
            SongLoader.reloadPvDb(song.getMod(), song);
        } catch (IncorrectFile e) {
            Logs.out(LogsTypes.CRITICAL, e.getMessage());
        }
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


    public void openComfy(PVScript script) {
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
            e.printStackTrace();
            Logs.out(LogsTypes.CRITICAL, "Can't open comfy " + e.getMessage());
        }
    }

}
