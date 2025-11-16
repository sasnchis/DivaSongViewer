package Objects.PVDB;

import CustomExceptions.LogsTypes;
import CustomExceptions.PvDbNotFound;
import Objects.Songs.SongLoader;
import Objects.Mods.Mods;
import Objects.PVDB.PvDbTypes.PvDb_2_Type;
import Objects.Songs.Songs;
import Utility.Logs;
import Resourses.App.Language;
import Resourses.App.ShowingPVDB_Info;

import java.io.File;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class PVDB {
    private ArrayList<PvDbUnit> pvdb;
    private final Mods mod;

    public PVDB(Mods mod) {
        pvdb = new ArrayList<>();
        this.mod = mod;
    }

    public PVDB(Mods mod, ArrayList<PvDbUnit> pvdb) {
        this.pvdb = pvdb;
        this.mod = mod;
    }

    public ArrayList<PvDbUnit> getUnits() {
        return pvdb;
    }
    public Mods getMod() {
        return mod;
    }
    public File getPvDbFile() {
        File file = new File(mod.getTargetDir() + "\\rom\\mod_pv_db.txt");
        if (!file.exists()) return null;
        return file;
    }

    public void setPvdb(ArrayList<PvDbUnit> pvdb) {
        this.pvdb = pvdb;
    }

    public ArrayList<PvDbUnit> getLyrics(Language lang) {
        return pvdb.parallelStream().filter(unit -> unit.getBase().contains(".lyric") && lang.filter(unit.getBase())).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PvDbUnit> getAnotherSong() {
        return pvdb.parallelStream().filter(unit -> unit.getBase().contains(".another_song.")).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PvDbUnit> getDifficulty() {
        return pvdb.parallelStream().filter(unit -> unit.getBase().contains(".difficulty.")).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PvDbUnit> getPerformer() {
        return pvdb.parallelStream().filter(unit -> unit.getBase().contains(".performer")).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PvDbUnit> getMotion() {
        return pvdb.parallelStream().filter(unit -> unit.getBase().contains(".motion")).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PvDbUnit> getOsageInit() {
        return pvdb.parallelStream().filter(unit -> unit.getBase().contains(".osage_init")).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PvDbUnit> getStageParam() {
        return pvdb.parallelStream().filter(unit -> unit.getBase().contains(".stage_param")).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PvDbUnit> getNames() {
        return pvdb.parallelStream().filter(unit -> unit.getBase().contains(".song_name")).collect(Collectors.toCollection(ArrayList::new));
    }



    public ArrayList<PvDbUnit> getPvDb(ShowingPVDB_Info info, Language lang) {
        return pvdb.parallelStream().filter(unit -> info.filter(unit.getBase()) && lang.filter(unit.getBase()))
                .collect(Collectors.toCollection(ArrayList::new));
//            if (info.filter(pvDbUnit.getBase()) && lang.filter(pvDbUnit.getBase()));
    }

    public PvDbUnit getPvDb(String s) {
        for (PvDbUnit pvDbUnit : pvdb) {
            if (pvDbUnit.getBase().contains(s))
                return pvDbUnit;
        }
        return null;
    }

    public PvDbUnit getPvDb(PvDb_2_Type info) {
        for (PvDbUnit pvDbUnit : pvdb) {
            if (pvDbUnit.getBase().contains(info.getPvDb()))
                return pvDbUnit;
        }
        return null;
    }

    public static PvDbUnit get(String str) {
        try {
            return new PvDbUnit(str);
        } catch (PvDbNotFound e) {
            Logs.out(LogsTypes.CRITICAL, "Can't create PvDbUnit pvdb for " + str);
            return null;
        }
    }

    public boolean isHided() {
        return pvdb.get(0).getFull().startsWith("#hide#");
    }

    public static ArrayList<String> loadPVDB(Mods mod, Songs song) {
        SongLoader loader = new SongLoader(mod);
        if (loader.getReader() == null || loader.getReader().read() == null) return null;
        return (ArrayList<String>) loader.getReader().read().parallelStream()
                .filter(str -> str.startsWith("pv_" + song.getIdToString()) || str.startsWith("#hide#pv_" + song.getIdToString())).collect(Collectors.toList());
    }

    public void loadPVDB(Songs song) {
        pvdb = loadPVDB(mod, song).parallelStream().map(PVDB::get).collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public String toString() {
        return "Mod " + mod + ", pvdb: " + pvdb;
    }
}
