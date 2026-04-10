package Apps.AppAAMain;

import Apps.Console.ConsoleWindow;
import Apps.CustomWindowApp;
import Apps.AppAAMain.Base.ModsBase;
import Apps.AppAAMain.Base.SongBase;
import Apps.CustomUINodes.CustomUI.Design.UpdateButton;
import Apps.CustomUINodes.CustomUI.TopChooser.TopChooser;
import Apps.AppSettings.ProgramSettings;
import Apps.AppSettings.ProgramStatus;
import Threads.ThreadSongLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;

import static Apps.AppAAMain.UI_Base.baseStage;

public class Components {
    public static Scene scene;
    // UI Base -> top settings, windows stylized buttons, base for other program
    public static AnchorPane base; // Program can change only base
    public static TopChooser topChooser;
    // ModsShowing UI
    public static ModsBase modsBase;
    // SongShowing UI
    public static SongBase songBase;


    public static void init(CustomWindowApp stage) {
        // Init UI Base
        base = new AnchorPane();
        topChooser = new TopChooser();

        AnchorPane.setTopAnchor(topChooser, 25.0);
        scene = stage.getScene();
        // BaseChoose
        modsBase = new ModsBase();
        songBase = new SongBase();

        setRoot();
        ProgramStatus.GRAPHICS_INIT.set(true);

        // Console
        try {
            if (ProgramSettings.CONSOLE.get().equalsIgnoreCase("true"))
                new ConsoleWindow().start();
        } catch (NullPointerException ignored) {
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void setRoot() {
        baseStage.getRoot().getChildren().setAll(baseStage.getTop(), base, topChooser);
    }
}
