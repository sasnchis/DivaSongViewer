package Apps.CustomUINodes.CustomUI.Top;

import Apps.CustomUINodes.CustomUI.Canvas.CrossIcon;
import LogicAndObjects.Interfaces.Stylized;
import javafx.application.Platform;
import javafx.scene.input.MouseEvent;

import javafx.scene.layout.*;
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
                System.out.println("Exit!");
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
