package LogicAndObjects.Objects.PVDB;

import LogicAndObjects.CustomExceptions.NoDifficulties;
import GlobalResourses.App.MyFilter;
import LogicAndObjects.Objects.Songs.Songs;

import java.util.Collection;

public enum DiffList {
    ALL(str -> true),
    PV1_0(str -> str.equals("1,0")),
    PV1_5(str -> str.equals("1,5")),
    PV2_0(str -> str.equals("2,0")),
    PV2_5(str -> str.equals("2,5")),
    PV3_0(str -> str.equals("3,0")),
    PV3_5(str -> str.equals("3,5")),
    PV4_0(str -> str.equals("4,0")),
    PV4_5(str -> str.equals("4,5")),
    PV5_0(str -> str.equals("5,0")),
    PV5_5(str -> str.equals("5,5")),
    PV6_0(str -> str.equals("6,0")),
    PV6_5(str -> str.equals("6,5")),
    PV7_0(str -> str.equals("7,0")),
    PV7_5(str -> str.equals("7,5")),
    PV8_0(str -> str.equals("8,0")),
    PV8_5(str -> str.equals("8,5")),
    PV9_0(str -> str.equals("9,0")),
    PV9_5(str -> str.equals("9,5")),
    PV10_0(str -> str.equals("10,0")),
    OTHER(str -> {
        double d = Double.parseDouble(str.replace(",","."));
        return d < 1 || d > 10;
    })
    ;
    private final MyFilter filter;

    DiffList(MyFilter filter) {
        this.filter = filter;
    }

    public boolean filter(Songs song) {
        try {
            Collection<Double> check = song.getDifficulties().values();
            for (Double d : check) {
                if (this.filter.filter(String.format("%.1f", d)))
                    return true;
            }
        } catch (NoDifficulties e) {
            e.printStackTrace();
        }
        return false;
    }
}
