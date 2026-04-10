package LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric;

import Apps.AppLyric.Exceptions.LyricException;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import GlobalResourses.App.Language;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class LyricWithTime {
    private ArrayList<PvDbUnit> units;
    private int orderNum;
    private long time;

    public LyricWithTime(ArrayList<PvDbUnit> units, int orderNum, long time) {
        this.units = units;
        this.time = time;
        this.orderNum = orderNum;
    }

    public LyricWithTime(int orderNum, long time) {
        this.orderNum = orderNum;
        this.time = time;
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

    @Override
    public String toString() {
        return "LyricWithTime{" +
                "units=" + units +
                ", orderNum=" + orderNum +
                ", time=" + time +
                '}';
    }
}
