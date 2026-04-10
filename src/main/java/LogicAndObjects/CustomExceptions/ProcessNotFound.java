package LogicAndObjects.CustomExceptions;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

public class ProcessNotFound extends Exception {
    private final String name;

    public ProcessNotFound(String name) {
        this.name = name;
    }

    public void println() {
        LogWorker.out(LogLevel.CRITICAL, LogType.PROCESS_AND_MEMORY, getClass(), "Process " + name + " not found.", this);
    }
}
