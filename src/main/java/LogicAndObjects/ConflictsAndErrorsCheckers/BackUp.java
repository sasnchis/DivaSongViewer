package LogicAndObjects.ConflictsAndErrorsCheckers;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Folders.BinFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsType;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;

import static Apps.AppSettings.ProgramSettings.DIVA_PATH;

public class BackUp {
    public static void backupSPRDB(Collection<Mods> modsList) {
        LogWorker.out(LogLevel.INFO, LogType.BACKUP, BackUp.class, "Starting back up");

        File backupFolder;
        try {
            backupFolder = creatingPath("SpriteDatabaseLogic");
        } catch (IOException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.BACKUP, BackUp.class, "Can't backup, folder not created.", e);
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
                    LogWorker.out(LogLevel.WARNING, LogType.BACKUP, BackUp.class, "Can't backup XML for" + mod, e);
                }
        }
        LogWorker.out(LogLevel.INFO, LogType.BACKUP, BackUp.class, "Back up ended");
    }

    public static boolean backupPVDB(Collection<Mods> modsList) {
        LogWorker.out(LogLevel.INFO, LogType.BACKUP, BackUp.class, "Starting back up");
        File backupFolder;
        try {
            backupFolder = creatingPath("PVDB");
        } catch (IOException e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.BACKUP, BackUp.class, "Can't backup, folder not created.", e);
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
                    LogWorker.out(LogLevel.WARNING, LogType.BACKUP, BackUp.class, "Can't backup LogicAndObjects.Objects.PVDB for " + mod, e);
                    LogWorker.out(LogLevel.INFO, LogType.BACKUP, BackUp.class, "Back up ended");
                    return false;
                }
        }
        LogWorker.out(LogLevel.INFO, LogType.BACKUP, BackUp.class, "Back up ended");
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
