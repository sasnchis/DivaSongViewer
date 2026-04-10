package Apps.AppAAMain.ModsShowing;

import Apps.CustomUINodes.Patterns.StylizedLabel;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Exceptions.ModConfigException;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsHelper;
import GlobalResourses.App.Globals;

import java.io.IOException;

public class CustomModsLabel extends StylizedLabel {

    public CustomModsLabel() {
        setStyle(Globals.STYLE.getValue());
    }

    public CustomModsLabel(Mods mods) {
        set(mods);
        setStyle(Globals.STYLE.getValue());
    }

    public void set(Mods mod) {
        StringBuilder build = new StringBuilder("");
        try {
            String DMLError = ModsHelper.getDMLError(mod);
            String DMLPriorityChecker = ModsHelper.getDMLPriorityError(mod);
            build.append("Authors: ").append(mod.getModConfig().getAuthor()).append("\n");
            build.append("Description: ").append(mod.getModConfig().getDescription()).append("\n");
            build.append("Verison: ").append(mod.getModConfig().getVersion()).append("\n");
            build.append("Check errors: ")
                    .append("\n\tinclude - ").append(mod.getModConfig().getCheckInclude())
                    .append("\n\tDML enabled - ").append(DMLError)
                    .append("\n\tDML priority - ").append(DMLPriorityChecker);
        } catch (IncorrectFile | IOException | ModConfigException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.MODS, getClass(), "Error happened with loading config/json.", e);
        }
        this.setText(build.toString());
    }




}
