package Apps.AppSettings;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Folders.BaseFile;
import Apps.WindowsChooser.ChooserAlternate;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import Apps.AppSettings.SettingExamples.SettingsFile;
import LogicAndObjects.JsonAndConfigs.DivaModManagerJSON.DMMJsonLoader;

import java.io.File;
import java.util.function.Function;
import java.util.function.Supplier;

public enum ProgramSettings {
    DIVA_PATH(
            // init
            () -> {
                BaseFile file;
                do {
                    file = ChooserAlternate.chooseDivaFile();
                } while (file == null);
                return file.getFullPath();
            },
            // validate
            (path) -> path != null && new File(path).exists() && path.endsWith("DivaMegaMix.exe")),
    //-----------------------------------------------------------------------------------------//
    DATABASE_CONVERTOR(
            // init
            () -> {
                BaseFile file;
                try {
                    file = ChooserAlternate.chooseExe("Choose DataBaseConvertor");
                } catch (IncorrectFile e) {
                    LogWorker.out(LogLevel.WARNING, LogType.SETTINGS, ProgramSettings.class, e.getMessage());
                    return null;
                }
                if (file.exists() && file.getFile().getName().equalsIgnoreCase("DatabaseConverter.exe")) {
                    return file.getFullPath();
                }
                LogWorker.out(LogLevel.WARNING, LogType.SETTINGS, ProgramSettings.class, "Need to select a DatabaseConvertor.exe");
                return null;
            },
            // validate
            (path) -> path != null && new File(path).exists() && path.endsWith("DatabaseConverter.exe")),
    //-----------------------------------------------------------------------------------------//
    DMM_PATH(
            // init
            () -> {
                BaseFile file;
                try {
                    file = ChooserAlternate.chooseExe("DivaModManager.exe");
                } catch (IncorrectFile e) {
                    LogWorker.out(LogLevel.WARNING, LogType.SETTINGS, ProgramSettings.class, "Selected nothing");
                    return null;
                }
                if (DMMJsonLoader.checker(file.getFullPath()))
                    return file.getFullPath();
                else {
                    LogWorker.out(LogLevel.WARNING, LogType.SETTINGS, ProgramSettings.class, "Selected incorrect file");
                    return null;
                }
            },
            // validate
            DMMJsonLoader::checker
    ),
    //-----------------------------------------------------------------------------------------//
    SONGNAME_LANGUAGE(
            // init
            () -> String.valueOf(PvDb_2_Type.song_name_en),
            // validate
            (name) -> name != null
                    && (name.equals(String.valueOf(PvDb_2_Type.song_name))
                            || name.equals(String.valueOf(PvDb_2_Type.song_name_en))
                            || name.equals(String.valueOf(PvDb_2_Type.song_name_reading)))
    ),
    //-----------------------------------------------------------------------------------------//
    AUTO_DML_UPDATE(
            // init
            () -> "false",
            // validate
            SettingsHelper::BooleanChecker
    ),
    //-----------------------------------------------------------------------------------------//
    LOGS_FILE_OUTPUT(
            // init
            () -> "false",
            // validate
            SettingsHelper::BooleanChecker
    ),
    //-----------------------------------------------------------------------------------------//
    CONSOLE(
            // init
            () -> "false",
            // validate
            SettingsHelper::BooleanChecker
    ),
    //-----------------------------------------------------------------------------------------//
    ;
    /**
     * Initialize or reload exists variable
     */
    private final Supplier<String> init;

    /**
     * Checking the validity of a variable
     */
    private final Function<String, Boolean> validity;

    /**
     * @param init     - supplier for creating variable
     * @param validity - function, where input - current loaded variable (or not),
     *                 result is validity of variable
     */
    ProgramSettings(Supplier<String> init, Function<String, Boolean> validity) {
        this.init = init;
        this.validity = validity;
    }

    public boolean exists() {
        return validity.apply(get());
    }

    public boolean exists(String s) {
        return validity.apply(s);
    }

    /**
     * Load all from sv_settings.config
     */
    public static void loadAll() {
        for (ProgramSettings setting : ProgramSettings.values()) {
            SettingsFile.read(setting.toString());
        }

        if (!DIVA_PATH.exists()) DIVA_PATH.create();
    }

    /**
     * Load from sv_settings.config
     */
    public String get() {
        return SettingsFile.read(this.toString());
    }

    /**
     * Save to sv_settings.config
     */
    public void save(String toSet) {
        SettingsFile.write(this.toString(), toSet);
    }

    /**
     * Initialize loader for setting, if it doesn't exist.
     */
    public void create() {
        String toSet = this.init.get();
        this.save(toSet);
    }


}
