package Graphics.Apps.Main;

import Graphics.Apps.Console.ConsoleWindow;
import Graphics.CustomUI.Base.ModsBase;
import Graphics.CustomUI.Base.SongBase;
import Graphics.CustomUI.Top.UI_Top;
import Graphics.CustomUI.TopChooser.TopChooser;
import Resourses.App.ProgramStatus;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;

import static Graphics.Apps.Main.UI_Base.baseStage;

public class Components {
    public static AnchorPane root;
    public static Scene scene;

    // UI Base -> top settings, windows stylized buttons, base for other program
    public static AnchorPane base; // Program can change only base
    public static UI_Top top; // Windows stylized buttons
    public static TopChooser topChooser;

    // ModsShowing UI
    public static ModsBase modsBase;

    // SongShowing UI
    public static SongBase songBase;

    public static void init() {
        // Init ProgramBase
        root = new AnchorPane();
        scene = new Scene(root);

        // Init UI Base
        top = new UI_Top();
        base = new AnchorPane();
        topChooser = new TopChooser();
        AnchorPane.setTopAnchor(topChooser, 25.0);

        // BaseChoose
        modsBase = new ModsBase();
        songBase = new SongBase();



        setRoot();
        baseStage.setScene(scene);
        ProgramStatus.GRAPHICS_INIT.set(true);

        // Console
        try {
            new ConsoleWindow().start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setRoot() {
        root.getChildren().setAll(top, base, topChooser);
    }
}
