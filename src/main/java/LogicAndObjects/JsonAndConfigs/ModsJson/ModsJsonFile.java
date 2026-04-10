package LogicAndObjects.JsonAndConfigs.ModsJson;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import Utility.MyUtilities;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import javafx.application.Platform;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class ModsJsonFile {
    private final static String path = MyUtilities.getRuntimePath()+"\\SongViewerMods.json";

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    public static final SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy");

    private static ArrayList<ModsJson> parsed;


    public ModsJsonFile() {
        try {
            new File(path).createNewFile();
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.GENERAL, getClass(), "Can't create SongViewerMods.json file.", e);
        }
    }

    public void generateJson(List<ModsJson> modsList) {
        try {
            ModsJsonList list = new ModsJsonList(modsList);
            // Записываем в файл
            try (FileWriter writer = new FileWriter(path)) {
                gson.toJson(list, writer);
            }
        } catch (IOException e) {
            LogWorker.out(LogLevel.CRASH, LogType.GENERAL, getClass(), "Can't create SongViewerMods.json file. \n\t\t\tClosing program in 5 seconds...", e);
            try {Thread.sleep(5000);} catch (Exception ignored) { }
            Platform.exit();
            System.exit(1);
        }
    }

    public static List<ModsJson> parseJson(boolean ignoreParseIfNotLoaded) {
        if (parsed != null && ignoreParseIfNotLoaded) return parsed;
        try (Reader reader = new FileReader(path)) {
            parsed = new ArrayList<>(gson.fromJson(reader, ModsJsonList.class).getModList());
            return parsed;
        } catch (IOException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.GENERAL, ModsJsonFile.class, "Can't read SongViewer json file.", e);
            return null;
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRASH, LogType.GENERAL, ModsJsonFile.class, "Something happening with reader SongViewer json file.", e);
            throw new RuntimeException();
        }
    }

    public static int getModsPriority(Mods mod) {
        try {
            if (parsed == null) parseJson(true);
            for (int i = 0; i < parsed.size(); i++) {
                if (parsed.get(i).getName().equals(mod.getName()))
                    return i;
            }
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.MODS, ModsJsonFile.class, "Unable to get priority of mod.", e);
        }
        return -1;
    }

    public static ModsJson getSVModsByPriority(int priority) {
        if (parsed == null) parseJson(true);
        return parsed.get(priority);
    }
}
