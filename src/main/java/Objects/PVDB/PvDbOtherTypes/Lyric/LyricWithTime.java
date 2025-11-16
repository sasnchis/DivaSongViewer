package Objects.PVDB.PvDbOtherTypes.Lyric;

import CustomExceptions.LyricException;
import Objects.PVDB.PvDbUnit;
import Resourses.App.Language;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class LyricWithTime {
    private final ArrayList<PvDbUnit> units;
    private int orderNum;
    private long time;

    public LyricWithTime(ArrayList<PvDbUnit> units, long time, int orderNum) {
        this.units = units;
        this.time = time;
        this.orderNum = orderNum;
    }

    public ArrayList<PvDbUnit> getUnits() {
        return units;
    }

    public PvDbUnit getUnit(Language lang) throws LyricException {
        ArrayList<PvDbUnit> output = units.stream().filter(unit -> lang.filter(unit.getBase())).collect(Collectors.toCollection(ArrayList::new));
        if (output.size() > 1) throw new LyricException(this);
        if (output.size() == 0) return null;
        return output.get(0);
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public int getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(int orderNum) {
        this.orderNum = orderNum;
    }
}
