package Apps.AppAAMain.Notification;

import Apps.AppAAMain.Components;
import LogicAndObjects.LogsAndNotifications.Log;
import LogicAndObjects.LogsAndNotifications.LogHistory;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import Apps.AppSettings.ProgramStatus;

import java.util.ArrayList;

public class NotificationWorker {


    public static void update() {
        if (!ProgramStatus.GRAPHICS_INIT.get()) return;
        NotificationGUI gui = Components.topChooser.getNotificationGUI();
        String toSet = "";
        switch (gui.getNotificationVariant()) {
            case LOGS:
                toSet = updateLogs(gui);
                break;
            case CHECKER:
                toSet = updateChecker();
                break;
            default:
                break;
        }
        gui.updateText(toSet);
    }


    private static String updateLogs(NotificationGUI gui) {
        LogLevel level = gui.getChooseLogLevel();
        ArrayList<Log> filteredLogs = LogHistory.getFilteredLogs(level);
        StringBuilder builder = new StringBuilder();
        filteredLogs.forEach(log -> builder.append(log.out(true, false, false)).append('\n'));
        return builder.toString();
    }

    private static String updateChecker() {
        return "";
    }
}
