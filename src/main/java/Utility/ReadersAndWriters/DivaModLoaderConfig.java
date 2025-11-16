package Utility.ReadersAndWriters;

import CustomExceptions.LogsTypes;
import Objects.Mods.Mods;
import Utility.Logs;
import Utility.MyUtilities;
import Resourses.App.Globals;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import static Settings.ProgramSettings.DIVA_PATH;

public class DivaModLoaderConfig extends TxtReader {
    private static ArrayList<String> currentModsPriority;

    @Override
    public String notEmpty(String s) {
        return s;
    }

    public DivaModLoaderConfig() {
        super(new File(DIVA_PATH.get()).getParent(), "config.toml");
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

    public ArrayList<String> getPriorityAsStringList() {
        String s = MyUtilities.strGetAfterEquals(findText("priority")).trim();
        s = s.substring(1);
        s = s.substring(0, s.length()-1);
        s = s.replace("\", ", "\u8145");
        s = s.replace("\"", "");

        ArrayList<String> output = new ArrayList<>(Arrays.asList(s.split("\u8145")));
        return output;
    }

    public ArrayList<Mods> getModsPriority() {
        ArrayList<Mods> output = new ArrayList<>();
        for (String s : getPriorityAsStringList()) {
            output.add(Globals.MOD_LIST.parallelStream().filter(mod -> mod.toString().equals(s)).findFirst().get());
        }
        return output;
    }

    public ArrayList<String> addMod(int position, Mods toAdd) {
        ArrayList<String> alreadyExists = getPriorityAsStringList();
        ArrayList<String> output = new ArrayList<>();
        for (int i = 0; i < alreadyExists.size(); i++) {
            if (i == position) output.add(toAdd.toString());
            output.add(alreadyExists.get(i));
        }
        return output;
    }
    private ArrayList<String> getModsAsString(Collection<Mods> mods) {
        ArrayList<String> output = new ArrayList<>();
        for (Mods mod : mods) {
            output.add(mod.toString());
        }
        return output;
    }

    public void setNewLoadOrder(Collection<Mods> mods) throws IOException {
        TxtWriter writer = new TxtWriter(this.file);
        String oldMods = MyUtilities.strGetAfterEquals(findText("priority")).trim();
        String newMods = generateString(getModsAsString(mods));
        writer.replaceText(oldMods, newMods);
    }

    public void changePriority(int position, Mods mod) throws IOException {
        ArrayList<Mods> mods = getModsPriority();
        if (!mods.contains(mod)) return;
        mods.remove(mod);
        if (position > mods.size()) mods.add(mod);
        else mods.add(position, mod);
        TxtWriter writer = new TxtWriter(this.file);
        String oldMods = MyUtilities.strGetAfterEquals(findText("priority")).trim();
        String newMods = generateString(getModsAsString(mods));
        writer.replaceText(oldMods, newMods);
    }

    public ArrayList<String> removeMod(Mods toAdd) {
        ArrayList<String> alreadyExists = getPriorityAsStringList();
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
        if (currentModsPriority == null) currentModsPriority = Globals.DML_CONFIG.getPriorityAsStringList();
        return currentModsPriority;
    }

    public void updatePriority() {
        currentModsPriority = getPriorityAsStringList();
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
