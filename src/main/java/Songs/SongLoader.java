package Songs;


import PVDB.PVDB;
import Resourses.App.CustomSongList;
import CustomExceptions.LogsTypes;
import CustomExceptions.IncorrectFile;
import CustomExceptions.MegaMixContainsMDATA;
import Folders.DivaMegaMixExe;
import Utility.Logs;
import Utility.MyUtilities;
import Utility.ReadersAndWriters.PvDbReader;
import Resourses.App.Globals;
import Mods.Mods;

import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


public class SongLoader {
    private PvDbReader reader;
    private final Mods mod;

    public PvDbReader getReader() {
        return reader;
    }

    public SongLoader(Mods mod) {
        this.mod = mod;
        String path = mod.getTargetDir() + "\\rom";
        File modPvDbFile = new File(path + "\\mod_pv_db.txt");
        File mdataPvDbFile = new File(path + "\\mdata_pv_db.txt");
        try {
            if (modPvDbFile.exists()) { // Mod has mod_pv_db
                reader = new PvDbReader(path, modPvDbFile.getName());
            } else if (mdataPvDbFile.exists()) { // else has mdata?
                reader = new PvDbReader(path, mdataPvDbFile.getName());
                throw new MegaMixContainsMDATA(mod); // megamix works bad with MDATA_PV_DB warning
            }
        } catch (IncorrectFile e) {
            e.printStackTrace();
        } catch (MegaMixContainsMDATA e) {
            Logs.out(LogsTypes.WARNING, "Mod " + e.getMessage() + " contains MDATA_PV_DB");
        }
    }

    private static int getSongId(String str) throws StringIndexOutOfBoundsException {
        return MyUtilities.isInteger(str.substring(0, str.indexOf(".")).substring(3));
    }

    public static CustomSongList loadAll(Collection<Mods> modsList) {
        CustomSongList output = new CustomSongList();
        for (Mods mod : modsList) {
            SongLoader songLoader = new SongLoader(mod);
            for (Songs song : songLoader.loadMod()) {
                PVDB pvdb = new PVDB(mod);
                Songs checkedSong = output.getById(song.getId());
                if (checkedSong == null || !checkedSong.getMod().equals(mod)) {
                    song.setPvdb(pvdb);
                    song.getPvDb().loadPVDB(song);
                    output.add(song);
                }
            }
        }
        return output;
    }

    private CustomSongList loadMod() {
        CustomSongList output = new CustomSongList();
        Logs log = new Logs(LogsTypes.INFO);
        log.out("Loading " + mod.getTargetDir());
        long time = System.currentTimeMillis();
        if (reader == null || reader.read() == null) return output;
        List<String> filteredReader = reader.read().stream()
                .filter(str -> str.startsWith("pv_") || str.startsWith("#hide#pv_"))
                .collect(Collectors.toList());

        for (String str : filteredReader) {
            int currentSongId;
            if (str.startsWith("#hide#")) currentSongId = getSongId(str.substring(6));
            else currentSongId = getSongId(str);
            if (output.getById(currentSongId) == null) {
                Songs toAdd = new Songs(currentSongId);
                output.add(toAdd);
            }
        }
        log.out("Complete, time - " + (System.currentTimeMillis() - time));
        return output;
    }

    public static void reloadPvDb(Mods mod, Songs toChange) {
        CustomSongList newSongList = loadAll(Collections.singleton(mod));
        ;
        Songs songToSet = newSongList.getById(toChange.getId());
        for (int i = 0; i < Globals.SONG_LIST.size(); i++) {
            if (Globals.SONG_LIST.get(i).getId() == songToSet.getId() && Globals.SONG_LIST.get(i).getMod() == mod) {
                Globals.SONG_LIST.set(i, songToSet);
            }
        }
    }
}
