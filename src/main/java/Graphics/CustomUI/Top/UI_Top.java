package Graphics.CustomUI.Top;

import Graphics.Apps.Main.Components;
import Interfaces.Resizeable;
import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import Utility.Logs;
import Resourses.App.Globals;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import static Graphics.Apps.Main.UI_Base.SCREEN_BOUNDS;


public class UI_Top extends AnchorPane implements Resizeable, Stylized {

    private static double[] offset_XY;

    public UI_Top() {
        this.setId("ui_top");
        // Interface Exit and Expand
        ExitButton exitButton = new ExitButton();
        ExpandButton expandButton = new ExpandButton();

        AnchorPane.setRightAnchor(exitButton, 0.0);
        AnchorPane.setRightAnchor(expandButton, 40.0);
        addEventHandler(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
            offset_XY = new double[]{mouseEvent.getSceneX(), mouseEvent.getSceneY()};
        });
        addEventHandler(MouseEvent.MOUSE_DRAGGED, mouseEvent -> {
            if (mouseEvent.isPrimaryButtonDown() && !ExpandButton.isExpanded()) {
                Components.scene.setCursor(Cursor.MOVE);
                if (mouseEvent.getScreenY() < (SCREEN_BOUNDS.getMaxY() - 20))
                    Components.scene.getWindow().setY(mouseEvent.getScreenY() - offset_XY[1]);
                Components.scene.getWindow().setX(mouseEvent.getScreenX() - offset_XY[0]);
            }
        });
        addEventHandler(MouseEvent.MOUSE_RELEASED, mouseEvent -> {
            if (Components.scene.getWindow().getY() < 0.0) Components.scene.getWindow().setY(0.0);
            Components.scene.setCursor(Cursor.DEFAULT);
        });

        // Icon
        // TODO NOT EXISTS
        // Settings and other program
        TopMenu settings = new TopMenu("Settings");
        AnchorPane.setLeftAnchor(settings, 25.0);
        settings.setMinWidth(60.0);
        settings.setMaxWidth(settings.getMinWidth());
        settings.addEventHandler(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
//            if (mouseEvent.isPrimaryButtonDown()) {
//                Globals.consoleEnabled.set(!Globals.consoleEnabled.get());
//            }
        });
        setStyle();
        this.getChildren().setAll(exitButton, expandButton, settings);
    }

    @Override
    public void setSize(double width, double height) {
        this.setMaxSize(width, 20);
        this.setMinSize(width, 20);
    }
}
