package LogicAndObjects.JsonAndConfigs.Helpers;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import Apps.AppSettings.ProgramSettings;
import LogicAndObjects.JsonAndConfigs.ModsJson.ModsJson;
import LogicAndObjects.JsonAndConfigs.ModsJson.ModsJsonFile;

import java.util.List;
import java.util.stream.Collectors;

public class SVJsonToMods {
    public static List<Mods> parse() {
        try {
            return ModsJsonFile.parseJson(true).stream().map(modsJson -> {
                try {
                    return new Mods(ProgramSettings.DIVA_PATH+"\\" + modsJson.getName());
                } catch (Exception e) {
                    LogWorker.out(LogLevel.CRITICAL, LogType.SV_DML_DMM, SVJsonToMods.class, "Something happening with SongViewer parser.", e);
                    return null;
                }
            }).collect(Collectors.toList());
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.SV_DML_DMM, SVJsonToMods.class, "Something happening with SongViewer parser.", e);
            throw new RuntimeException();
        }
    }

    public static List<ModsJson> reverse(List<Mods> modList) {
        return modList.stream().map(ModsJson::new).collect(Collectors.toList());
    }
}
