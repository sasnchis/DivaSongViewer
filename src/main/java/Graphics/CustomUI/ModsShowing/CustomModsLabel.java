package Graphics.CustomUI.ModsShowing;

import Graphics.Patterns.StylizedLabel;
import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Objects.Mods.Mods;
import Utility.Logs;
import Resourses.App.Globals;

public class CustomModsLabel extends StylizedLabel {

    public CustomModsLabel() {
        setStyle(Globals.STYLE.getValue());
    }

    public CustomModsLabel(Mods mods) {
        set(mods);
        setStyle(Globals.STYLE.getValue());
    }

    public void set(Mods mods) {
        StringBuilder build = new StringBuilder("");
        try {

            build.append("Authors: ").append(mods.getConfig().getAuthor()).append("\n");
            build.append("Description: ").append(mods.getConfig().getDescription()).append("\n");
            build.append("Verison: ").append(mods.getConfig().getVersion()).append("\n");
            build.append("CheckTomlError: ")
                    .append("\n\tinclude - ").append(mods.getConfig().checkInclude() == null ? "CUSTOM???" : mods.getConfig().checkInclude() ? "OK" : "ERROR")
                    .append("\n\tenabled - ").append(mods.getConfig().checkStatus() ? "OK" : "ERROR");
        } catch (IncorrectFile e) {
            Logs.out(LogsTypes.CRITICAL, e.getMessage() + " from " + getClass());
        }
        this.setText(build.toString());
    }
}
