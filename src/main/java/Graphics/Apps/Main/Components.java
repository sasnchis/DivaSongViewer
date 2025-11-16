package Graphics.Apps.Main;

import Graphics.Apps.Console.ConsoleWindow;
import Graphics.Apps.CustomWindowApp;
import Graphics.CustomUI.Base.ModsBase;
import Graphics.CustomUI.Base.SongBase;
import Graphics.CustomUI.TopChooser.TopChooser;
import Settings.ProgramStatus;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;

import static Graphics.Apps.Main.UI_Base.baseStage;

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
            new ConsoleWindow().start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void setRoot() {
        baseStage.getRoot().getChildren().setAll(baseStage.getTop(), base, topChooser);
    }
}
