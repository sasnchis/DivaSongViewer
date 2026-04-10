package LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric;

import LogicAndObjects.Objects.PVDB.PvDbTypes.Diva_Type;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import GlobalResourses.App.Language;
import LogicAndObjects.Objects.Songs.Songs;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Lyric implements Diva_Type {
    private final ArrayList<PvDbUnit> units;

    public Lyric(ArrayList<PvDbUnit> units) {
        this.units = units;
    }

    public Lyric(Songs song) {
        this(song.getPvDb().getLyrics(Language.All));
    }

    public ArrayList<PvDbUnit> getUnitsByLang(Language lang) {
        return units.stream().filter(unit -> lang.filter(unit.getBase())).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<PvDbUnit> getUnits() {
        return units;
    }

    public ArrayList<PvDbUnit> getUnitsByPos(int pos) {
        if (pos <= 0) return null;
        String posAsStr = "0".repeat(3 - String.valueOf(pos).length()) + pos;
        return units.stream().filter(unit -> unit.getBase().endsWith(posAsStr)).collect(Collectors.toCollection(ArrayList::new));
    }
    public PvDbUnit getUnitPosLang(int pos, Language lang) {
        if (pos <= 0) return null;
        String posAsStr = "0".repeat(3 - String.valueOf(pos).length()) + pos;
        try {
            return units.stream().filter(unit -> lang.filter(unit.getBase()) && unit.getBase().endsWith(posAsStr)).findFirst().get();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Empty constructor
     */
    public Lyric() {
        units = null;
    }

    @Override
    public boolean check(String str) {
        return str.contains(".lyric");
    }
}
