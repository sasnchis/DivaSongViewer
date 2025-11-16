package Objects.Mods;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import CustomExceptions.MegaMixContainsMDATA;
import DivaModManagerJSON.DMM_Mod;
import Objects.Mods.ModsLogic.*;
import Resourses.App.Globals;
import Utility.Logs;
import com.google.gson.annotations.Expose;
import javafx.beans.property.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

import static Resourses.App.Globals.DIVA_MOD_MANAGER;

public class Mods {
    private final HashSet<ModsType> types;
    @Expose
    private final String targetDir;
    @Expose
    private final String name;
    @Expose
    private Date date;
    private long fileSize;

    public Mods(String targetDir) throws IncorrectFile {
        types = new HashSet<>();
        this.targetDir = targetDir;
        try {
            checkerPvDb();
        } catch (MegaMixContainsMDATA e) {
            e.printError();
        }

        name = this.toString();
        try {
            Path folder = Paths.get(targetDir);
            date = new Date(Files.walk(folder)
                    .filter(p -> !Globals.filesUpdatedByProgram.contains(p.toFile().getName()))
                    .mapToLong(p -> {
                        try {
                            return Files.getLastModifiedTime(p).toMillis();
                        } catch (IOException e) {
                            return -1;
                        }
                    }).max().getAsLong());
            fileSize = Files.walk(folder)
                    .filter(p -> p.toFile().isFile())
                    .mapToLong(p -> p.toFile().length())
                    .sum();
        } catch (IOException e) {
            date = null;
            fileSize = Long.MAX_VALUE;
        }
    }

    public long getFileSize() {
        return fileSize;
    }

    public String getName() {
        return name;
    }

    public Date getDate() {
        return date;
    }

    public void setTypes() throws NullPointerException {
        for (ModsType type : ModsType.values()) {
            if (type.thisType(this)) types.add(type);
        }
    }

    public boolean containsType(ModsType type) {
        return types.contains(type);
    }

    public boolean containsType(String type) {
        return containsType(ModsType.getType(type));
    }

    public HashSet<ModsType> getTypes() {
        return types;
    }

    private String checkerPvDb() throws MegaMixContainsMDATA {
//        File file = new File(targetDir + "\\rom\\mod_pv_db.txt");
//        if ((Globals.DIVA_PATH instanceof DivaMegaMixExe) && file.exists())
//            return file.getPath();
//        file = new File(targetDir + "\\rom\\mdata_pv_db.txt");
//        if (file.exists()) {
//            if (Globals.DIVA_PATH instanceof DivaMegaMixExe) throw new MegaMixContainsMDATA(this);
//            return file.getPath();
//        }
        return null;
    }
    public void setPriority(int position) throws IOException {
//        DML_CONFIG.changePriority(position, this);
//        DIVA_MOD_MANAGER.getParsed().getCurrentConfig().getCurrentLoadout().changePriority(position, this);
    }

    public int getPriority() { // TODO
        try {
            ArrayList<DMM_Mod> mods = DIVA_MOD_MANAGER.getParsed().getCurrentConfig().getCurrentLoadout().getMods();
            for (int i = 0; i < mods.size(); i++) {
                if (this.toString().equals(mods.get(i).getName()))
                    return i;
            }
        } catch (NullPointerException ignored) {
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "Somewhat will happen in " + getClass() + ". " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    public static Mods getModByPriority(int priority, Collection<Mods> modList) {
        ArrayList<DMM_Mod> mods = DIVA_MOD_MANAGER.getParsed().getCurrentConfig().getCurrentLoadout().getMods();
        return getMod(modList, mods.get(priority).getName());
    }

    public String getTargetDir() {
        return targetDir;
    }

    public ModJsonReader getJson() {
        if (ModJsonReader.jsonExists(targetDir))
            return new ModJsonReader(targetDir);
        return null;
    }

    public ModConfigReader getConfig() throws IncorrectFile {
        return new ModConfigReader(targetDir, "config.toml");
    }

    @Override
    public String toString() {
        return new File(targetDir).getName();
    }

    public ModConfigWriter getConfigWriter() {
        return new ModConfigWriter(targetDir, "config.toml");
    }

    public ModsUpdateStatus getUpdateStatus() {
        for (Mods mod : Globals.MOD_LIST_FROM_JSON) {
            if (mod.targetDir.equals(this.getTargetDir())) {
                if (this.getDate().getTime() - mod.getDate().getTime() > 1000) {
                    return ModsUpdateStatus.UPDATE;
                }
                return ModsUpdateStatus.OLD;
            }
        }
        return ModsUpdateStatus.NEW;
    }

    public static Mods getMod(Collection<Mods> modsList, String toFind) {
        for (Mods mod : modsList) {
            if (mod.toString().equals(toFind)) {
                return mod;
            }
        }
        return null;
    }

    public BooleanProperty booleanEnabledProperty() {
        try {
            return new SimpleBooleanProperty(getConfig().getStatus());
        } catch (IncorrectFile | NullPointerException e) {
            return new SimpleBooleanProperty(false);
        }
    }

    public StringProperty stringNameProperty() {
        return new SimpleStringProperty(this.toString());
    }

    public ObjectProperty<Set<ModsType>> modsTypeObjectProperty() {
        return new SimpleObjectProperty<>(getTypes());
    }

    public SimpleObjectProperty<Long> lastUpdateProperty() {
        return new SimpleObjectProperty<>(getDate().getTime());
    }

    public SimpleObjectProperty<Integer> priorityProperty() {
        return new SimpleObjectProperty<>(getPriority());
    }

    public SimpleObjectProperty<Long> fileSizeProperty() {
        return new SimpleObjectProperty<>(getFileSize());
    }
}
