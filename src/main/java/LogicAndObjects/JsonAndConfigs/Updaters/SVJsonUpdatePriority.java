package LogicAndObjects.JsonAndConfigs.Updaters;

import LogicAndObjects.Objects.Mods.Exceptions.ModsNotFound;
import LogicAndObjects.LogsAndNotifications.Log;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import GlobalResourses.App.Globals;
import LogicAndObjects.JsonAndConfigs.DivaModManagerJSON.DMM_Mod;
import LogicAndObjects.JsonAndConfigs.Helpers.DMMJsonToMods;
import LogicAndObjects.JsonAndConfigs.Helpers.SVJsonToMods;
import LogicAndObjects.JsonAndConfigs.ModsJson.ModsJson;
import LogicAndObjects.JsonAndConfigs.ModsJson.ModsJsonFile;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SVJsonUpdatePriority {
    public static void updateSVJsonWithDMM(List<DMM_Mod> dmm_modList) {
        ArrayList<Mods> checker = new ArrayList<>(Globals.MOD_LIST);
        ArrayList<Mods> output = new ArrayList<>();
        try {
            for (DMM_Mod dmmMod : dmm_modList) {
                Mods toSet = DMMJsonToMods.getMod(dmmMod);
                if (toSet != null) checker.remove(toSet); // I KNOW ITS HAVEN'T NULL - ITS FOR FUTURE
                output.add(toSet);
            }
            output.addAll(checker);
            ModsJsonFile SVJsonFile = new ModsJsonFile();
            SVJsonFile.generateJson(SVJsonToMods.reverse(output));
        } catch (ModsNotFound e) {
            Log log = new Log(LogLevel.CRITICAL, LogType.SV_DML_DMM, SVJsonUpdatePriority.class,
                    "Mods not found in Globals.MODS_LIST, when checking DMM mod list in json.");
            LogWorker.out(log);
        }
    }

    public static void updateSVJsonWithModsList(List<Mods> sv_modList) {
        sv_modList.sort(Comparator.comparingInt(Mods::getPriority));
        updateSVJsonWithModsListIgnorePriority(sv_modList);
    }

    public static void updateSVJsonWithModsListIgnorePriority(List<Mods> sv_modList) {
        ModsJsonFile SVJsonFile = new ModsJsonFile();
        SVJsonFile.generateJson(SVJsonToMods.reverse(sv_modList));
    }

    public static void addSVJson(Mods mod) {
        try {
            ModsJsonFile SVJsonFile = new ModsJsonFile();
            ArrayList<ModsJson> list = new ArrayList<>(ModsJsonFile.parseJson(false));
            list.add(new ModsJson(mod));
            SVJsonFile.generateJson(list);
        } catch (Exception ignored) { } // Already caught
    }
}
