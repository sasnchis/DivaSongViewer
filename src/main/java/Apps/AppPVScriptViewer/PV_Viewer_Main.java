package Apps.AppPVScriptViewer;

import LogicAndObjects.Objects.Songs.Songs;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.WindowEvent;

public class PV_Viewer_Main {
    protected static ScriptBase scriptRoot;
    protected static double sizeX = 1024;
    protected static double sizeY = sizeX * 9 / 16;
    private static Stage stage;

    public static void close() {
        if (stage != null) {
            scriptRoot.getScriptThreads().exit();
            stage.close();
            scriptRoot = null;
            stage = null;
        }
    }

    public void start(Stage stage, Songs song) {
        PV_Viewer_Main.stage = stage;
        scriptRoot = new ScriptBase(song);
        Scene scene = new Scene(scriptRoot);

        scriptRoot.setMinSize(sizeX, sizeY);
        scriptRoot.setMaxSize(sizeX, sizeY);
        stage.setScene(scene);
        stage.setWidth(sizeX);
        stage.setHeight(sizeY);
        stage.setResizable(false);
        stage.setTitle("PV Script Viewer");
        stage.initStyle(StageStyle.DECORATED);

        addExitEvent(e -> {
            System.out.println("Close");
            scriptRoot.getScriptThreads().exit();
            scene.getWindow().hide();
            stage.close();
        });
        stage.show();
    }

    public void addExitEvent(EventHandler<WindowEvent> e) {
        scriptRoot.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, e);
        scriptRoot.getScene().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, e);
        stage.addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, e);
    }
}
