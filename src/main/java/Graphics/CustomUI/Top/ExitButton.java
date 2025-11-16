package Graphics.CustomUI.Top;

import Graphics.CustomUI.Canvas.CrossIcon;
import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import Utility.Logs;
import Resourses.App.Globals;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.input.MouseEvent;

import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;

public class ExitButton extends AnchorPane implements Stylized {
    private boolean before = false;
    public ExitButton() {
        this.setId("exit_button");
        CrossIcon cross = new CrossIcon();
        AnchorPane.setLeftAnchor(cross, 11.0);
        this.getChildren().setAll(cross);
        this.setMaxSize(40, 20);
        this.setMinSize(40, 20);
        setStyle();
        addEventHandler(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
            if (mouseEvent.isPrimaryButtonDown()) {
                before = true;
            }
        });

    }

    public void bindExitProgram() {
        addEventHandler(MouseEvent.MOUSE_RELEASED, mouseEvent -> {
            if (before) {
                Platform.exit();
                System.exit(0);
            }
        });
    }

    public void bindCloseStage(Stage stage) {
        addEventHandler(MouseEvent.MOUSE_RELEASED, mouseEvent -> {
            if (before) {
                before = false;
                stage.close();
            }
        });
    }
}
