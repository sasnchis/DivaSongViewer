package DivaModManagerJSON;

import CustomExceptions.IncorrectFile;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;

import java.io.File;
import java.io.FileReader;
import java.util.Map;

public class DMMJsonLoader {
    private File targetFile;
    private DMMBase dmmJson;

    public DMMJsonLoader(File targetFile) throws IncorrectFile {
        if (!checker(targetFile.getAbsolutePath())) throw new IncorrectFile(targetFile.getAbsolutePath());
        this.targetFile = targetFile;
    }

    private boolean checker(String path) {
        return path.endsWith(".json");
    }

    public File getTargetFile() {
        return targetFile;
    }

    public DMMBase getParsed() {
        if (dmmJson == null) parse();
        return dmmJson;
    }

    public void parse() {
        dmmJson = new DMMBase();
        try {
            FileReader reader = new FileReader(targetFile);
            JsonReader jsonReader = new JsonReader(reader);
            JsonObject root = JsonParser.parseReader(jsonReader).getAsJsonObject();

            // Init start values
            dmmJson.CurrentGame = root.get("CurrentGame").getAsString();

            dmmJson.LeftGridWidth = root.get("LeftGridWidth").getAsDouble();
            dmmJson.RightGridWidth = root.get("RightGridWidth").getAsDouble();
            dmmJson.TopGridHeight = root.get("TopGridHeight").getAsDouble();
            dmmJson.BottomGridHeight = root.get("BottomGridHeight").getAsDouble();
            dmmJson.Height = root.get("Height").getAsInt();
            dmmJson.Width = root.get("Width").getAsInt();
            dmmJson.Maximized = root.get("Maximized").getAsBoolean();
            dmmJson.AddModToTop = root.get("AddModToTop").getAsBoolean();

            JsonObject configsListJson = root.getAsJsonObject("Configs");
            for (Map.Entry<String, JsonElement> entryConfigsElements : configsListJson.entrySet()) {
                String cfgName = entryConfigsElements.getKey();
                JsonObject configJson = entryConfigsElements.getValue().getAsJsonObject();
                DMMConfig config = dmmJson.addConfig(cfgName);
//                 = dmmJson.getConfig(cfgName);
                config.Launcher = configJson.get("Launcher").getAsString();
                config.GamePath = configJson.get("GamePath").toString().equals("null") ? null : configJson.get("GamePath").getAsString();
                config.LauncherOption = configJson.get("LauncherOption").getAsBoolean();
                config.LauncherOptionIndex = configJson.get("LauncherOptionIndex").getAsInt();
                config.LauncherOptionConverted = configJson.get("LauncherOptionConverted").getAsBoolean();
                config.ModsFolder = configJson.get("ModsFolder").getAsString();
                config.ModLoaderVersion = configJson.get("ModLoaderVersion").getAsString();
                config.CurrentLoadout = configJson.get("CurrentLoadout").getAsString();

                JsonObject loadoutsJson = configJson.getAsJsonObject("Loadouts");
                for (Map.Entry<String, JsonElement> entryLoadouts : loadoutsJson.entrySet()) {
                    DMMLoadouts loadout = config.addLoadout(entryLoadouts.getKey());
                    JsonArray modsArrayJson = entryLoadouts.getValue().getAsJsonArray();
                    for (JsonElement modJson : modsArrayJson) {
                        JsonObject modObjectJson = modJson.getAsJsonObject();
                        String name = modObjectJson.get("name").getAsString();
                        Boolean enabled = modObjectJson.get("enabled").getAsBoolean();
                        // Deprecated in last DMM Emonoto
//                        Boolean selected = modObjectJson.get("selected").getAsBoolean();
                        loadout.add(name, enabled);
                    }
                }
            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void write() {

    }
}
