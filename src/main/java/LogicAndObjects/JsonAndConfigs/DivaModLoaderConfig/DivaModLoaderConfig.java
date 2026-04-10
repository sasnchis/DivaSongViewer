package LogicAndObjects.JsonAndConfigs.DivaModLoaderConfig;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import Utility.ReadersAndWriters.TxtWriter;
import org.tomlj.Toml;
import org.tomlj.TomlArray;
import org.tomlj.TomlParseResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import static Apps.AppSettings.ProgramSettings.DIVA_PATH;

public class DivaModLoaderConfig {
    public static Boolean enabled;
    public static Boolean console;
    public static String modsFolder;
    private static ArrayList<String> currentModsPriority;

    public static String filePath;

    public static void update() {
        LogWorker.out(LogLevel.INFO, LogType.SV_DML_DMM, DivaModLoaderConfig.class, "Update DML config");
        try {
            TomlParseResult tomlParseResult = Toml.parse(Paths.get(filePath));
            enabled = tomlParseResult.getBoolean("enabled");
            console = tomlParseResult.getBoolean("console");
            modsFolder = tomlParseResult.getString("mods");
            updateList();
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRASH, LogType.SV_DML_DMM, DivaModLoaderConfig.class, "Something happening when updating DML toml.", e);
            throw new RuntimeException(e);
        }
    }

    public static void updateList() {
        LogWorker.out(LogLevel.INFO, LogType.SV_DML_DMM, DivaModLoaderConfig.class, "Update DML mods priority list");
        try {
            TomlParseResult tomlParseResult = Toml.parse(Paths.get(filePath));
            currentModsPriority = new ArrayList<>();
            TomlArray readModsPriority = tomlParseResult.getArrayOrEmpty("priority");
            for (int i = 0; i < readModsPriority.size(); i++) {
                currentModsPriority.add(readModsPriority.getString(i));
            }
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRASH, LogType.SV_DML_DMM, DivaModLoaderConfig.class, "Something happening when updating DML toml.", e);
            throw new RuntimeException(e);
        }
    }

    public DivaModLoaderConfig() {
        LogWorker.out(LogLevel.INFO, LogType.SV_DML_DMM, DivaModLoaderConfig.class, "Init DML config");
        filePath = new File(DIVA_PATH.get()).getParent() + "\\config.toml";
        update();
    }

    public static ArrayList<String> getPriorityAsStringList() {
        // TODO
        updateList();
        return currentModsPriority;
    }

    public void setNewLoadOrder(Collection<Mods> mods) throws IOException {
        ArrayList<String> toSet = new ArrayList<>();
        mods.forEach(mod -> toSet.add(mod.toString()));
        currentModsPriority = toSet;
        writeConfig();
    }

    // TODO
    public void addMod(Mods mod) throws IOException {
        try {
            currentModsPriority.add(mod.getPriority(), mod.toString());
        } catch (IndexOutOfBoundsException e) {
            currentModsPriority.add(mod.toString());
        }
        writeConfig();
    }

    public void removeMod(Mods toAdd) throws IOException {
        ArrayList<String> alreadyExists = getPriorityAsStringList();
        ArrayList<String> output = new ArrayList<>();
        for (String alreadyExist : alreadyExists) {
            if (alreadyExist.equals(toAdd.toString())) continue;
            output.add(alreadyExist);
        }
        currentModsPriority = output;
        writeConfig();
    }

    public static int getPriority(Mods mod) {
        ArrayList<String> alreadyExists = getPriorityAsStringList();
        for (int i = 0; i < alreadyExists.size(); i++) {
            if (mod.toString().equals(alreadyExists.get(i)))
                return i;
        }
        return -1;
    }

    private static void writeConfig() throws IOException {
        TxtWriter writer = new TxtWriter(new File(filePath));
        ArrayList<String> output = new ArrayList<>(Arrays.asList(getTomlString().split("\n")));
        writer.writingToFile(output);
    }

    public static String getTomlString() {
        StringBuilder builder = new StringBuilder();
        builder.append("enabled").append(" = ").append(DivaModLoaderConfig.enabled).append("\n");
        builder.append("console").append(" = ").append(DivaModLoaderConfig.console).append("\n");
        builder.append("mods").append(" = ").append("\"").append(DivaModLoaderConfig.modsFolder).append("\"\n");
        builder.append("priority").append(" = ").append("[");
        DivaModLoaderConfig.currentModsPriority.forEach(mod -> {
                    builder.append("\"").append(mod).append("\"");
                    if (mod != DivaModLoaderConfig.currentModsPriority.get(DivaModLoaderConfig.currentModsPriority.size()-1))
                        builder.append(", ");
                });
        builder.append("]").append("\n");
        return builder.toString();
    }
}
