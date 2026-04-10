package LogicAndObjects.JsonAndConfigs.DivaModManagerJSON;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;

import java.util.ArrayList;

public class DMMLoadouts {
    private ArrayList<DMM_Mod> dmmMods;

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        for (DMM_Mod mod : dmmMods) {
            builder.append("\t\t\t\t").append("{").append("\n");
            builder.append(mod.toString());
            builder.append("\t\t\t\t").append("},").append("\n");
        }

        return builder.toString();
    }

    public void add(String name, Boolean enabled) {
        if (dmmMods == null) dmmMods = new ArrayList<>();
        dmmMods.add(new DMM_Mod(name, enabled));
    }
    public void add(String name, Boolean enabled, Boolean selected) {
        if (dmmMods == null) dmmMods = new ArrayList<>();
        dmmMods.add(new DMM_Mod(name, enabled, selected));
    }

    public ArrayList<DMM_Mod> getMods() {
        return dmmMods;
    }

    public void setDmmMods(ArrayList<DMM_Mod> dmmMods) {
        this.dmmMods = dmmMods;
    }

    public void changePriority(int position, Mods mod) {
        try {
            DMM_Mod modToChange = null;
            for (DMM_Mod dmmMod : dmmMods) {
                if (dmmMod.name.equals(mod.toString()))
                    modToChange = dmmMod;
            }
            if (modToChange == null) throw new NullPointerException();

            dmmMods.remove(modToChange);
            dmmMods.add(position, modToChange);
        } catch (Exception e) {
            LogWorker.out(LogLevel.WARNING, LogType.SV_DML_DMM, getClass(), "Error to change priority.", e);
        }
    }
}
