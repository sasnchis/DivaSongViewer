package Mods.ModsLogic;

import CustomExceptions.LogsTypes;
import Utility.Logs;
import Utility.ReadersAndWriters.TxtReader;
import Mods.Mods;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static Utility.MyUtilities.getRuntimePath;

public class ModStatusJsonWriter {
    //    private final Mods mod;
    private final TxtReader txtReader;

    public ModStatusJsonWriter() {
        txtReader = new TxtReader(getRuntimePath(), "SongViewerInfo.json") {
            @Override
            public String notEmpty(String s) {
                return s;
            }
        };
    }

    public static boolean jsonExists() {
        File file = new File(getRuntimePath() + "\\SongViewerInfo.json");
        return file.exists();
    }


    public void writeJsonFile(ArrayList<Mods> modList) {
        String jsonPath = getRuntimePath() + "\\SongViewerInfo.json";
        Path path = Paths.get(jsonPath);
        try {
            new File(jsonPath).createNewFile();
        } catch (IOException ignored) { }
        try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().setPrettyPrinting().create();
            JsonElement tree = gson.toJsonTree(modList);
            gson.toJson(tree, writer);
        } catch (IOException e) {
            Logs.out(LogsTypes.WARNING, e.getMessage());
        }
    }

    public ArrayList<Mods> getFromJson() {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<Mods>>() {
        }.getType();
        List<Mods> out = gson.fromJson(txtReader.readerAsString(), listType);
        if (out == null) return new ArrayList<Mods>();
        return new ArrayList<Mods>(out);
    }
}

