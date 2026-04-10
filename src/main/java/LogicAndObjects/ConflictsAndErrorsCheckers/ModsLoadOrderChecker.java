package LogicAndObjects.ConflictsAndErrorsCheckers;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsHelper;
import GlobalResourses.App.Globals;

import java.util.ArrayList;

public class ModsLoadOrderChecker extends Checker {
    @Override
    public ArrayList<String> check() {
        ArrayList<String> output = new ArrayList<>();
        for (Mods mod : Globals.MOD_LIST) {
            LogWorker.out(LogLevel.INFO, LogType.CHECKER, getClass(), "Mod " + mod + " checking DML songs load order.");
            String loadOrderCheck = ModsHelper.getDMLPriorityError(mod);
            if (!loadOrderCheck.startsWith("OK")) {
                output.add(loadOrderCheck);
            }
        }
        return output;
    }
}
