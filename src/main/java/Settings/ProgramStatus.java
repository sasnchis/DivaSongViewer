package Settings;

import CustomExceptions.LogsTypes;
import Utility.Logs;

public enum ProgramStatus {
    MODS_UPDATED,
    SONG_UPDATED,
    GRAPHICS_INIT,
    DIVA_PATH_COMPLETE,

    SETTINGS_INIT;

    private boolean status = false;

    public void set(boolean status) {
        this.status = status;
        Logs.out(LogsTypes.ProgramStatus, this + " is " + (status ? "complete." : "started."));
    }

    public boolean get() {
        return status;
    }
}
