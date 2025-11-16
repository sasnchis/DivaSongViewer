package ErrorChecker.Checker;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Objects.Mods.Mods;
import Objects.Mods.ModsLogic.ModsType;
import Utility.Logs;
import Utility.ReadersAndWriters.PvDbReader;
import Resourses.App.Globals;

import java.io.File;

public class SortError {
    public static void startCheck() {
        for (Mods mod : Globals.MOD_LIST) {
            try {
                if (!mod.containsType(ModsType.SONG)) continue;
                PvDbReader pvDbReader = new PvDbReader(new File(mod.getTargetDir()+"\\rom\\mod_pv_db.txt"));
                if (pvDbReader.read() == null) {
                    System.out.println("WHAT " + pvDbReader.getPath());
                    continue;
                }
                if (!pvDbReader.isSorted()) Logs.out(LogsTypes.SORTING_WARNING, "PvDbTypes in " + mod.getTargetDir() + " not sorted");

            } catch (IncorrectFile ignored) {
            }
        }
    }
}
