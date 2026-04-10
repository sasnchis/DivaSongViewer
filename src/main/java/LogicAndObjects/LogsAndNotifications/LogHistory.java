package LogicAndObjects.LogsAndNotifications;

import Apps.AppAAMain.Notification.NotificationWorker;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class LogHistory {
    private static final ObservableList<Log> logsHistory = FXCollections.observableArrayList();

    static {
        logsHistory.addListener((ListChangeListener<Log>) change -> {
            NotificationWorker.update();
        });
    }

    public static void add(Log log) {
        if (logsHistory.isEmpty()) {
            logsHistory.add(log);
            return;
        }
        if (!log.equals(logsHistory.get(logsHistory.size()-1)))
            logsHistory.add(log);
    }

    public static ArrayList<Log> getFilteredLogs(int logLevel) {
        return logsHistory.stream().filter(log -> log.getLevel().ordinal() >= logLevel).collect(Collectors.toCollection(ArrayList::new));
    }

    public static ArrayList<Log> getFilteredLogs(LogLevel logLevel) {
        return getFilteredLogs(logLevel.ordinal());
    }
}
