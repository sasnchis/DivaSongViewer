package Objects.Mods.ModsLogic;

import CustomExceptions.LogsTypes;
import CustomExceptions.IncorrectFile;
import Utility.Logs;
import Utility.ReadersAndWriters.TxtWriter;

import java.io.File;
import java.io.IOException;

public class ModConfigWriter extends TxtWriter {
    public ModConfigWriter(String pathToFile, String fileName) {
        super(pathToFile, fileName);
    }

    public ModConfigWriter(File file) {
        super(file);
    }



    public void changeStatus(Boolean toChange) {
        try {
            ModConfigReader reader = new ModConfigReader(super.getFile());
            boolean error = true;
            try {
                for (String s : reader.read()) {
                    if (s.startsWith("enabled = ")) {
                        Logs.out(LogsTypes.INFO, "Writing changes in status to " + toChange);
                        error = false;
                        Boolean getStatus = reader.getStatus();
                        if (getStatus == null) throw new NullPointerException();
                        String changer = s.replace(getStatus.toString(), toChange.toString());
                        super.replaceText(s, changer);
                    }
                }
                if (error) throw new NullPointerException();
            } catch (NullPointerException nullException) {
                Logs.out(LogsTypes.CRITICAL, "Mod " + super.getFile().getAbsolutePath() + " can't be enabled, hasn't line.");
            } catch (IOException ioException) {
                Logs.out(LogsTypes.CRITICAL, "Error to change status in " + super.getFile().getAbsolutePath());
            }
        } catch (IncorrectFile ignored) {}
    }


}
