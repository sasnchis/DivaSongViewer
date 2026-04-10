package GlobalResourses.App;

import LogicAndObjects.JsonAndConfigs.DivaModManagerJSON.DMMJsonLoader;
import Apps.CustomUINodes.Patterns.Styles;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.JsonAndConfigs.DivaModLoaderConfig.DivaModLoaderConfig;
import Threads.ThreadManipulator;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.util.ArrayList;
import java.util.Arrays;

public class Globals {
    public static final String VERSION = "1.0";
    public static DivaModLoaderConfig DML_CONFIG;
    public static DMMJsonLoader DIVA_MOD_MANAGER;
    public static ArrayList<Mods> MOD_LIST = new ArrayList<>();
    public static CustomSongList SONG_LIST = new CustomSongList();
    public static SimpleBooleanProperty consoleEnabled = new SimpleBooleanProperty(false);
    public static ArrayList<Mods> MOD_LIST_FROM_JSON = new ArrayList<>();
    public static boolean selection = false;

    public static ThreadManipulator threadsPool = new ThreadManipulator();

    public static SimpleObjectProperty<Styles> STYLE = new SimpleObjectProperty<>(Styles.Light);

    public static ArrayList<String> filesUpdatedByProgram = new ArrayList<>(Arrays.asList(
            "mod_spr_db.bin",
            "mod_spr_db.xml",
            "config.toml"
    ));
}
