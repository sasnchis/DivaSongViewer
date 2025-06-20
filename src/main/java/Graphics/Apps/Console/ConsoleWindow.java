package Graphics.Apps.Console;

import Resourses.App.Globals;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class ConsoleWindow {
    public static Console customConsole;
    private static Stage consoleStage;

    public void start() throws Exception {
        consoleStage = new Stage();
        customConsole = new Console();

        Scene scene = new Scene(customConsole);
        consoleStage.setWidth(800);
        consoleStage.setHeight(500);
        consoleStage.setTitle("Console");
        consoleStage.initStyle(StageStyle.DECORATED);

        consoleStage.setScene(scene);
        Globals.consoleEnabled.addListener((obs, old, newValue) -> {
            ConsoleWindow.show(newValue);
        });

        show(true);
    }

    public static void show(boolean show) {
        consoleStage.getScene().getWindow().setX(0);
        consoleStage.getScene().getWindow().setY(0);
        if (show) consoleStage.show();
        else consoleStage.hide();
    }
}
