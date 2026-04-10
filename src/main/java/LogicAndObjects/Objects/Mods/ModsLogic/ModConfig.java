package LogicAndObjects.Objects.Mods.ModsLogic;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Exceptions.ModConfigException;
import LogicAndObjects.Objects.Mods.Mods;
import Utility.ReadersAndWriters.TxtReader;
import Utility.ReadersAndWriters.TxtWriter;
import org.tomlj.TomlArray;
import org.tomlj.TomlInvalidTypeException;
import org.tomlj.TomlParseResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.*;

public class ModConfig {
    private Boolean status;
    private String modName;
    private String description;
    private String version;
    private String date;
    private String author;
    private ArrayList<String> includedFiles;
    private ArrayList<String> includedDLLs;

    private final Mods mod;

    public ModConfig(Mods mod) throws IOException {
        this.mod = mod;
        update();
    }

    /**
     * @return all lines from config.toml
     */
    public ArrayList<String> readAll() {
        TxtReader reader = new TxtReader(new File(mod.getTomlPath())) {
            @Override
            public String notEmpty(String s) {
                return s;
            }
        };
        return reader.readAll();
    }

    /**
     * Update current class fields from config.toml (path get from mod.getTomlPath())
     * First the date is read as a string, if unsuccessful it is read as a local time
     */
    public void update() throws IOException {
        TomlParseResult tomlParseResult = org.tomlj.Toml.parse(Paths.get(mod.getTomlPath()));
        status = tomlParseResult.getBoolean("enabled");
        modName = tomlParseResult.getString("name");
        description = tomlParseResult.getString("description");
        version = tomlParseResult.getString("version");
        try {
            date = tomlParseResult.getString("date");
        } catch (TomlInvalidTypeException e) {
            date = tomlParseResult.getLocalDate("date").toString();
            LogWorker.out(LogLevel.WARNING, LogType.MODS, getClass(), "Mod " + mod.getTomlPath() + " contains date as local date");
        }
        author = tomlParseResult.getString("author");
        includedFiles = new ArrayList<>();
        includedDLLs = new ArrayList<>();
        TomlArray includedFilesTomlList = tomlParseResult.getArrayOrEmpty("include");
        TomlArray includedDLLTomlList = tomlParseResult.getArrayOrEmpty("dll");
        for (int i = 0; i < includedFilesTomlList.size(); i++) {
            includedFiles.add(includedFilesTomlList.getString(i));
        }
        for (int i = 0; i < includedDLLTomlList.size(); i++) {
            includedDLLs.add(includedDLLTomlList.getString(i));
        }

    }

    public String getModName() {
        return modName;
    }

    public boolean getStatus() throws ModConfigException {
        if (status == null) throw new ModConfigException("Status not loaded.");
        return status;
    }

    public String getDescription() {
        return description != null ? description : "|Config.toml hasn't description|";
    }

    public String getVersion() {
        return version != null ? version : "|Config.toml hasn't version|";
    }

    public String getDateAsString() {
        return date != null ? date : "UNKNOWN";
    }

    public String getAuthor() {
        return author != null ? author : "|Config.toml hasn't author|";
    }

    public ArrayList<String> getIncludedFiles() {
        return includedFiles;
    }

    public ArrayList<String> getIncludedDLLs() {
        return includedDLLs;
    }

    private LocalDate getDate() {
        try {
            return LocalDate.parse(date);
        } catch (Exception e) {
            return null;
        }
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public void setModName(String modName) {
        this.modName = modName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public void setDate(String date) {
        try {
            LocalDate.parse(date);
            this.date = date;
        } catch (Exception e) {
            LogWorker.out(LogLevel.WARNING, LogType.MODS, getClass(), "Not a date value \"" + date + "\".");
        }
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Changes lines only with those fields that are represented in the class
     * Variable fields represented in toString() method
     *
     * Compares 2 fields (toml keys) until an equal sign appears.
     */
    public void write() throws IOException {
        ArrayList<String> read = readAll();
        ArrayList<String> current = new ArrayList<>(Arrays.asList(this.toString().split("\n")));
        ArrayList<String> output = new ArrayList<>();
        for (String currentReadLine : read) {
            String toSet = currentReadLine;
            for (String changingLine : current) {
                String str1 = currentReadLine.split("=", 2)[0].trim();
                String str2 = changingLine.split("=", 2)[0].trim();
                if (str1.equals(str2))
                    toSet = changingLine;
            }
            output.add(toSet);
        }
        write(output);
    }

    /**
     * Write directly in config.toml without any checkers
     */
    private void write(ArrayList<String> toWrite) throws IOException {
        LogWorker.out(LogLevel.INFO, LogType.MODS, getClass(), "Changing config: " + mod.getTomlPath());
        TxtWriter writer = new TxtWriter(new File(mod.getTomlPath()));
        writer.writingToFile(toWrite);
    }


    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("enabled").append(" = ").append(status).append("\n");
        if (modName != null)
            builder.append("name").append(" = ").append("\"").append(modName).append("\"").append("\n");
        if (description != null)
            builder.append("description").append(" = ").append("\"").append(description).append("\"").append("\n");
        if (version != null)
            builder.append("version").append(" = ").append("\"").append(version).append("\"").append("\n");
        if (date != null) builder.append("date").append(" = ").append("\"").append(date).append("\"").append("\n");
        if (author != null)
            builder.append("author").append(" = ").append("\"").append(author).append("\"").append("\n");
        if (!includedFiles.isEmpty()) {
            builder.append("include").append(" = ").append("[");
            includedFiles.forEach(inc -> {
                builder.append("\"").append(inc).append("\"");
                if (inc != includedFiles.get(includedFiles.size() - 1))
                    builder.append(", ");
            });
            builder.append("]").append("\n");
        }
        if (!includedDLLs.isEmpty()) {
            builder.append("dll").append(" = ").append("[");
            includedDLLs.forEach(inc -> {
                builder.append("\"").append(inc).append("\"");
                if (inc != includedDLLs.get(includedDLLs.size() - 1))
                    builder.append(", ");
            });
            builder.append("]").append("\n");
        }
        return builder.toString();
    }

    public String getCheckInclude() {
        if (includedFiles == null || includedDLLs == null) throw new RuntimeException("Config not init.");
        if (includedFiles.isEmpty() && includedDLLs.isEmpty()) return "EMPTY INCLUDE FILES";
        if (includedFiles.size() == 1 && includedFiles.get(0).equals(".")) return "OK";
        if (includedFiles.size() >= 2) return "Custom include";
        if (includedDLLs.size() >= 1) return "OK";
        return "CHECK CONFIG TOML FOR INCLUDE";
    }
}
