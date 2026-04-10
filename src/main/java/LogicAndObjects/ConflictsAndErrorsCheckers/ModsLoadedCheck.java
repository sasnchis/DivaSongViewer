package LogicAndObjects.ConflictsAndErrorsCheckers;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Exceptions.ModConfigException;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsHelper;
import GlobalResourses.App.Globals;

import java.io.IOException;
import java.util.ArrayList;

public class ModsLoadedCheck extends Checker {
    @Override
    public ArrayList<String> check() {
        ArrayList<String> output = new ArrayList<>();
        try {
            for (Mods mod : Globals.MOD_LIST) {
                LogWorker.out(LogLevel.INFO, LogType.CHECKER, getClass(), "Mod " + mod + " checking DML loaded with config TRUE.");
                String loadedCheck = ModsHelper.getDMLError(mod);
                if (!loadedCheck.equals("OK")) {
                    output.add(loadedCheck);
                }
            }
        } catch (IncorrectFile | IOException | ModConfigException ignored) {
        }
        return output;
    }
}
