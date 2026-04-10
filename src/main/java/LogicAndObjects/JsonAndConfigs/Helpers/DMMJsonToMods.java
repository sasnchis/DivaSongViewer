package LogicAndObjects.JsonAndConfigs.Helpers;

import LogicAndObjects.Objects.Mods.Exceptions.ModsNotFound;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import GlobalResourses.App.Globals;
import LogicAndObjects.JsonAndConfigs.DivaModManagerJSON.DMMJsonLoader;
import LogicAndObjects.JsonAndConfigs.DivaModManagerJSON.DMM_Mod;

import java.util.List;
import java.util.stream.Collectors;

public class DMMJsonToMods {

    public static List<Mods> parse(String path) {
        try {
            DMMJsonLoader dmmLoader = new DMMJsonLoader();
            return dmmLoader.getParsed().getCurrentConfig().getCurrentLoadout().getMods().stream().map(dmm_mod -> {
                try {
                    String modPath = dmmLoader.getParsed().getCurrentConfig().getModsFolder() + "\\" + dmm_mod.getName();
                    return new Mods(modPath);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }).collect(Collectors.toList());
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.SV_DML_DMM, DMMJsonToMods.class, "Can't parse " + path, e);
            return null;
        }
    }

    public static List<DMM_Mod> reverse(List<Mods> mods) {
        return mods.stream().map(DMM_Mod::new).collect(Collectors.toList());
    }
    public static Mods getMod(DMM_Mod dmm_mod) throws ModsNotFound {
        Mods out = Globals.MOD_LIST.parallelStream().filter(mod -> mod.getName().equals(dmm_mod.getName())).findFirst().orElse(null);
        if (out == null) throw new ModsNotFound();
        return out;
    }
}
