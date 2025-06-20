package Graphics.Apps.Main;

import Graphics.Helpers.ResizeListener;
import Interfaces.Resizeable;
import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import Graphics.Updater.StarterUpdaters;
import CustomExceptions.LogsTypes;
import Utility.Logs;
import Resourses.App.Globals;
import Resourses.App.ProgramStatus;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.WindowEvent;

import static Graphics.Apps.Main.Components.*;


public class UI_Base extends Application implements Stylized {
    public static Rectangle2D SCREEN_BOUNDS;

    public static double minWidth = 1200;
    public static double minHeight = 800;
    public static Stage baseStage;

    @Override
    public void start(Stage stage) throws Exception {
        try {
            Globals.STYLE.set(Styles.Dark);
            SCREEN_BOUNDS = Screen.getPrimary().getVisualBounds();
            baseStage = stage;
            StarterUpdaters.start();
            Components.init();

            setStyle();
            resize(minWidth, minHeight);
            baseStage.setResizable(true);

            baseStage.setWidth(minWidth);
            baseStage.setHeight(minHeight);
            baseStage.setMinWidth(minWidth);
            baseStage.setMinHeight(minHeight);

            baseStage.initStyle(StageStyle.TRANSPARENT);

            ResizeListener resizeListener = new ResizeListener(baseStage);
            resizeListener.setActionAfterResize(() -> resize(stage.getWidth(), stage.getHeight()));
//        resizeListener.addResizeListener();
            ResizeListener.addListenerDeeply(modsBase, resizeListener);
            ResizeListener.addListenerDeeply(songBase, resizeListener);

            baseStage.getScene().getWindow()
                    .addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, windowEvent -> {
                        Platform.exit();
                        System.exit(0);
                    });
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
        Components.root.setBackground(getStyleBackground(style));
    }

    public static void resize(double width, double height) {
        if (!ProgramStatus.GRAPHICS_INIT.get()) return;
//        Components.top.setSize(width, 20);
//        Components.topChooser.setSize(width, 30);
        for (Node node : (Components.root).getChildren())
            if (node instanceof Resizeable)
                ((Resizeable) node).setSizeBranch(width, height);
    }


    public Background getStyleBackground(Styles style) {
        CornerRadii cornerRadii = CornerRadii.EMPTY;
        switch (style) {
            case Light:
                return new Background(new BackgroundFill(Color.WHITE, cornerRadii, Insets.EMPTY));
            case Dark:
                return new Background(new BackgroundFill(Color.valueOf("#303030"), cornerRadii, Insets.EMPTY));
            default:
                Logs.out(LogsTypes.CRITICAL, "Theme not exists in " + getClass());
                throw new RuntimeException();
        }
    }
}


