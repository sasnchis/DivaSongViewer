package Utility.ReadersAndWriters;

import CustomExceptions.LogsTypes;
import Graphics.Apps.SettingsApp.SettingsMain;
import Mods.Mods;
import Utility.Logs;
import Utility.MyUtilities;
import Resourses.App.Globals;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class DivaModLoaderConfig extends TxtReader {
    private static ArrayList<String> currentModsPriority;

    @Override
    public String notEmpty(String s) {
        return s;
    }

    public DivaModLoaderConfig() {
        super(new File(SettingsMain.DivaPath.get()).getParent(), "config.toml");
    }

    public boolean getEnabled() {
        try {
            String s = MyUtilities.strGetAfterEquals(findText("enabled")).trim();
            return Boolean.parseBoolean(s);
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "Can't load \"enabled\" in DML config");
            return false;
        }
    }

    public boolean getConsole() {
        try {
            String s = MyUtilities.strGetAfterEquals(findText("console")).trim();
            return Boolean.parseBoolean(s);
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "Can't load \"console\" in DML config");
            return false;
        }
    }

    public String getModsFolder() {
        return MyUtilities.strGetAfterEquals(findText("mods")).trim().replace("\"", "");
    }

    public String getVersion() {
        return MyUtilities.strGetAfterEquals(findText("version")).trim().replace("\"", "");
    }

    public ArrayList<String> getModsPriority() {
        String s = MyUtilities.strGetAfterEquals(findText("priority")).trim();
        s = s.substring(1);
        s = s.substring(0, s.length()-1);
        s = s.replace("\", ", "\u8145");
        s = s.replace("\"", "");

        ArrayList<String> output = new ArrayList<>(Arrays.asList(s.split("\u8145")));
        return output;
    }

    public ArrayList<String> addMod(int position, Mods toAdd) {
        ArrayList<String> alreadyExists = getModsPriority();
        ArrayList<String> output = new ArrayList<>();
        for (int i = 0; i < alreadyExists.size(); i++) {
            if (i == position) output.add(toAdd.toString());
            output.add(alreadyExists.get(i));
        }
        return output;
    }

    public ArrayList<String> removeMod(Mods toAdd) {
        ArrayList<String> alreadyExists = getModsPriority();
        ArrayList<String> output = new ArrayList<>();
        for (String alreadyExist : alreadyExists) {
            if (alreadyExist.equals(toAdd.toString())) continue;
            output.add(alreadyExist);
        }
        return output;
    }

    public void addModsInPriority(int position, Mods toAdd) throws IOException {
        TxtWriter writer = new TxtWriter(this.file);
        String oldMods = MyUtilities.strGetAfterEquals(findText("priority")).trim();
        String newMods = generateString(addMod(position, toAdd));
        writer.replaceText(oldMods, newMods);
    }

    public void removeModsInPriority(Mods toAdd) throws IOException {
        TxtWriter writer = new TxtWriter(this.file);
        String oldMods = MyUtilities.strGetAfterEquals(findText("priority")).trim();
        String newMods = generateString(removeMod(toAdd));
        writer.replaceText(oldMods, newMods);
    }

    private static String generateString(ArrayList<String> stringArrayList) {
        StringBuilder output = new StringBuilder("[");
        for (int i = 0; i < stringArrayList.size(); i++) {
            output.append("\"").append(stringArrayList.get(i)).append("\"");
            if (i < stringArrayList.size()-1) output.append(", ");
        }

        return output.append("]").toString();
    }

    public static ArrayList<String> getCurrentModsPriority() {
        if (currentModsPriority == null) currentModsPriority = Globals.DML_CONFIG.getModsPriority();
        return currentModsPriority;
    }

    public static int getPriority(Mods mod) {
        ArrayList<String> alreadyExists = getCurrentModsPriority();
        for (int i = 0; i < alreadyExists.size(); i++) {
            if (mod.toString().equals(alreadyExists.get(i)))
                return i;
        }
        return -1;
    }
}
