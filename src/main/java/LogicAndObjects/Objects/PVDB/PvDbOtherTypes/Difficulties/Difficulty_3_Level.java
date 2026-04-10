package LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public enum Difficulty_3_Level {
    EASY("Easy","Esy", "difficulty.easy.0."),
    NORMAL("Normal","Nrm", "difficulty.normal.0."),
    HARD("Hard","Hrd", "difficulty.hard.0."),
    EXTREME("Extreme","Ex", "difficulty.extreme.0."),
    EXTRA_EXTREME("Extra Extreme","ExEx", "difficulty.extreme.1.")
    ;
    private final String name;
    private final String shortName;
    private final String pvdb;


    Difficulty_3_Level(String name, String shortName, String pvdb) {
        this.name = name;
        this.shortName = shortName;
        this.pvdb = pvdb;
    }

    public String getName() {
        return name;
    }

    public String getShortName() {
        return shortName;
    }

    public String getPvdb() {
        return pvdb;
    }

    public static List<Difficulty_3_Level> asList() {
        return new ArrayList<>(List.of(Difficulty_3_Level.values()));
    }

    public static ObservableList<Difficulty_3_Level> asObsList() {
        return FXCollections.observableList(asList());
    }
}
