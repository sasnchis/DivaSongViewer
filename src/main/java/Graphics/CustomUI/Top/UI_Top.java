package Graphics.CustomUI.Top;

import Graphics.Apps.Main.Components;
import Interfaces.Resizeable;
import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import Settings.SettingsGUI;
import Utility.Logs;
import Resourses.App.Globals;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import static Graphics.Apps.Main.UI_Base.SCREEN_BOUNDS;


public class UI_Top extends AnchorPane implements Resizeable, Stylized {
    private double[] offset_XY;
    private final ExpandButton expandButton = new ExpandButton();
    private final ExitButton exitButton = new ExitButton();
    private Label title;
    public UI_Top(String id) {
        this.setId(id);
        // Interface Exit

        AnchorPane.setRightAnchor(exitButton, 0.0);

        setStyle();
        this.getChildren().add(exitButton);
    }

    public void setTitle(String toSet, boolean t) {
        try {
            getChildren().remove(title);
        } catch (Exception ignored) { }
        if (t) {
            title = new Label(toSet);
            getChildren().add(title);
        }
    }

    public void addSettingsButton() {
        // Icon
        // TODO NOT EXISTS
        // Settings and other program
        TopMenu settings = new TopMenu("Settings");
        AnchorPane.setLeftAnchor(settings, 25.0);
        settings.setMinWidth(60.0);
        settings.setMaxWidth(settings.getMinWidth());
        settings.addEventHandler(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
            if (mouseEvent.isPrimaryButtonDown()) {
//                SettingsGUI app = new SettingsGUI();
                SettingsGUI.showGUI();
            }
        });
        this.getChildren().add(settings);
    }

    public ExitButton getExitButton() {
        return exitButton;
    }

    public void addMoveSceneHandler(Scene scene) {
        addEventHandler(MouseEvent.MOUSE_DRAGGED, mouseEvent -> {
            if (mouseEvent.isPrimaryButtonDown() && !expandButton.isExpanded()) {
                scene.setCursor(Cursor.MOVE);
                if (mouseEvent.getScreenY() < (SCREEN_BOUNDS.getMaxY() - 20))
                    scene.getWindow().setY(mouseEvent.getScreenY() - offset_XY[1]);
                scene.getWindow().setX(mouseEvent.getScreenX() - offset_XY[0]);
            }
        });

        addEventHandler(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
            offset_XY = new double[]{mouseEvent.getSceneX(), mouseEvent.getSceneY()};
        });

        addEventHandler(MouseEvent.MOUSE_RELEASED, mouseEvent -> {
            if (scene.getWindow().getY() < 0.0) scene.getWindow().setY(0.0);
            scene.setCursor(Cursor.DEFAULT);
        });
    }

    public void addExpandButton() {

        AnchorPane.setRightAnchor(expandButton, 40.0);


        this.getChildren().add(expandButton);
    }

    @Override
    public void setSize(double width, double height) {
        this.setMaxSize(width, 20);
        this.setMinSize(width, 20);
    }

    public boolean isExpanded() {
        return expandButton.isExpanded();
    }
}
