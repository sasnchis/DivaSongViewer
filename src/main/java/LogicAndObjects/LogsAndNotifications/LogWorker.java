package LogicAndObjects.LogsAndNotifications;

import Apps.AppSettings.ProgramSettings;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

import static Apps.Console.ConsoleWindow.customConsole;

public class LogWorker {
    private static File logFile;

    public static void out(Log log) {
        System.out.println(log.out(true, false, true));
        if (log.getLevel().isOn()) {
            if (customConsole != null) {
                customConsole.println(log.out(true, false, false));
            }
        }

        if (Boolean.parseBoolean(ProgramSettings.LOGS_FILE_OUTPUT.get()))
            try {
                initLogFile();
                Files.write(logFile.toPath(),
                        (log.out(true, true, true) + "\n").getBytes(StandardCharsets.UTF_8),
                        StandardOpenOption.APPEND,
                        StandardOpenOption.WRITE);
//                writer.write(log.log().getBytes());
//                writer.write('\n');
            } catch (Exception e) {
                System.out.println("Can't write in log file with " + e.getMessage());
                e.printStackTrace();
            }
    }

    public static void out(LogLevel level, LogType type, Class anyClass, String body) {
        Log log = new Log(level, type, anyClass, body);
        out(log);
    }

    public static void out(LogLevel level, LogType type, Class anyClass, String body, Exception error) {
        Log log = new Log(level, type, anyClass, body, error);
        out(log);
    }


    public static void initLogFile() {
        if (logFile != null) return;
        int i = 0;
        try {
            do {
                logFile = new File("log" + i + ".txt");
                i++;
            } while (!logFile.createNewFile());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
