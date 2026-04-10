package LogicAndObjects.Objects.PVDB;

import GlobalResourses.App.CustomSongList;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.CustomExceptions.PvDbLineNotFound;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Songs.Songs;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

public class ModPvDb extends MainPvDb {
    public ModPvDb(File targetFile) throws IncorrectFile {
        super(targetFile);
    }

    public ModPvDb(File targetFile, ArrayList<PvDbUnit> pvdb) throws IncorrectFile {
        super(targetFile, pvdb);
    }

    public ModPvDb(Mods mod) throws IncorrectFile {
        super(mod);
    }

    public void init() {
        ArrayList<String> read = getPvDbFile().read();
        if (read != null)
            pvdb = read.stream()
                    .map(ModPvDb::get)
                    .collect(Collectors.toCollection(ArrayList::new));
    }

    public CustomSongList loadSongs() {
        long currentTime = System.nanoTime();
        CustomSongList songList = new CustomSongList();
        for (int i = 1; i < pvdb.size(); i++) {
            String strForSongId = pvdb.get(i).getPvId();
            if (strForSongId.startsWith("#hide#")) strForSongId = strForSongId.substring(9);
            else strForSongId = strForSongId.substring(3);
            try {
                int songId = Integer.parseInt(strForSongId);
                if (songList.getByIdFirst(songId) == null) {
                    songList.add(new Songs(songId));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        HashMap<String, ArrayList<PvDbUnit>> songPvDbMap = new HashMap<>();
        pvdb.forEach(unit -> {
            if (unit.getFull().startsWith("#hide#")) {
                try {
                    unit = new PvDbUnit(unit.getFull().substring(6));
                } catch (PvDbLineNotFound e) {
                    throw new RuntimeException(e);
                }
            }
            if (!songPvDbMap.containsKey(unit.getPvId()))
                songPvDbMap.put(unit.getPvId(), new ArrayList<>());
            songPvDbMap.get(unit.getPvId()).add(unit);
        });
        songList.forEach(song -> {
            try {
                song.setPvdb(new SongPvDb(getFile(), songPvDbMap.get("pv_"+song.getIdToString())));
            } catch (IncorrectFile e) {
                throw new RuntimeException(e);
            }
        });
//        LogWorker.out(LogLevel.INFO, LogType.SONG, getClass(),
//                String.format("Songs loaded with %.4f ms, for mod %s, songs found: %d",
//                        (double) (System.nanoTime()-currentTime)/1000000, getFile().getParentFile().getParentFile().getName(), songList.size()));
        return songList;
    }
}
