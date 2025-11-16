package Objects.Songs;

import static Objects.PVDB.PvDbTypes.PvDb_2_Type.*;

import CustomExceptions.LogsTypes;
import CustomExceptions.NoDifficulties;
import Objects.PVDB.PVDB;
import Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import Objects.PVDB.PvDbOtherTypes.Lyric.Lyric;
import Objects.PVDB.PvDbOtherTypes.SongInfo.SongInfo;
import Objects.PVDB.PvDbTypes.PvDb_2_Type;
import Objects.PVDB.PvDbUnit;
import Objects.Songs.SongLogic.SongsInformation.SongStatus;
import Objects.Mods.Mods;
import Objects.PVDB.PvDbOtherTypes.Difficulties.DifficultyUtility;
import Objects.PVScript.PVScriptDecriptor.PVScript;
import Resourses.App.Globals;
import Settings.ProgramSettings;
import Utility.Logs;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableObjectValue;
import javafx.beans.value.ObservableValue;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public class Songs implements Comparable<Songs> {
    private PVDB pvdb;
    private final int id;
    private String name;

    public Songs(int id) {
        this.id = id;
    }

    public Mods getMod() {
        return pvdb.getMod();
    }

    public void setPvdb(PVDB pvdb) {
        this.pvdb = pvdb;
    }

    public PVDB getPvDb() {
        return pvdb;
    }

    public int getId() {
        if (id > 0) return id;
        else return -1;
    }

    public String getIdToString() {
        StringBuilder output = new StringBuilder(getId() + "");
        for (int i = 0; i < 3 && output.length() < 3; i++) {
            output.insert(0, "0");
        }
        return output.toString();
    }

    public boolean isHided() {
        if (getPvDb() == null) return false;
        return pvdb.isHided();
    }

    public void setName() {
        name = getName();
    }

    public String getName() {
        if (name != null && !name.isEmpty()) return name;
        String output = "";
        output = getName(song_name_en);
        if (output.equals("UNKNOWN"))
            output = getName(song_name);
        else return output;
        if (output.equals("UNKNOWN"))
            output = getName(song_name_reading);
        else return output;
        return output.equals("UNKNOWN") ? "UNKNOWN SONG" : output;
    }

    public String getName(PvDb_2_Type info) {
        if (!(info == song_name_en || info == song_name || info == song_name_reading)) return "ERROR";
        if (getPvDb() == null) return "UNKNOWN";
        if (pvdb.getPvDb(info) != null && pvdb.getPvDb(info).getText() != null) {
            return pvdb.getPvDb(info).getText();
        }
        return "UNKNOWN";
    }

    public String getPvDbAsString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (PvDbUnit pvDbUnit : pvdb.getUnits()) {
            if (isHided()) stringBuilder.append("#hide#");
            stringBuilder.append(pvDbUnit.toString()).append("\n");
        }
        return stringBuilder.toString();
    }

    @Override
    public String toString() {
        return id + ", " + getName();
    }

    public HashMap<Difficulty_3_Level, Double> getDifficulties() throws NoDifficulties {
        HashMap<Difficulty_3_Level, Double> output = new HashMap<>();
        for (Difficulty_3_Level myDiff : Difficulty_3_Level.values()) {
            double toAdd = DifficultyUtility.getDiff(pvdb, myDiff);
            if (toAdd != -1)
                output.put(myDiff, toAdd);
        }
        if (output.isEmpty()) throw new NoDifficulties(this);
        return output;
    }

    public double getDiffLevel(Difficulty_3_Level toFind) throws NoDifficulties {
        AtomicReference<Double> out = new AtomicReference<>();
        out.set(-1.0);
        getDifficulties().forEach((myDiff, value) -> {
            if (toFind == myDiff) {
                out.set(value);
            }
        });
        return out.get();
    }

    public HashMap<PvDb_2_Type, String> getInfo() {
        HashMap<PvDb_2_Type, String> output = new HashMap<>();
        HashSet<PvDb_2_Type> divaInfos = new HashSet<>(Arrays.asList(PvDb_2_Type.values()));
        for (PvDbUnit pvDbUnit : getPvDb().getUnits()) {
            for (PvDb_2_Type info : divaInfos) {
                if (pvDbUnit.getBase().contains(info.getPvDb())) {
                    output.put(info, pvDbUnit.getText());
                    divaInfos.remove(info);
                    break;
                }
            }
        }
        return output;
    }

    public SongStatus getStatus() {
        try {
            SongStatus output = SongStatus.DISABLED;
            if (getMod().getConfig().getStatus()) {
                output = SongStatus.ENABLED;
            }
            if ((output == SongStatus.ENABLED) && isHided()) output = SongStatus.HIDED;
            return output;
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "Can't display song status of " + getName(song_name_en));
            return SongStatus.DISABLED;
        }
    }

    @Override
    public int compareTo(Songs o) {
        return this.id - o.id;
    }

    @Override
    public boolean equals(Object object) {
        try {
            if (((Songs) object).getId() == this.getId() & ((Songs) object).getMod() == this.getMod())
                return true;
        } catch (Exception ignored) {
        }
        ;
        return super.equals(object);
    }

    public boolean isConflicted() {
        AtomicBoolean output = new AtomicBoolean(false);
        Globals.SONG_LIST.forEach(song -> {
            if (this != song)
                if (Globals.SONG_LIST.getSongsWithSameIds(song) >= 2) {
                    if (!checkSame(song)) {
                        output.set(true);
                    }
                }
        });
        return output.get();
    }

    public boolean checkSame(Songs checkedSong) {
        if (checkedSong == null) return false;
        if (!(this.getPvDb().getUnits().get(0).getPvId().equals(checkedSong.getPvDb().getUnits().get(0).getPvId())))
            return true;
        boolean output = true;
        HashSet<PvDbUnit> checkFirst = new HashSet<>();
        HashSet<PvDbUnit> checkSecond = new HashSet<>();
        checkFirst.add(this.pvdb.getPvDb(song_name));
        checkFirst.add(this.pvdb.getPvDb(song_name_en));
        checkFirst.add(this.pvdb.getPvDb(song_name_reading));
        checkSecond.add(checkedSong.pvdb.getPvDb(song_name));
        checkSecond.add(checkedSong.pvdb.getPvDb(song_name_en));
        checkSecond.add(checkedSong.pvdb.getPvDb(song_name_reading));
        for (PvDbUnit unit : checkFirst) {
            for (PvDbUnit unit2 : checkSecond) {
                if (unit == null || unit2 == null) continue;
                if (Objects.equals(unit.getBase(), unit2.getBase())) {
                    if (unit.getText() != null && unit2.getText() != null) {
                        if (!unit.getText().equals(unit2.getText())) {
                            output = false;
                        }
                    }
                }
            }
        }
        return output;
    }

    public HashMap<Difficulty_3_Level, PVScript> getScripts() throws IOException {
        HashMap<Difficulty_3_Level, PVScript> output = new HashMap<>();
        PVDB pvdb = getPvDb();
        File pathToScriptBase = pvdb.getPvDbFile().getParentFile().getParentFile();
        ArrayList<PvDbUnit> scriptFiles = pvdb.getDifficulty().parallelStream().
                filter(unit -> unit.getBase().contains("script_file_name"))
                .collect(Collectors.toCollection(ArrayList::new));
        for (Difficulty_3_Level level : Difficulty_3_Level.values()) {
            for (PvDbUnit toFind : scriptFiles) {
                if (toFind.getBase().contains(level.getPvdb())) {
                    File pathToScript = new File(pathToScriptBase + "\\" + toFind.getText().replace("/", "\\"));
                    try {
                        output.put(level, new PVScript(pathToScript));
                    } catch (IOException e) {
                        Logs.out(LogsTypes.CRITICAL, "PVScript " + pathToScript + " not found.");
                    }
                }
            }
        }
        return output;
    }

    public ObservableObjectValue<Integer> songIdProperty() {
        return new SimpleObjectProperty<>(getId());
    }

    public SimpleStringProperty songNameProperty() {
        if (ProgramSettings.SONGNAME_LANGUAGE.get() != null) {
            String name = getName(PvDb_2_Type.valueOf(ProgramSettings.SONGNAME_LANGUAGE.get()));
            if (name != null && !name.equals("UNKNOWN"))
                return  new SimpleStringProperty(name);
        }
        return new SimpleStringProperty(getName());
    }

    public ObservableObjectValue<Mods> modProperty() {
        return new SimpleObjectProperty<>(getMod());
    }

    public ObservableObjectValue<Double> easyProperty() {
        try {
            return new SimpleObjectProperty<>(getDifficulties().get(Difficulty_3_Level.EASY));
        } catch (NoDifficulties e) {
            return null;
        }
    }

    public ObservableObjectValue<Double> normalProperty() {
        try {
            return new SimpleObjectProperty<>(getDifficulties().get(Difficulty_3_Level.NORMAL));
        } catch (NoDifficulties e) {
            return null;
        }
    }

    public ObservableObjectValue<Double> hardProperty() {
        try {
            return new SimpleObjectProperty<>(getDifficulties().get(Difficulty_3_Level.HARD));
        } catch (NoDifficulties e) {
            return null;
        }
    }

    public ObservableObjectValue<Double> extremeProperty() {
        try {
            return new SimpleObjectProperty<>(getDifficulties().get(Difficulty_3_Level.EXTREME));
        } catch (NoDifficulties e) {
            return null;
        }
    }

    public ObservableObjectValue<Double> extraExtremeProperty() {
        try {
            return new SimpleObjectProperty<>(getDifficulties().get(Difficulty_3_Level.EXTRA_EXTREME));
        } catch (NoDifficulties e) {
            return null;
        }
    }

    public ObservableValue<SongStatus> songStatusProperty() {
        return new SimpleObjectProperty<>(getStatus());
    }


    public SongInfo getSongInfo() {
        return new SongInfo(this);
    }

    public Lyric getLyrics() {
        return new Lyric(this);
    }
}