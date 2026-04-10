package Apps.AppSettings;


import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

public enum ProgramStatus {
    MODS_UPDATED,
    SONG_UPDATED,
    GRAPHICS_INIT,
    DIVA_PATH_COMPLETE,

    SETTINGS_INIT;

    private boolean status = false;

    public void set(boolean status) {
        this.status = status;
        LogWorker.out(LogLevel.INFO, LogType.GENERAL, ProgramStatus.class, this + " is " + (status ? "complete." : "started."));
    }

    public boolean get() {
        return status;
    }
}
