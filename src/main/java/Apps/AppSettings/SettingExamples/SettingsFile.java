package Apps.AppSettings.SettingExamples;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import Utility.MyUtilities;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class SettingsFile {
    private final static String settingsPath = MyUtilities.getRuntimePath() + "\\sv_settings.config";


    public static String read(String name) {
        ArrayList<String> settingList = readAllFile();
        for (String s : settingList)
            if (s.startsWith(name))
                if (s.split("=").length == 2)
                    return s.split("=")[1];
                else return "";
        return null;
    }

    public static void write(String name, String equals) {
        if (equals == null) return;
        ArrayList<String> settingList = readAllFile();
        boolean requiredAdd = true;
        for (int i = 0; i < settingList.size(); i++) {
            String[] arr = settingList.get(i).split("=");
            if (arr.length > 2) throw new RuntimeException("Something in sv_config.toml contains\"=\"");
            if (arr[0].equals(name)) {
                requiredAdd = false;
                settingList.set(i, name + "=" + equals);
            }
        }
        if (requiredAdd) settingList.add(name + "=" + equals);
        try {
            PrintWriter writer = new PrintWriter(settingsPath, StandardCharsets.UTF_8);
            StringBuilder toWrite = new StringBuilder();
            for (String s : settingList) {
                toWrite.append(s).append("\n");
            }
            writer.print(toWrite);
            writer.flush();
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void createSettings() {
        try {
            new File(settingsPath).createNewFile();
        } catch (FileAlreadyExistsException ignored) {

        } catch (IOException e) {
            LogWorker.out(LogLevel.CRASH, LogType.SETTINGS, SettingsFile.class, "Can't create settings file.", e);
            throw new RuntimeException(e);
        }
    }


    /***
     * @return List from @settingsPath
     *  1. Ignore null lines
     *  2. Ignore lines start with #
     */
    private static ArrayList<String> readAllFile() {
        if (!(new File(settingsPath).exists()))
            createSettings();
        try {
            ArrayList<String> list = (ArrayList<String>) Files.readAllLines(Paths.get(settingsPath), StandardCharsets.UTF_8);
            ArrayList<String> output = new ArrayList<>();
            list.forEach(s -> {
                if (s.length() > 1 && !s.startsWith("#"))
                    output.add(s.trim());
            });
            return output;
        } catch (IOException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.SETTINGS, SettingsFile.class, "Reading error.", e);
        }
        LogWorker.out(LogLevel.CRASH, LogType.SETTINGS, SettingsFile.class, "Settings file print error.");
        throw new RuntimeException();
    }

}
