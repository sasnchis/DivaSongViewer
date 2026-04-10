package LogicAndObjects.Objects.PVDB;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Songs.Songs;
import Utility.MyUtilities;
import Utility.ReadersAndWriters.TxtReader;

import java.io.File;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class PvDbFile extends TxtReader {
    public PvDbFile(Mods mod) throws IncorrectFile {
        this(new File(mod.getTargetDir()));
    }
    public PvDbFile(File file) throws IncorrectFile {
        super(file);
        if (!isPvDb(file)) throw new IncorrectFile(file + " isn't pvdb");
    }

    public static boolean isPvDb(File file) {
        return file != null && file.getName().toLowerCase().endsWith("pv_db.txt");
    }

    @Override
    public String notEmpty(String s) {
        if (s.startsWith("pv_") || s.startsWith("#hide#pv_")) {
            return s; // correct
        } else {
            return null;
        }
    }

    public ArrayList<String> isSorted() {
        ArrayList<String> output = new ArrayList<>();
        ArrayList<String> pvdb = super.read();
        try {
            for (int i = 1; i < pvdb.size(); i++) {
                int equals = MyUtilities.stringComparator().compare(pvdb.get(i), pvdb.get(i-1));
                if (equals <= -1) {
                    output.add("Sorting error: :" + pvdb.get(i) + "\nRequired be before: " + pvdb.get(i-1));
//                    LogWorker.out(LogLevel.WARNING, LogType.SONG, getClass(), "Sorting error, " + pvdb.get(i) + " after " + pvdb.get(i-1) + " (not alphabetical)");
//                    return false;
                }
                if (equals == 0) {
                    output.add("Duplicate string: " + pvdb.get(i));
//                    LogWorker.out(LogLevel.WARNING, LogType.SONG, getClass(), "Duplicate string, " + pvdb.get(i) + " and " + pvdb.get(i-1));
//                    return false;
                }
            }
        } catch (IndexOutOfBoundsException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.CHECKER, getClass(), "Something happening when checking " + pvdb, e);
            return null;
        }
        return output;
    }

    // READER //
    public ArrayList<String> loadPvDbAsStrings(Songs song) {
        if (read() == null) return null;
        return (ArrayList<String>) read().parallelStream()
                .filter(str -> str.startsWith("pv_" + song.getIdToString()) || str.startsWith("#hide#pv_" + song.getIdToString())).collect(Collectors.toList());
    }

    public ArrayList<PvDbUnit> loadPvDbAsUnits(Songs song) {
        return new ArrayList<>(loadPvDbAsStrings(song).parallelStream().map(ModPvDb::get).collect(Collectors.toCollection(ArrayList::new)));
    }

    /**
     * Find MDATA_PV_DB.txt and MOD_PV_DB.txt files in mod folder -> {mod_path}\rom\mod_pv_db.txt
     * @param targetModPath - mod folder
     * @return - null if not found
     *         - When contains mod_pv_db.txt and mdata_pv_db.txt returns mod_pv_db.txt with warning notification
     *         - When contains only mod_pv_db.txt - return this
     */
    public static File checkPvDbFile(File targetModPath) {
        File mod_pv_db_txt = new File(targetModPath.getAbsolutePath()+"\\rom\\mod_pv_db.txt");
        File mdata_pv_db_txt = new File(targetModPath.getAbsolutePath()+"\\rom\\mdata_pv_db.txt");
        if (!mod_pv_db_txt.exists() && !mdata_pv_db_txt.exists()) {
            return null;
        } else {
            if (mdata_pv_db_txt.exists()) {
                LogWorker.out(LogLevel.WARNING, LogType.MODS, PvDbFile.class, "Mod contains mdata_pv_db.txt. " + targetModPath);
                if (mod_pv_db_txt.exists()) return mod_pv_db_txt;
                else return mdata_pv_db_txt;
            } else
                return mod_pv_db_txt;
        }
    }
}