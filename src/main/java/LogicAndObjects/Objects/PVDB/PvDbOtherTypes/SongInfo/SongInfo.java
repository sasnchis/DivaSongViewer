package LogicAndObjects.Objects.PVDB.PvDbOtherTypes.SongInfo;

import LogicAndObjects.Objects.PVDB.ModPvDb;
import LogicAndObjects.Objects.PVDB.PvDbTypes.Diva_Type;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import LogicAndObjects.Objects.PVDB.SongPvDb;
import LogicAndObjects.Objects.Songs.Songs;
import GlobalResourses.App.Language;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class SongInfo implements Diva_Type {

    public static ArrayList<PvDbUnit> filterSongInfo(ArrayList<PvDbUnit> pvdb) {
        return pvdb.parallelStream().filter(unit -> unit.getBase().startsWith(".songinfo")).collect(Collectors.toCollection(ArrayList::new));
    }

    public static ArrayList<PvDbUnit> filterSongInfo(ArrayList<PvDbUnit> pvdb, Language lang) {
        return pvdb.parallelStream().filter(unit -> unit.getBase().startsWith(".songinfo") && lang.filter(unit.getBase())).collect(Collectors.toCollection(ArrayList::new));
    }
    public static PvDbUnit getSongInfo(ArrayList<PvDbUnit> pvdb, SongInfo_Types type) {
        if (type == null) return null;
        for (PvDbUnit unit : filterSongInfo(pvdb)) {
            System.out.println(filterSongInfo(pvdb));
            if (unit.getBase().contains(type.getPvdb()))
                return unit;
        }
        return null;
    }

    public static PvDbUnit getSongInfo(ModPvDb pvdb, SongInfo_Types types) {
        return getSongInfo(pvdb.getUnits(), types);
    }

    public static ArrayList<PvDbUnit> getSongInfo(SongPvDb pvdb) {
        return filterSongInfo(pvdb.getUnits());
    }

    @Override
    public boolean check(String str) {
        for (SongInfo_Types type : SongInfo_Types.values()) {
            if (type.check(str))
                return true;
        }
        return false;
    }

    private ArrayList<PvDbUnit> songInfoPvdb;

    public SongInfo(Songs song) {
        songInfoPvdb = getSongInfo(song.getPvDb());
    }

    public SongInfo() {
    }

    /**
     * Multi-Language
     */
    public ArrayList<PvDbUnit> getByType(SongInfo_Types type) {
        return songInfoPvdb.parallelStream().filter(unit -> unit.getBase().contains(type.getPvdb())).collect(Collectors.toCollection(ArrayList::new));
    }
    /**
     * Multi-Language
     */
    public String getByTypeAsString(SongInfo_Types type) {
        StringBuilder output = new StringBuilder();
        getByType(type).forEach(unit -> output.append(unit.getText()).append(" | "));
        return output.toString();
    }
}
