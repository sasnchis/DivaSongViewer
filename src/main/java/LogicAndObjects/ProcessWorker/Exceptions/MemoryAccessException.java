package LogicAndObjects.ProcessWorker.Exceptions;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

public class MemoryAccessException extends Exception {
    private final int pid;

    public MemoryAccessException(int pid) {
        this.pid = pid;
    }

    public MemoryAccessException(String message) {
        super(message);
        pid = -1;
    }

    public void println() {
        if (pid >= 0)
            LogWorker.out(LogLevel.CRASH, LogType.PROCESS_AND_MEMORY, MemoryAccessException.class,
                    "Haven't access to read/write memory in " + pid + ". " +
                            "Try run as administrator.", this);
        else
            LogWorker.out(LogLevel.CRASH, LogType.PROCESS_AND_MEMORY, MemoryAccessException.class,
                    "Haven't access to read/write memory " +
                            "Try run as administrator.", this);
    }

    @Override
    public void printStackTrace() {
        println();
        super.printStackTrace();
    }
}
