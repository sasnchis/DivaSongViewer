package LogicAndObjects.Objects.PVDB;

import GlobalResourses.App.Language;
import GlobalResourses.App.ShowingPVDB_Info;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import LogicAndObjects.Objects.Songs.Songs;

import java.io.File;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class SongPvDb extends MainPvDb {

    public SongPvDb(File targetFile, ArrayList<PvDbUnit> pvdb) throws IncorrectFile {
        super(targetFile, pvdb);
    }

    @Override
    public void init() {
        return;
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

    public boolean isHided() {
        return pvdb.get(0).getFull().startsWith("#hide#");
    }

    public ArrayList<PvDbUnit> getPvDbBySongId(String songId) {
        return pvdb.parallelStream().filter(unit -> unit.getPvId().contains(songId))
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
