package CustomExceptions;

import Utility.Logs;

public class ProcessNotFound extends Exception {
    private final String name;

    public ProcessNotFound(String name) {
        this.name = name;
    }

    public void println() {
        Logs.out(LogsTypes.CRITICAL, "Process " + name + " not found.");
    }
}
