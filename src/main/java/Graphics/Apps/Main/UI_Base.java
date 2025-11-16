package Graphics.Apps.Main;

import Graphics.Apps.CustomWindowApp;
import Graphics.Helpers.ResizeListener;
import Interfaces.Resizeable;
import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import Graphics.Updater.StarterUpdaters;
import Resourses.App.Globals;
import Settings.ProgramSettings;
import Settings.ProgramStatus;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import static Graphics.Apps.Main.Components.*;


public class UI_Base extends Application implements Stylized {
    public static Rectangle2D SCREEN_BOUNDS;

    public static double minWidth = 1200;
    public static double minHeight = 800;
    public static CustomWindowApp baseStage;

    @Override
    public void start(Stage stage) throws Exception {
        try {
            Globals.STYLE.set(Styles.Dark);
            SCREEN_BOUNDS = Screen.getPrimary().getVisualBounds();
            baseStage = new CustomWindowApp();

            baseStage.setStageStyle(true, "SongViewer", minWidth, minHeight, "ui_top");
            baseStage.getTop().addExpandButton();
            baseStage.getTop().addSettingsButton();
            baseStage.getTop().getExitButton().bindExitProgram();
            StarterUpdaters.start();
            Components.init(baseStage);
            ProgramSettings.loadAll();

            setStyle();

            ResizeListener resizeListener = new ResizeListener(baseStage);
            resizeListener.setActionAfterResize(() -> resize(baseStage.getWidth(), baseStage.getHeight()));
////        resizeListener.addResizeListener();
            ResizeListener.addListenerDeeply(modsBase, resizeListener);
            ResizeListener.addListenerDeeply(songBase, resizeListener);

            baseStage.getScene().getWindow()
                    .addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, windowEvent -> {
                        Platform.exit();
                        System.exit(0);
                    });
            resize(minWidth, minHeight);
            baseStage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    public static void StartFX() {
        launch();
    }

    @Override
    public void setStyle(Styles style) {
        baseStage.getRoot().setBackground(baseStage.getStyleBackground(style));
    }

    public static void resize(double width, double height) {
        if (!ProgramStatus.GRAPHICS_INIT.get()) return;
//        Components.top.setSize(width, 20);
//        Components.topChooser.setSize(width, 30);
        baseStage.setStyle(width, height);
    }
}


