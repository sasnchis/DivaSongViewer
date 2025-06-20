package Graphics.Apps.PV_Viewer;

import Songs.Songs;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.WindowEvent;

public class PV_Viewer_Main {
    protected ScriptBase scriptRoot;
    protected static double sizeX = 1024;
    protected static double sizeY = sizeX * 9 / 16;
    private static Stage stage;

    public static void close() {
        if (stage != null)
            stage.close();
    }

    public void start(Stage stage, Songs song) {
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
            if (scriptRoot.getScriptThreads() != null)
                scriptRoot.getScriptThreads().exit();
            scene.getWindow().hide();
            stage.close();
        });
        stage.show();
        PV_Viewer_Main.stage = stage;
    }

    public void addExitEvent(EventHandler<WindowEvent> e) {
        scriptRoot.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, e);
    }
}
