package LogicAndObjects.Objects.Songs;

import static LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type.*;

import LogicAndObjects.CustomExceptions.NoDifficulties;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVDB.ModPvDb;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric.Lyric;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.SongInfo.SongInfo;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import LogicAndObjects.Objects.PVDB.SongPvDb;
import LogicAndObjects.Objects.Songs.SongLogic.SongsInformation.SongStatus;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.DifficultyUtility;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVScript;
import LogicAndObjects.ProcessWorker.DivaSongProcess;
import Apps.AppSettings.ProgramSettings;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableObjectValue;
import javafx.beans.value.ObservableValue;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public class Songs implements Comparable<Songs> {
    private SongPvDb pvdb;
    private final int id;
    private String name;

    public Songs(int id) {
        this.id = id;
    }

    public Mods getMod() {
        return pvdb.getMod();
    }

    public void setPvdb(SongPvDb pvdb) {
        this.pvdb = pvdb;
    }

    public SongPvDb getPvDb() {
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
        return id + ", " + songNameProperty().get();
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
            if (getMod().getModConfig().getStatus()) {
                output = SongStatus.ENABLED;
            }
            if ((output == SongStatus.ENABLED) && isHided()) output = SongStatus.HIDED;
            return output;
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.SONG, this.getClass(), "Can't display song status of " + getName(song_name_en), e);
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

    public HashMap<Difficulty_3_Level, PVScript> getScripts() throws IOException {
        HashMap<Difficulty_3_Level, PVScript> output = new HashMap<>();
        SongPvDb pvdb = getPvDb();
        File pathToScriptBase = pvdb.getPvDbFile().file.getParentFile().getParentFile();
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
                        LogWorker.out(LogLevel.CRITICAL, LogType.SONG, this.getClass(), "PVScript " + pathToScript + " not found.", e);
                    }
                }
            }
        }
        return output;
    }

    public void selectInDiva() {
        try {
            if (getMod().getModConfig().getStatus() && !isHided())
                DivaSongProcess.changeID(getId(), 4);
        } catch (Exception e) {
            LogWorker.out(LogLevel.WARNING, LogType.SONG, this.getClass(), "Can't select song in Diva. ", e);
        }
    }
    public ObservableObjectValue<Integer> songIdProperty() {
        return new SimpleObjectProperty<>(getId());
    }
    public SimpleStringProperty songNameProperty() {
        if (ProgramSettings.SONGNAME_LANGUAGE.get() != null) {
            String name = getName(PvDb_2_Type.valueOf(ProgramSettings.SONGNAME_LANGUAGE.get()));
            if (name != null && !name.equals("UNKNOWN"))
                return new SimpleStringProperty(name);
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