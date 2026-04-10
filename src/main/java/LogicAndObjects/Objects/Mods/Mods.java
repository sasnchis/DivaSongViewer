package LogicAndObjects.Objects.Mods;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Exceptions.ModConfigException;
import LogicAndObjects.Objects.Mods.ModsLogic.*;
import GlobalResourses.App.Globals;
import LogicAndObjects.JsonAndConfigs.ModsJson.ModsJsonFile;
import javafx.beans.property.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Mods {
    private final HashSet<ModsType> types;
    private final String targetDir;
    private final String name;
    private Date lastModified;
    private long fileSize;

    private final ModConfig modConfig;

    public Mods(String targetDir) throws IncorrectFile {
        types = new HashSet<>();
        this.targetDir = targetDir;
        name = this.toString();
        // LastModified getting
        try {
            Path folder = Paths.get(targetDir);
            lastModified = new Date(Files.walk(folder)
                    .filter(p -> !Globals.filesUpdatedByProgram.contains(p.toFile().getName()))
                    .mapToLong(p -> {
                        try {
                            return Files.getLastModifiedTime(p).toMillis();
                        } catch (IOException e) {
                            return -1;
                        }
                    }).max().getAsLong());
        } catch (IOException e) {
            lastModified = null;
        }

        // Try to get file size
        Globals.threadsPool.addTask(() -> {
            try {
                Path folder = Paths.get(targetDir);
                fileSize = Files.walk(folder)
                        .filter(p -> p.toFile().isFile())
                        .mapToLong(p -> p.toFile().length())
                        .sum();
            } catch (IOException e) {
                fileSize = Long.MAX_VALUE;
            }
        });

        try {
            modConfig = new ModConfig(this);
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRASH, LogType.MODS, getClass(), "Can't read " + targetDir + " config.", e);
            throw new RuntimeException(e);
        }
    }

    public long getFileSize() {
        return fileSize;
    }

    public String getName() {
        return name;
    }

    public Date getLastModified() {
        return lastModified;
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

    public int getPriority() {
        return ModsJsonFile.getModsPriority(this);
    }

    public static Mods getModByPriority(int priority, Collection<Mods> modList) {
        String name = ModsJsonFile.getSVModsByPriority(priority).getName();
        return modList.parallelStream().filter(mod -> mod.getName().equals(name)).findFirst().orElse(null);
    }

    public String getTargetDir() {
        return targetDir;
    }

    public ModJsonReader getJson() {
        if (ModJsonReader.jsonExists(targetDir))
            return new ModJsonReader(targetDir);
        return null;
    }

    public String getTomlPath() {
        return getTargetDir() + "\\config.toml";
    }

    public ModConfig getModConfig() throws IncorrectFile, IOException {
        return modConfig;
    }

    @Override
    public String toString() {
        return new File(targetDir).getName();
    }

    /**
     * Set enabled in config.toml in Mod folder and add in DML config.toml
     * Returns TRUE when the mod was successfully enabled/disabled.
     * Returns FALSE when method failed with any errors
     */
    public boolean setEnabled(boolean enabled) {
        try {
            if (enabled)
                Globals.DML_CONFIG.addMod(this);
            else
                Globals.DML_CONFIG.removeMod(this);
            modConfig.setStatus(enabled);
            modConfig.write();
            return true;
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.MODS, this.getClass(), "Can't change \"enable\"", e);
            return false;
        }
    }

    public BooleanProperty booleanEnabledProperty() {
        try {
            return new SimpleBooleanProperty(getModConfig().getStatus());
        } catch (IncorrectFile | NullPointerException | IOException | ModConfigException e) {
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
        return new SimpleObjectProperty<>(getLastModified().getTime());
    }

    public SimpleObjectProperty<Integer> priorityProperty() {
        return new SimpleObjectProperty<>(getPriority());
    }

    public SimpleObjectProperty<Long> fileSizeProperty() {
        return new SimpleObjectProperty<>(getFileSize());
    }
}
