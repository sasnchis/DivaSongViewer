package LogicAndObjects.Objects.Mods;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class ModHelper {
    public static Collection<Mods> getByModName(Collection<Mods> modList, String name) {
        return modList.parallelStream()
                .filter(mod -> mod.getName().equals(name))
                .collect(Collectors.toList());
    }

    public static Collection<Mods> getByModNameIgnoredCase(Collection<Mods> modList, String name) {
        return modList.parallelStream()
                .filter(mod -> mod.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public static Mods getByFilePath(Collection<Mods> modList, String path) {
        List<Mods> list = modList.parallelStream()
                .filter(mod -> mod.getTargetDir().equals(path))
                .collect(Collectors.toList());
        if (list.size() > 1) {
            LogWorker.out(LogLevel.WARNING, LogType.MODS, ModHelper.class, "A lot of mods path found: " + list);
            return null;
        } else if (list.isEmpty()) {
            LogWorker.out(LogLevel.WARNING, LogType.MODS, ModHelper.class, "Path not found: " + path);
            return null;
        } else
            return list.get(0);
    }
}
