package Utility;

import CustomExceptions.LogsTypes;

import static Graphics.Apps.Console.ConsoleWindow.customConsole;


public class Logs {
    private final LogsTypes logType;

    public Logs(LogsTypes logType) {
        this.logType = logType;
    }

    public void out(String message) {
        System.out.println("[" + logType +"] " + message);
        if (logType.isOn()) {
            if (customConsole != null) {
                customConsole.println("[" + logType +"] " + message);
            }
        }
    }

    public static void out(LogsTypes logType, String message) {
        System.out.println("[" + logType +"] " + message);
        if (logType.isOn()) {
            if (customConsole != null) {
                customConsole.println("[" + logType +"] " + message);
            }
        }

    }
}
