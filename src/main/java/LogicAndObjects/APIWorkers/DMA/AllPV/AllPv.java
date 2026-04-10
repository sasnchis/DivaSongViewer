package LogicAndObjects.APIWorkers.DMA.AllPV;

import LogicAndObjects.APIWorkers.DMA.PVs.ReservedPVs;
import LogicAndObjects.APIWorkers.DMA.PVs.UploadedPVs;
import LogicAndObjects.APIWorkers.DMA.Posts.Posts;
import LogicAndObjects.APIWorkers.DMA.Users;
import Utility.ReadersAndWriters.TxtWriter;
import com.google.gson.*;
import com.google.gson.annotations.SerializedName;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;



// UPLOADED PVS = 55136 LINE

public class AllPv {
    @SerializedName("reserved_pvs")
    private HashMap<String, ReservedPVs> reservedPVs;
    @SerializedName("uploaded_pvs")
    private HashMap<String, ArrayList<UploadedPVs>> uploadedPVs;

    private HashMap<String, Users> users;

    private HashMap<String, Posts> posts;

    public HashMap<String, ReservedPVs> getReservedPVs() {
        return reservedPVs;
    }

    public void setReservedPVs(HashMap<String, ReservedPVs> reservedPVs) {
        this.reservedPVs = reservedPVs;
    }

    public HashMap<String, ArrayList<UploadedPVs>> getUploadedPVs() {
        return uploadedPVs;
    }

    public void setUploadedPVs(HashMap<String, ArrayList<UploadedPVs>> uploadedPVs) {
        this.uploadedPVs = uploadedPVs;
    }

    public HashMap<String, Users> getUsers() {
        return users;
    }

    public HashMap<String, Posts> getPosts() {
        return posts;
    }

    public void setUsers(HashMap<String, Users> users) {
        this.users = users;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("{\n"); // Start
        builder.append("\"reserved_pvs\": {\n"); // Reserved
        reservedPVs.forEach((key, value) -> {
            builder.append("\"").append(key).append("\": {\n").append(value.toString()).append("},");
        });
        builder.deleteCharAt(builder.lastIndexOf(","));
        builder.append("\n}\n"); // End reserved
        builder.append("\"uploaded_pvs\": {\n"); // Uploaded
        uploadedPVs.forEach((key, value) -> {
            builder.append("\"").append(key).append("\": {\n").append(value.toString()).append("},");
        });
        builder.append("\n}\n"); // End uploaded
        System.out.println("Builder lines: " + builder.toString().split("\n").length);
        System.out.println("Builder len: " + builder.length());
        return builder.toString();

//        return reservedPVsList.toString();
    }

    public static AllPv parse(String json) {
        try {
            Gson gson = new GsonBuilder().create();
            AllPv allPvJson = gson.fromJson(json, AllPv.class);
            return allPvJson;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void serialize(AllPv allPvJson, String pathTo) {
        try {
            TxtWriter writer = new TxtWriter(new File(pathTo));
            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .serializeNulls()
                    .create();
            writer.writingToFile(gson.toJson(allPvJson));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
//            JsonObject root = JsonParser.parseString(json).getAsJsonObject();
//            for (Map.Entry<String, JsonElement> entryConfigsElements : configsListJson.entrySet()) {
//                String cfgName = entryConfigsElements.getKey();
//                JsonObject configJson = entryConfigsElements.getValue().getAsJsonObject();
//                DMMConfig config = dmmJson.addConfig(cfgName);
////                 = dmmJson.getConfig(cfgName);
//                config.Launcher = configJson.get("Launcher").getAsString();
//                config.GamePath = configJson.get("GamePath").toString().equals("null") ? null : configJson.get("GamePath").getAsString();
//                config.LauncherOption = configJson.get("LauncherOption").getAsBoolean();
//                config.LauncherOptionIndex = configJson.get("LauncherOptionIndex").getAsInt();
//                config.LauncherOptionConverted = configJson.get("LauncherOptionConverted").getAsBoolean();
//                config.ModsFolder = configJson.get("ModsFolder").getAsString();
//                config.ModLoaderVersion = configJson.get("ModLoaderVersion").getAsString();
//                config.CurrentLoadout = configJson.get("CurrentLoadout").getAsString();
//
//                JsonObject loadoutsJson = configJson.getAsJsonObject("Loadouts");
//                for (Map.Entry<String, JsonElement> entryLoadouts : loadoutsJson.entrySet()) {
//                    DMMLoadouts loadout = config.addLoadout(entryLoadouts.getKey());
//                    JsonArray modsArrayJson = entryLoadouts.getValue().getAsJsonArray();
//                    for (JsonElement modJson : modsArrayJson) {
//                        JsonObject modObjectJson = modJson.getAsJsonObject();
//                        String name = modObjectJson.get("name").getAsString();
//                        Boolean enabled = modObjectJson.get("enabled").getAsBoolean();
//                        // Deprecated in last DMM Emonoto
////                        Boolean selected = modObjectJson.get("selected").getAsBoolean();
//                        loadout.add(name, enabled);
//                    }
//                }
//            }
//            reader.close();