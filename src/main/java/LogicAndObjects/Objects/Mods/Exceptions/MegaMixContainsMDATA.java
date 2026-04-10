package LogicAndObjects.Objects.Mods.Exceptions;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;

public class MegaMixContainsMDATA extends Exception {
    private final Mods mod;

    public MegaMixContainsMDATA(Mods mod) {
        this.mod = mod;
    }

    public void printError() {
        LogWorker.out(LogLevel.WARNING, LogType.GENERAL, getClass(), "Megamix Mod contains MDATA pvdb: " + mod.getTargetDir());
    }
}
