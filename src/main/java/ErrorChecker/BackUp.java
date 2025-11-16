package ErrorChecker;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Folders.BinFile;
import Objects.Mods.Mods;
import Objects.Mods.ModsLogic.ModsType;
import Utility.Logs;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;

import static Settings.ProgramSettings.DIVA_PATH;

public class BackUp {
    public static void backupSPRDB(Collection<Mods> modsList) {
        Logs.out(LogsTypes.BACKUP, "Starting backup");
        File backupFolder;
        try {
            backupFolder = creatingPath("SPRDB");
        } catch (IOException e) {
            Logs.out(LogsTypes.BACKUP_CRITICAL, "Can't backup, folder not created");
            e.printStackTrace();
            return;
        }
        for (Mods mod : modsList) {
            if (mod.containsType(ModsType.MODULE) || mod.containsType(ModsType.SONG))
                try {
                    BinFile binFile = BinFile.getBin(mod);
                    if (!binFile.exists()) continue;
                    File pathTo = new File(backupFolder.getPath() + "\\" + mod.getName() + "\\rom\\2d");
                    creatingPath(pathTo);
                    pathTo = new File(pathTo.getPath() + "\\" + binFile.getFileName());
                    Files.copy(binFile.getFile().toPath(), pathTo.toPath()); // source - target
                } catch (IncorrectFile | IOException e) {
                    Logs.out(LogsTypes.BACKUP_WARNING, "Can't backup XML for " + mod + " error: " + e);
                }
        }
        Logs.out(LogsTypes.BACKUP, "BackUp ended");
    }

    public static boolean backupPVDB(Collection<Mods> modsList) {
        Logs.out(LogsTypes.BACKUP, "Starting backup");
        File backupFolder;
        try {
            backupFolder = creatingPath("PVDB");
        } catch (IOException e) {
            Logs.out(LogsTypes.BACKUP_CRITICAL, "Can't backup, folder not created");
            e.printStackTrace();
            return false;
        }
        for (Mods mod : modsList) {
            if (mod.containsType(ModsType.SONG))
                try {
                    File modPvDbFile = new File(mod.getTargetDir() + "\\rom\\mod_pv_db.txt");
                    File mdataPvDbFile = new File(mod.getTargetDir() + "\\rom\\mdata_pv_db.txt");
                    File pathTo = new File(backupFolder.getPath() + "\\" + mod.getName() + "\\rom");
                    try {
                        creatingPath(pathTo);
                    } catch (java.nio.file.FileAlreadyExistsException ignored) {
                    }
                    if (modPvDbFile.exists()) {
                        pathTo = new File(pathTo.getPath() + "\\" + modPvDbFile.getName());
                        Files.copy(modPvDbFile.toPath(), pathTo.toPath()); // source - target
                    } else if (mdataPvDbFile.exists()) {
                        pathTo = new File(pathTo.getPath() + "\\" + mdataPvDbFile.getName());
                        Files.copy(mdataPvDbFile.toPath(), pathTo.toPath()); // source - target
                    }
                } catch (FileAlreadyExistsException ignored) {
                } catch (IOException e) {
                    Logs.out(LogsTypes.BACKUP_WARNING, "Can't backup Objects.PVDB for " + mod + " error: " + e);
                    return false;
                }
        }
        Logs.out(LogsTypes.BACKUP, "BackUp ended");
        return true;
    }

    private static File creatingPath(String name) throws IOException {
        String divaFolder = new File(DIVA_PATH.get()).getParent();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH mm");
        File backupFolder = new File(divaFolder + "\\SongViewerBackups\\" + name + " " + LocalDate.now() + " " + LocalTime.now().format(dtf));
        creatingPath(backupFolder);
        return backupFolder;
    }

    private static void creatingPath(File file) throws IOException {
        if (file.exists()) return;
        if (!file.getParentFile().exists()) {
            creatingPath(file.getParentFile());
            Files.createDirectory(file.toPath());
        } else {
            Files.createDirectory(file.toPath());
        }
    }

}
