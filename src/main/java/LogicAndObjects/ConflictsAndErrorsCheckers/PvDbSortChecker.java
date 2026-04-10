package LogicAndObjects.ConflictsAndErrorsCheckers;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsType;
import GlobalResourses.App.Globals;
import LogicAndObjects.Objects.PVDB.PvDbFile;

import java.io.File;
import java.util.ArrayList;

public class PvDbSortChecker extends Checker {
    @Override
    public ArrayList<String> check() {
        ArrayList<String> output = new ArrayList<>();
        for (Mods mod : Globals.MOD_LIST) {
            try {
                if (!mod.containsType(ModsType.SONG)) continue;
                PvDbFile pvDbReader = new PvDbFile(new File(mod.getTargetDir()+"\\rom\\mod_pv_db.txt"));
                LogWorker.out(LogLevel.INFO, LogType.CHECKER, getClass(), "Checking PvDb: " + pvDbReader.getPath());
                if (pvDbReader.read() == null) {
                    LogWorker.out(LogLevel.WARNING, LogType.CHECKER, getClass(), "Empty (or null) PvDb file: " + pvDbReader.getPath());
                    continue;
                }
                output.addAll(pvDbReader.isSorted());
            } catch (IncorrectFile ignored) {
            }
        }

        return output;
    }
}
