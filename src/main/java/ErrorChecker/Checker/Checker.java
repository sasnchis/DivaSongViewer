package ErrorChecker.Checker;

import CustomExceptions.LogsTypes;
import Utility.Logs;
import Resourses.App.Globals;

public class Checker {

    public static void start() {
        if (Globals.MOD_LIST == null || Globals.SONG_LIST == null) {
            Logs.out(LogsTypes.CRITICAL, "Error checker, mods or songs not loaded");
        }
        SongConflict.startCheck();
        SortError.startCheck();
        SprError.startCheck(Globals.MOD_LIST);
    }
}
