package CustomExceptions;

import Utility.Logs;
import Objects.Mods.Mods;

public class MegaMixContainsMDATA extends Exception {
    private final Mods mod;

    public MegaMixContainsMDATA(Mods mod) {
        this.mod = mod;
    }

    public void printError() {
        Logs.out(LogsTypes.WARNING, ("Megamix Mod contains MDATA pvdb: " + mod.getTargetDir()));
    }
}
