package Graphics.Apps.SettingsApp;

import CustomExceptions.LogsTypes;
import Interfaces.Settings;
import Utility.Logs;
import Utility.MyUtilities;
import Utility.ReadersAndWriters.TxtReader;
import Utility.ReadersAndWriters.TxtWriter;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;

public class SettingsFile {
    protected final TxtReader reader;
    protected final TxtWriter writer;

    public SettingsFile(String filename) {
        reader = new TxtReader(MyUtilities.getRuntimePath(), filename) {
            @Override
            public String notEmpty(String s) {
                if (s.startsWith("#"))
                    return null;
                else
                    return s;
            }
        };
        writer = new TxtWriter(MyUtilities.getRuntimePath(), filename);
        try {
            if (!writer.getFile().exists()) {
                writer.getFile().createNewFile();
            }
        } catch (Exception e) {
            Logs.out(LogsTypes.CRASH, "Can't create settings for " + filename);
            Logs.out(LogsTypes.CRASH, e.getMessage());
            e.printStackTrace();
            throw new RuntimeException();
        }
    }
    public void write(Settings setting, String toWrite) {
        Optional<String> getting = get(setting);
        if (getting.isPresent()) {
            replace(setting.get(), toWrite);
        } else {
            addLine(setting + " = " + toWrite);
        }
    }

    protected void addLine(String s) {
        ArrayList<String> output = reader.read();
        if (output == null) {
            Logs.out(LogsTypes.CRITICAL, getClass() + " output is null.");
            throw new RuntimeException();
        } else {
            output.add(s);
            writer.writingToFile(output);
        }
    }

    protected void replace(String replacement, String toReplace) {
        try {
            writer.replaceText(replacement, toReplace);
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, getClass() + " can't rewrite file.");
            throw new RuntimeException();
        }
    }

    public Optional<String> get(Settings settings) {
        Optional<String> out = Objects.requireNonNull(reader.read()).parallelStream().filter(s -> s.startsWith(settings.getName())).map(s -> s.substring(settings.getName().length()+3)).findFirst();
        return out;
    }
}
