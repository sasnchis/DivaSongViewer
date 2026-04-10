package LogicAndObjects.JsonAndConfigs.DivaModManagerJSON;

import java.util.HashMap;

public class DMMConfig {
    String Launcher;
    String GamePath;
    Boolean LauncherOption;
    Integer LauncherOptionIndex;
    Boolean LauncherOptionConverted;
    String ModsFolder;
    String ModLoaderVersion;
    String CurrentLoadout;
    private HashMap<String, DMMLoadouts> loadOuts;


    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("\t\t\t").append("\"").append("Launcher").append("\": \"").append(Launcher).append("\",\n");
        builder.append("\t\t\t").append("\"").append("GamePath").append("\": \"").append(GamePath).append("\",\n");
        builder.append("\t\t\t").append("\"").append("LauncherOption").append("\": \"").append(LauncherOption).append("\",\n");
        builder.append("\t\t\t").append("\"").append("LauncherOptionIndex").append("\": \"").append(LauncherOptionIndex).append("\",\n");
        builder.append("\t\t\t").append("\"").append("LauncherOptionConverted").append("\": \"").append(LauncherOptionConverted).append("\",\n");
        builder.append("\t\t\t").append("\"").append("ModsFolder").append("\": \"").append(ModsFolder).append("\",\n");
        builder.append("\t\t\t").append("\"").append("ModLoaderVersion").append("\": \"").append(ModLoaderVersion).append("\",\n");
        builder.append("\t\t\t").append("\"").append("CurrentLoadout").append("\": \"").append(CurrentLoadout).append("\",\n");

        builder.append("\t\t\t").append("\"").append("Loadouts").append("\": ").append("{\n");
        loadOuts.forEach( (name, loadout) -> {
            builder.append("\t\t\t\t").append("\"").append(name).append("\"").append(": [").append("\n");
            builder.append(loadout.toString()).append("\n");
            builder.append("\t\t\t\t").append("],").append("\n");
        });
        builder.deleteCharAt(builder.length()-2);
        builder.append("\t\t\t").append("}").append("\n");
        return builder.toString();
    }

    public DMMLoadouts addLoadout(String name) {
        if (loadOuts == null) loadOuts = new HashMap<>();
        loadOuts.put(name, new DMMLoadouts());
        return getLoadout(name);
    }
    public DMMLoadouts getLoadout(String name) {
        return loadOuts.get(name);
    }

    public DMMLoadouts getCurrentLoadout() {
        return loadOuts.get(CurrentLoadout);
    }

    public String getLauncher() {
        return Launcher;
    }

    public String getGamePath() {
        return GamePath;
    }

    public Boolean getLauncherOption() {
        return LauncherOption;
    }

    public Integer getLauncherOptionIndex() {
        return LauncherOptionIndex;
    }

    public Boolean getLauncherOptionConverted() {
        return LauncherOptionConverted;
    }

    public String getModsFolder() {
        return ModsFolder;
    }

    public String getModLoaderVersion() {
        return ModLoaderVersion;
    }

    public HashMap<String, DMMLoadouts> getLoadOuts() {
        return loadOuts;
    }
}
