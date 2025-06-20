package Graphics.Apps.SettingsApp;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.ArrayList;
import java.util.List;

public class SettingsApp {

    public final static ArrayList<SettingsMain> settings = new ArrayList<>(List.of(SettingsMain.values()));

    private static Stage stage;
    private final AnchorPane root = new AnchorPane();
    private Scene scene = new Scene(root);


    public void start(Stage stage) {
        SettingsApp.stage = stage;

    }

    public void addExitEvent(EventHandler<WindowEvent> e) {
        root.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, e);
    }
}
