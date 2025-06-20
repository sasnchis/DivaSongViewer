package CustomExceptions;

public enum LogsTypes {
    SONG_LOADER(true),
    INFO(false),
    INFO_CHECKER(true),
    SORTING_WARNING(),
    WARNING(),
    CRASH(),
    READING(false),
    CRITICAL(true),
    UPDATE_INFO(false),
    CONFLICT(),
    CONVERTOR(false),
    SPR_DB_WARNING(),
    SPR_DB_CONFLICT,
    SONG_CONFLICT(true),
    MurMur(false),
    BACKUP(),
    BACKUP_WARNING(),
    BACKUP_CRITICAL(),
    ProgramStatus(),
    PVScriptException();

    boolean on;

    LogsTypes(boolean on) {
        this.on = on;
    }

    LogsTypes() {
        on = true;
    }

    public boolean isOn() {
        return on;
    }
}
