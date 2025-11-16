package CustomExceptions;

import Utility.Logs;

public class MemoryAccessException extends Exception {
    private final int pid;

    public MemoryAccessException(int pid) {
        this.pid = pid;
    }

    public void println() {
        Logs.out(LogsTypes.CRITICAL, "Haven't access to read/write memory in " + pid + ". " +
                "Try run as administrator.");
    }
}
